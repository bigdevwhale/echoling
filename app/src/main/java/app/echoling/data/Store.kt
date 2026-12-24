package app.echoling.data

import android.content.Context
import app.echoling.domain.Course
import app.echoling.domain.CourseHead
import app.echoling.domain.Chapter
import app.echoling.domain.Engine
import app.echoling.domain.LessonResult
import app.echoling.domain.Outcome
import app.echoling.domain.Pet
import app.echoling.domain.Settings
import app.echoling.domain.World
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.Json
import java.io.File
import java.time.LocalDate

/**
 * The learner's whole world is one JSON document (echo.json), written after every change, with the
 * previous version kept as echo.bak in case a write is cut short. Own decks live in filesDir/decks.
 */
class Store(private val ctx: Context, private val scope: CoroutineScope) {
    private val file = File(ctx.filesDir, "echo.json")
    private val bak = File(ctx.filesDir, "echo.bak")
    private val lock = Mutex()
    private val _world = MutableStateFlow(load())
    val world: StateFlow<World> = _world

    var onChange: (World) -> Unit = {}

    fun now() = _world.value
    fun today(): Long = LocalDate.now().toEpochDay()

    private fun load(): World {
        for (f in listOf(file, bak)) {
            val w = runCatching { JSON.decodeFromString(World.serializer(), f.readText()) }.getOrNull()
            if (w != null) return w
        }
        return World()
    }

    fun update(change: (World) -> World) {
        val w = change(_world.value)
        if (w == _world.value) return
        _world.value = w
        scope.launch(Dispatchers.IO) { save(w) }
        onChange(w)
    }

    private suspend fun save(w: World) = lock.withLock {
        val text = JSON.encodeToString(World.serializer(), w)
        if (file.exists()) file.copyTo(bak, overwrite = true)
        val tmp = File(ctx.filesDir, "echo.tmp")
        tmp.writeText(text)
        if (!tmp.renameTo(file)) { file.writeText(text); tmp.delete() }
    }

    fun replace(w: World) = update { w }
    fun export(): String = JSON.encodeToString(World.serializer(), _world.value)
    fun import(text: String): Boolean {
        val w = runCatching { JSON.decodeFromString(World.serializer(), text) }.getOrNull() ?: return false
        replace(w); return true
    }

    // ——— actions ———

    fun tick() = update { Engine.quests(it, today()) }
    fun settings(change: (Settings) -> Settings) = update { it.copy(settings = change(it.settings)) }

    fun finish(r: LessonResult, course: Course?, weather: app.echoling.domain.Weather?): Outcome {
        var out: Outcome? = null
        update { val (w, o) = Engine.finish(it, r, course, System.currentTimeMillis(), today(), weather); out = o; Engine.quests(w, today()) }
        return out!!
    }

    fun start(course: String, species: String) = update { Engine.quests(Engine.start(it, course, species, today()), today()) }
    fun switchCourse(lang: String) = update {
        it.copy(settings = it.settings.copy(course = lang), courses = if (it.courses.containsKey(lang)) it.courses else it.courses + (lang to app.echoling.domain.Progress(lang, started = today())))
    }

    fun hatch(eggId: Long): Pet? {
        var p: Pet? = null
        update { val (w, pet) = Engine.hatch(it, eggId, today()); p = pet; w }
        return p
    }

    fun place(petId: Long, slot: Int) = update { Engine.place(it, petId, slot) }
    fun rename(petId: Long, name: String) = update { Engine.rename(it, petId, name) }
    /** Off to a town: the one of the course, or another when that one is searched through (#58). */
    fun walk(petId: Long, lang: String = now().settings.course) = update { app.echoling.domain.Walks.go(it, petId, lang, System.currentTimeMillis(), today()) }
    /** The pet back from its walk: what it brought, if anything new was left in that town. */
    fun welcome(petId: Long): app.echoling.domain.WalkFind? {
        val lang = now().walks.firstOrNull { it.pet == petId }?.lang ?: return null
        val finds = app.echoling.domain.Walks.of(ctx, lang)
        var got: app.echoling.domain.WalkFind? = null
        update { val (w, f) = app.echoling.domain.Walks.back(it, petId, finds, System.currentTimeMillis(), today(), kotlin.random.Random(System.nanoTime())); got = f; w }
        return got
    }
    fun buyScene(lang: String, v: String) = update { Engine.buyScene(it, lang, v) }
    fun chooseScene(lang: String, v: String) = update { Engine.chooseScene(it, lang, v) }
    fun buyRest() = update { Engine.buyRest(it) }
    fun treat(pic: String) = update { Engine.treat(it, pic) }
    fun bet() = update { Engine.bet(it, today()) }
    fun claimBadge(b: app.echoling.domain.Badge) = update { Engine.claim(it, b) }
    fun buyPostcard(lang: String, ids: List<String>): String? {
        var got: String? = null
        update { val (w, id) = Engine.buyPostcard(it, lang, ids, kotlin.random.Random(System.nanoTime())); got = id; w }
        return got
    }
    fun claim(key: String) = update { Engine.claim(it, key, today()) }

    fun tip(lang: String, key: String): Outcome {
        var out: Outcome? = null
        update { val (w, o) = Engine.tip(it, lang, key, today()); out = o; w }
        return out!!
    }

    /** The learner's own hook for a card; blank removes it. */
    fun hook(key: String, text: String) = update {
        it.copy(hooks = if (text.isBlank()) it.hooks - key else it.hooks + (key to text.trim().take(200)))
    }

    /** An article read to the end: five shells the first time. */
    fun read(id: String): Boolean {
        var first = false
        update { if (id in it.read) it else { first = true; it.copy(read = it.read + id, shells = it.shells + 5) } }
        return first
    }

    fun outing(key: String): Outcome {
        var out: Outcome? = null
        update { val (w, o) = Engine.outing(it, key, today()); out = o; w }
        return out!!
    }

    fun addDeck(meta: app.echoling.domain.DeckMeta) = update { it.copy(decks = it.decks.filter { d -> d.id != meta.id } + meta, nextId = maxOf(it.nextId, meta.id + 1)) }
    /** The card [gone] left deck [id]: its memory goes, the memory of the later cards moves up one place. */
    fun shiftDeck(id: Long, gone: Int) = update { w ->
        val pre = "d$id|"
        w.copy(cards = w.cards.mapNotNull { (k, c) ->
            val n = if (k.startsWith(pre)) k.removePrefix(pre).toIntOrNull() else null
            when {
                n == null -> k to c
                n == gone -> null
                n > gone -> "$pre${n - 1}" to c
                else -> k to c
            }
        }.toMap())
    }
    /** A card added again sits badly: it is marked forgotten now, so it comes back soon and often (#70). */
    fun again(key: String) = update { w ->
        val now = System.currentTimeMillis()
        val old = w.cards[key] ?: return@update w
        val t = app.echoling.domain.Memory.review(old.trace(), app.echoling.domain.Grade.AGAIN, now)
        w.copy(cards = w.cards + (key to old.copy(s = t.stability, d = t.difficulty, at = now, n = old.n + 1, lapses = old.lapses + 1)))
    }
    fun removeDeck(id: Long) = update { w -> w.copy(decks = w.decks.filter { it.id != id }, cards = w.cards.filterKeys { !it.startsWith("d$id|") }) }
    fun newId(): Long { var id = 0L; update { id = it.nextId; it.copy(nextId = it.nextId + 1) }; return id }

    companion object {
        val JSON = Json { ignoreUnknownKeys = true; encodeDefaults = false }
    }
}

/** The courses in assets/course/<lang>/: read once, kept. */
object Courses {
    // one lock per language: reading one course in the background never holds up another on the main thread
    private val cache = java.util.concurrent.ConcurrentHashMap<String, Lazy<Course?>>()

    fun get(ctx: Context, lang: String): Course? = cache.getOrPut(lang) { lazy { load(ctx.applicationContext, lang) } }.value

    /** Off the main thread: the course and its chapters' sections, up to the first chapter not finished ([all]: every chapter). */
    fun warm(ctx: Context, lang: String, done: (Chapter, Course) -> Boolean = { _, _ -> true }, all: Boolean = true) {
        val c = get(ctx, lang) ?: return
        for (ch in c.chapters) {
            c.sections(ch)
            if (!all && !done(ch, c)) break
        }
    }

    private fun load(ctx: Context, lang: String): Course? =
        runCatching {
            val dir = "course/$lang"
            val head = Course.JSON.decodeFromString(CourseHead.serializer(), ctx.assets.open("$dir/course.json").bufferedReader().readText())
            val files = ctx.assets.list(dir).orEmpty().filter { it.matches(Regex("u\\d+\\.json")) }.sortedBy { it.drop(1).substringBefore('.').toInt() }
            val chapters = files.mapNotNull { f -> runCatching { Course.JSON.decodeFromString(Chapter.serializer(), ctx.assets.open("$dir/$f").bufferedReader().readText()) }.getOrNull() }
            Course(head, chapters, sectionMeta(ctx))
        }.onFailure { android.util.Log.e("Echoling", "course $lang", it) }.getOrNull()

    /** The sections all languages share (course/sections.json): per chapter, their keys and titles. */
    fun sectionMeta(ctx: Context): Map<String, List<app.echoling.domain.SectionMeta>> = runCatching {
        Course.JSON.decodeFromString(
            kotlinx.serialization.builtins.MapSerializer(kotlinx.serialization.serializer<String>(), kotlinx.serialization.builtins.ListSerializer(app.echoling.domain.SectionMeta.serializer())),
            ctx.assets.open("course/sections.json").bufferedReader().readText(),
        )
    }.getOrDefault(emptyMap())

    /** Languages that have a course in the assets. */
    private val tipCache = HashMap<String, List<app.echoling.domain.Tip>>()

    /** The course's tips.json, or nothing. */
    fun tips(ctx: Context, lang: String): List<app.echoling.domain.Tip> = tipCache.getOrPut(lang) {
        runCatching {
            Course.JSON.decodeFromString(app.echoling.domain.TipFile.serializer(), ctx.assets.open("course/$lang/tips.json").bufferedReader().readText()).tips
        }.getOrDefault(emptyList())
    }

    private val articleCache = HashMap<String, List<app.echoling.domain.Article>>()

    private fun articleFile(ctx: Context, path: String) = runCatching {
        Course.JSON.decodeFromString(app.echoling.domain.ArticleFile.serializer(), ctx.assets.open(path).bufferedReader().readText()).articles
    }.getOrDefault(emptyList())

    /** Articles about this language (course/<lang>/guide.json), then the general ones (guide/articles.json), in the base language. */
    @Synchronized
    fun articles(ctx: Context, lang: String): List<app.echoling.domain.Article> = articleCache.getOrPut(lang + app.echoling.domain.base()) {
        (articleFile(ctx, "course/$lang/guide.json") + articleFile(ctx, "guide/articles.json")).filter { it.has(app.echoling.domain.base()) }
    }

    fun available(ctx: Context): List<String> = ctx.assets.list("course").orEmpty().filter { runCatching { ctx.assets.open("course/$it/course.json").close() }.isSuccess }
}
