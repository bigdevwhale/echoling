package app.echoling.domain

import kotlin.random.Random

/** One screen of a lesson. [card] is the memory key the answer grades (null: nothing to grade). */
sealed interface Task {
    val card: String?
}

/** A new word shown for the first time: picture, word, reading, meaning, sound. */
data class NewWord(val word: Word, override val card: String) : Task

/** A grammar rule before its drills. */
data class Rule(val grammar: Grammar) : Task {
    override val card: String? get() = null
}

enum class PickKind { MEANING, WORD, LISTEN, PICTURE, GAP, QUESTION }

/**
 * Choose the right one. [prompt] is shown (or only heard for LISTEN), [say] is spoken, [options] are target-language when [optionsTarget].
 * For GAP the prompt holds «___».
 */
data class Pick(
    val kind: PickKind, val prompt: String, val roman: String, val say: String?, val pic: String,
    val options: List<String>, val answer: Int, val optionsTarget: Boolean, override val card: String?,
    val hint: String = "", val why: String = "",
    /** For a question: the dialog or text it is about, to look at again (#65). */
    val about: Dialog? = null,
) : Task

/** Match five pairs: target word ↔ meaning. */
data class Pairs(val pairs: List<Pair<String, String>>, val cards: List<String>) : Task {
    override val card: String? get() = null
}

/** Build the translation from tiles; [right] are all accepted sentences. */
data class Build(
    val prompt: String, val roman: String, val say: String?, val tiles: List<String>, val right: List<String>,
    val toTarget: Boolean, val joinSpaces: Boolean, override val card: String?,
) : Task

/** Type it: a translation, or what was heard ([dictation]). */
data class Type(
    val prompt: String, val say: String?, val right: List<String>, val toTarget: Boolean, val dictation: Boolean,
    val spaces: Boolean, override val card: String?,
    /** The answer's reading (pinyin, romaji) for the hints of a script without letters (#44); empty where letters are the reading. */
    val roman: String = "",
) : Task

/** Say it aloud. */
data class Speak(val text: String, val roman: String, val meaning: String, val tts: String, override val card: String?, val shadow: Boolean = false) : Task

/** A dialog to read and listen to, line by line; its questions follow as Pick tasks. */
/** [pic]: pictures to show above it, the first one that exists ("a|b"). */
/** A text to read and listen to, sentence by sentence; its questions follow as Pick tasks. */
data class Reading(val text: Dialog, val pic: String = "") : Task {
    override val card: String? get() = null
}

/** [phrases]: the lines are separate sentences, shown as a list and not as a talk (#34). */
data class Story(val dialog: Dialog, val pic: String = "", val phrases: Boolean = false) : Task {
    override val card: String? get() = null
}

/** A new letter: its stroke order played, its sound and meaning, words with it. */
data class NewGlyph(val c: String, val glyph: Glyph, val say: String?, val from: Word? = null) : Task {
    override val card: String? get() = null
}

/** Write a letter by hand, stroke by stroke. [trace]: its grey shape is there to go over; otherwise from memory, from [cue]. */
data class Write(val c: String, val glyph: Glyph, val cue: String, val trace: Boolean, override val card: String?) : Task

/** A flashcard from the learner's own deck: front, then the back, graded by the learner. */
data class Flash(val front: String, val back: String, val example: String, val picture: String, override val card: String) : Task

/** What a lesson is: its tasks and where it came from. */
/** [blitz]: a race against a minute; the tasks are many and the clock ends it. */
data class Lesson(val kind: LessonKind, val lang: String, val tasks: List<Task>, val plan: LessonPlan? = null, val title: String = "", val deck: Long = 0, val blitz: Boolean = false, val fest: String = "",
    /** A placement test: the level of each task, easiest first. */
    val place: List<String> = emptyList(),
    /** A level exam: its level. */
    val level: String = "",
    /** Practice of the rules: counts as a grammar lesson for the pets (#47). */
    val grammarDrill: Boolean = false)

/** What the learner has met so far in one course. */
class Studied(val course: Course, val p: Progress) {
    val words = mutableListOf<Word>()
    val sentences = mutableListOf<Pair<Chapter, Int>>()
    val grammar = mutableListOf<Grammar>()

    init {
        for (c in course.chapters) {
            val plans = course.lessons(c)
            val n = if (c.id in p.tested) plans.size else p.lessonsDone(c.id)
            for (plan in plans.take(n)) {
                plan.words.mapNotNull { course.word(it) }.forEach { words += it }
                // a story retells sentences met before it
                if (plan.kind != LessonKind.STORY) plan.sentences.forEach { s -> sentences += c to c.sentences.indexOf(s) }
                plan.grammar?.let { course.grammar(it) }?.let { grammar += it }
            }
        }
    }
}

object Keys {
    fun word(lang: String, id: String) = "$lang|w|$id"
    fun sentence(lang: String, chapter: String, n: Int) = "$lang|s|$chapter|$n"
    fun grammar(lang: String, id: String) = "$lang|g|$id"
    fun deck(deck: Long, n: Int) = "d$deck|$n"
}

/** Makes lessons out of the course: the same pieces turned into many kinds of tasks. */
const val PLACE_EACH = 6
const val PLACE_STOP = 3

class Maker(private val course: Course, private val w: World, private val rnd: Random, private val now: Long) {
    private val lang = course.lang
    private val b = base()
    private val spaces = course.spaces
    private val tts = course.head.tts
    private val mic = w.settings.noMicUntil < now
    private val audio = !w.settings.noAudio
    private val abilities = Abilities.of(w)
    private val allWords = course.chapters.flatMap { it.words }

    fun lesson(plan: LessonPlan): Lesson {
        val c = course.chapter(plan.chapter)!!
        val sec = course.section(c, plan.section)
        val tasks = when (plan.kind) {
            LessonKind.WORDS -> wordsLesson(c, plan)
            LessonKind.GRAMMAR -> grammarLesson(c, plan)
            LessonKind.DIALOG -> dialogLesson(c)
            LessonKind.LISTEN -> byEar(c, plan, soFar(sec, plan))
            LessonKind.SPEAK -> aloud(c, plan, soFar(sec, plan))
            LessonKind.STORY -> story(c, plan, sec)
            LessonKind.READING -> readingLesson(c)
            else -> emptyList()
        } + reviews(if (plan.kind in setOf(LessonKind.DIALOG, LessonKind.STORY, LessonKind.LISTEN, LessonKind.SPEAK, LessonKind.READING)) 1 else 2)
        return Lesson(plan.kind, lang, tasks, plan, sec?.title?.inBase() ?: c.title.inBase())
    }

    /** The words of a section taught before this lesson. */
    private fun soFar(sec: Section?, plan: LessonPlan): List<Word> =
        sec?.plans.orEmpty().filter { it.n < plan.n }.flatMap { it.words }.mapNotNull { course.word(it) }

    private fun key(c: Chapter, s: Sentence) = Keys.sentence(lang, c.id, c.sentences.indexOf(s))

    /** By ear: the section's words heard and picked, then its sentences heard and written down (read, when there is no sound). */
    private fun byEar(c: Chapter, plan: LessonPlan, ws: List<Word>): List<Task> {
        val out = mutableListOf<Task>()
        ws.shuffled(rnd).take(6).forEach { out += if (audio) listen(it) else meaning(it) }
        if (ws.size >= 3) pairs(ws.shuffled(rnd))?.let { out += it }
        plan.sentences.forEach { s ->
            val k = key(c, s)
            out += when {
                !audio -> build(s.s, s.tok, listOf(s.s) + s.alt, s.mean(b).firstOrNull().orEmpty(), s.r, k, toTarget = true)
                spaces -> Type("", s.s, listOf(s.s) + s.alt, true, true, true, k)
                else -> build(s.s, s.tok, listOf(s.s), "", s.r, k, toTarget = true, listen = true)
            }
        }
        return out
    }

    /** Aloud: the section's words and sentences said into the microphone (built from tiles, when it is off). */
    private fun aloud(c: Chapter, plan: LessonPlan, ws: List<Word>): List<Task> {
        val out = mutableListOf<Task>()
        ws.shuffled(rnd).take(4).forEach { wd -> out += if (mic) Speak(wd.w, roman(wd), wd.mean(b).first(), tts, Keys.word(lang, wd.id)) else targetWord(wd) }
        plan.sentences.forEach { s ->
            val k = key(c, s)
            out += if (mic) Speak(s.s, s.r, s.mean(b).firstOrNull().orEmpty(), tts, k, shadow = audio) else build(s.s, s.tok, listOf(s.s) + s.alt, s.mean(b).firstOrNull().orEmpty(), s.r, k, toTarget = true)
        }
        if (spaces && ws.isNotEmpty()) out += typeWord(ws.random(rnd))
        return out
    }

    /**
     * The section's phrases once more, as a list, then what they meant,
     * one line put together again, and the section's words once more – the end of the section.
     */
    private fun story(c: Chapter, plan: LessonPlan, sec: Section?): List<Task> {
        val out = mutableListOf<Task>()
        val ss = plan.sentences
        if (ss.isNotEmpty()) {
            val lines = ss.map { s -> Line("text", s.s, s.tok, s.r, mapOf(b to s.mean(b).firstOrNull().orEmpty())) }
            out += Story(Dialog(sec?.title.orEmpty(), lines), "scn_${plan.section}|bld_${lang}_${c.place}", phrases = true)
            val pool = c.sentences.map { it.mean(b).firstOrNull().orEmpty() }.filter { it.isNotEmpty() }
            ss.shuffled(rnd).take(minOf(3, ss.size)).forEach { s ->
                val right = s.mean(b).firstOrNull().orEmpty()
                val opts = (listOf(right) + pool.filter { it != right }.shuffled(rnd)).distinct().take(3)
                val order = opts.indices.shuffled(rnd)
                out += Pick(PickKind.MEANING, s.s, hint(s.s, s.r), if (audio) s.s else null, "", order.map { opts[it] }, order.indexOf(0), false, key(c, s))
            }
            ss.random(rnd).let { s -> out += build(s.s, s.tok, listOf(s.s) + s.alt, s.mean(b).firstOrNull().orEmpty(), s.r, key(c, s), toTarget = true) }
        }
        val ws = sec?.words.orEmpty().shuffled(rnd).take(if (ss.isEmpty()) 8 else 4)
        ws.forEachIndexed { i, wd -> out += when (i % 3) { 0 -> meaning(wd); 1 -> targetWord(wd); else -> if (audio) listen(wd) else meaning(wd) } }
        return out
    }

    private fun wordsLesson(c: Chapter, plan: LessonPlan): List<Task> {
        val ws = plan.words.mapNotNull { course.word(it) }
        val out = mutableListOf<Task>()
        val checks = ArrayDeque<Task>()
        // Japanese, Chinese, Korean: the new characters of the new words, a few a lesson, met right after their word
        val script = if (w.settings.glyphs) Scripts.cached(lang) else null
        val fresh = mutableListOf<String>()
        val cap = when (c.level) { "A1" -> 3; "A2" -> 3; else -> 2 }
        for ((i, wd) in ws.withIndex()) {
            out += NewWord(wd, Keys.word(lang, wd.id))
            if (script != null) for (ch in Scripts.letters(lang, wd.w, script)) {
                if (fresh.size >= cap) break
                if (ch in fresh || Scripts.met(w, lang, ch)) continue
                val g = script.glyphs[ch] ?: continue
                fresh += ch
                out += NewGlyph(ch, g, if (audio && !g.bySense) ch else null, wd)
                out += Write(ch, g, cue(g), true, null)
            }
            // a check of the previous word after each new one, so the new ones are tried while still fresh
            checks.removeFirstOrNull()?.let { out += it }
            checks += when ((i + rnd.nextInt(2)) % 4) {
                0 -> meaning(wd)
                1 -> targetWord(wd)
                2 -> if (audio) listen(wd) else meaning(wd)
                else -> if (wd.pic.isNotEmpty()) picture(wd) else targetWord(wd)
            }
        }
        out.addAll(checks)
        // each new character asked once (which one is it / what it says) – that puts it into the writing trainer's reviews
        if (script != null) fresh.forEachIndexed { k, ch -> glyphTask(script, ch, if (k % 2 == 0) 1 else 0)?.let { out += it } }
        if (ws.size >= 3) pairs(ws)?.let { out += it }
        out += sentenceTasks(c, plan.sentences)
        if (abilities.has(Ability.NEW_WORDS) && ws.isNotEmpty()) out += typeWord(ws.random(rnd))
        return out
    }

    private fun grammarLesson(c: Chapter, plan: LessonPlan): List<Task> {
        val g = course.grammar(plan.grammar!!) ?: return emptyList()
        val out = mutableListOf<Task>(Rule(g))
        g.drills.shuffled(rnd).take(8).forEach { out += gap(g, it) }
        out += sentenceTasks(c, plan.sentences)
        return out
    }

    private fun dialogLesson(c: Chapter): List<Task> {
        val d = c.dialog ?: return emptyList()
        val out = mutableListOf<Task>(Story(d))
        d.questions.forEach { q ->
            val opts = q.opts[b] ?: q.opts.values.firstOrNull() ?: return@forEach
            val order = opts.indices.shuffled(rnd)
            out += Pick(PickKind.QUESTION, q.q.inBase(), "", null, "", order.map { opts[it] }, order.indexOf(q.a), false, null, about = d)
        }
        d.lines.filter { it.who == "pet" }.shuffled(rnd).take(2).forEach { l ->
            out += if (mic) Speak(l.s, l.r, l.t.inBase(), tts, null) else build(l.s, l.tok, listOf(l.s), l.t.inBase(), l.r, null, toTarget = true)
        }
        d.lines.filter { it.who == "local" }.shuffled(rnd).take(1).forEach { l -> out += build(l.s, l.tok, listOf(l.t.inBase()), l.t.inBase(), l.r, null, toTarget = false) }
        return out
    }

    /** The chapter's text: read and heard, its questions, two of its lines put together again (into the base language: it is new text). */
    private fun readingLesson(c: Chapter): List<Task> {
        val d = c.reading ?: return emptyList()
        val out = mutableListOf<Task>(Reading(d, "bld_${lang}_${c.place}"))
        d.questions.forEach { q ->
            val opts = q.opts[b] ?: q.opts.values.firstOrNull() ?: return@forEach
            val order = opts.indices.shuffled(rnd)
            out += Pick(PickKind.QUESTION, q.q.inBase(), "", null, "", order.map { opts[it] }, order.indexOf(q.a), false, null, about = d)
        }
        d.lines.filter { Check.words(it.s).size in 3..12 }.shuffled(rnd).take(2).forEachIndexed { k, l ->
            out += if (k == 0 && audio) Pick(PickKind.MEANING, l.s, hint(l.s, l.r), l.s, "", readingOpts(d, l).first, readingOpts(d, l).second, false, null)
            else build(l.s, l.tok, listOf(l.t.inBase()), l.t.inBase(), l.r, null, toTarget = false)
        }
        return out
    }

    private val optCache = HashMap<Line, Pair<List<String>, Int>>()
    private fun readingOpts(d: Dialog, l: Line): Pair<List<String>, Int> = optCache.getOrPut(l) {
        val right = l.t.inBase()
        val opts = (listOf(right) + d.lines.map { it.t.inBase() }.filter { it != right && it.isNotEmpty() }.shuffled(rnd)).distinct().take(3)
        val order = opts.indices.shuffled(rnd)
        order.map { opts[it] } to order.indexOf(0)
    }

    /** Each sentence turned into a different task: build it, build its meaning, type it, hear it, say it. */
    private fun sentenceTasks(c: Chapter, ss: List<Sentence>): List<Task> = ss.mapIndexed { i, s ->
        val key = Keys.sentence(lang, c.id, c.sentences.indexOf(s))
        // the first meeting with a sentence is understanding it (or reading it aloud), never writing it from memory
        if (key in w.cards) sentenceTask(s, key, i + rnd.nextInt(3))
        else if (mic && (i + rnd.nextInt(2)) % 3 == 2) Speak(s.s, s.r, s.mean(b).firstOrNull().orEmpty(), tts, key)
        else build(s.s, s.tok, s.mean(b), s.mean(b).firstOrNull().orEmpty(), s.r, key, toTarget = false)
    }

    fun sentenceTask(s: Sentence, key: String, n: Int): Task {
        val meaning = s.mean(b)
        val kinds = buildList {
            add(0); add(1)
            if (spaces) add(2)
            if (audio) add(3)
            if (mic) { add(4); if (abilities.has(Ability.SPEAK)) add(4) }
            if (audio && abilities.has(Ability.LISTEN)) add(3)
        }
        return when (kinds[n.mod(kinds.size)]) {
            0 -> build(s.s, s.tok, listOf(s.s) + s.alt, meaning.firstOrNull().orEmpty(), s.r, key, toTarget = true)
            1 -> build(s.s, s.tok, meaning, meaning.firstOrNull().orEmpty(), s.r, key, toTarget = false)
            2 -> Type(meaning.firstOrNull().orEmpty(), null, listOf(s.s) + s.alt, true, false, spaces, key, roman = s.r)
            3 -> if (spaces) Type("", s.s, listOf(s.s) + s.alt, true, true, true, key)
            else build(s.s, s.tok, listOf(s.s), "", s.r, key, toTarget = true, listen = true)
            else -> Speak(s.s, s.r, meaning.firstOrNull().orEmpty(), tts, key)
        }
    }

    /** A build task. toTarget: tiles in the target language, prompt in the base; otherwise the other way round. */
    private fun build(target: String, tok: List<String>, right: List<String>, meaning: String, roman0: String, key: String?, toTarget: Boolean, listen: Boolean = false): Build {
        val roman = hint(target, roman0)
        return if (toTarget) {
            val tiles = course.tiles(target, tok)
            val extra = distractorTiles(tiles, target = true)
            Build(if (listen) "" else meaning, if (listen) "" else "", if (audio) target else null, (tiles + extra).shuffled(rnd), right, true, spaces, key)
        } else {
            val tiles = Check.words(meaning)
            val extra = distractorTiles(tiles, target = false)
            Build(target, roman, if (audio) target else null, (tiles + extra).shuffled(rnd), right, false, true, key)
        }
    }

    private fun distractorTiles(tiles: List<String>, target: Boolean): List<String> {
        val pool = course.tilePool(if (target) null else b)
        val have = tiles.map { Check.norm(it) }.toMutableSet()
        val want = if (tiles.size <= 3) 2 else 3
        val out = mutableListOf<String>()
        var tries = 0
        while (out.size < want && tries++ < 80 && pool.isNotEmpty()) {
            val (tile, norm) = pool[rnd.nextInt(pool.size)]
            if (have.add(norm)) out += tile
        }
        return out
    }

    fun meaning(wd: Word): Pick {
        val right = wd.mean(b).first()
        val opts = (listOf(right) + others(wd) { it.mean(b).first() }).distinct().take(4)
        val order = opts.indices.shuffled(rnd)
        return Pick(PickKind.MEANING, wd.w, roman(wd), if (audio) wd.w else null, "", order.map { opts[it] }, order.indexOf(0), false, Keys.word(lang, wd.id))
    }

    fun targetWord(wd: Word): Pick {
        val opts = (listOf(wd.w) + others(wd) { it.w }).distinct().take(4)
        val order = opts.indices.shuffled(rnd)
        return Pick(PickKind.WORD, wd.mean(b).first(), "", null, "", order.map { opts[it] }, order.indexOf(0), true, Keys.word(lang, wd.id))
    }

    fun listen(wd: Word): Pick {
        val opts = (listOf(wd.w) + others(wd, near = true) { it.w }).distinct().take(4)
        val order = opts.indices.shuffled(rnd)
        return Pick(PickKind.LISTEN, "", "", wd.w, "", order.map { opts[it] }, order.indexOf(0), true, Keys.word(lang, wd.id))
    }

    fun picture(wd: Word): Pick {
        val opts = (listOf(wd.w) + others(wd) { it.w }).distinct().take(3)
        val order = opts.indices.shuffled(rnd)
        return Pick(PickKind.PICTURE, wd.mean(b).first(), "", null, wd.pic, order.map { opts[it] }, order.indexOf(0), true, Keys.word(lang, wd.id))
    }

    fun typeWord(wd: Word) = Type(wd.mean(b).first(), null, listOf(wd.w) + (if (wd.k.isNotEmpty()) listOf(wd.k) else emptyList()) + bareArticle(wd.w), true, false, spaces, Keys.word(lang, wd.id), roman = wd.r)

    /** «el café» may be typed as «café». */
    private fun bareArticle(w: String): List<String> {
        val parts = w.split(' ')
        return if (parts.size == 2 && parts[0].length <= 4 && lang in Tongue.ARTICLED) listOf(parts[1]) else emptyList()
    }

    /** Up to five pairs, no two sharing a word or any meaning: two «до скорого» could only be told apart by guessing. */
    private fun pairs(ws: List<Word>): Pairs? {
        val seenW = HashSet<String>(); val seenM = HashSet<String>()
        val pick = ws.filter { wd ->
            val means = wd.mean(b).map { it.trim().lowercase() }
            val free = wd.w.trim().lowercase() !in seenW && means.none { it in seenM }
            if (free) { seenW += wd.w.trim().lowercase(); seenM += means }
            free
        }.take(5)
        if (pick.size < 3) return null
        return Pairs(pick.map { it.w to it.mean(b).first() }, pick.map { Keys.word(lang, it.id) })
    }

    fun gap(g: Grammar, d: Drill): Pick {
        val order = d.opts.indices.shuffled(rnd)
        return Pick(PickKind.GAP, d.s, "", null, "", order.map { d.opts[it] }, order.indexOf(d.opts.indexOf(d.a)), true,
            Keys.grammar(lang, g.id), hint = d.t.inBase(), why = d.why.inBase())
    }

    /** The reading under a word; the parts whose letters are all known fade away (the writing trainer). */
    private fun roman(wd: Word): String {
        val showK = !Scripts.reads(w, lang, wd.w)
        val showR = !Scripts.reads(w, lang, wd.k.ifEmpty { wd.w })
        return listOfNotNull(wd.k.takeIf { showK }, wd.r.takeIf { showR }).filter { it.isNotEmpty() && it != wd.w }.joinToString(" · ")
    }

    /** The transcription of a sentence, unless all its letters are known. */
    private fun hint(text: String, roman: String) = if (Scripts.reads(w, lang, text)) "" else roman

    /** Other words to choose from: the same chapter first, then any; [near] prefers look-alikes (for listening). */
    private fun <T> others(wd: Word, near: Boolean = false, f: (Word) -> T): List<T> {
        val chapter = course.chapterOfWord(wd.id)?.words.orEmpty().filter { it.id != wd.id }
        // never a word that shares a meaning with this one: «Bis später» beside «Bis bald» would be a second right answer
        val means = wd.mean(b).map { it.trim().lowercase() }.toSet()
        var pool = (chapter.shuffled(rnd) + allWords.filter { it.id != wd.id }.shuffled(rnd)).distinctBy { it.id }
            .filter { o -> o.w != wd.w && o.mean(b).none { it.trim().lowercase() in means } }
        if (near) pool = pool.take(20).sortedByDescending { Check.near(it.w, wd.w) }
        val mine = f(wd)
        return pool.map(f).filter { it != mine }.distinct().take(3)
    }

    // ——— review and practice ———

    /** Up to [n] tasks from what is due, oldest due first. */
    fun reviews(n: Int, only: (String) -> Boolean = { true }): List<Task> {
        val due = w.cards.filter { (k, c) -> k.startsWith("$lang|") && only(k) && c.due() <= now }.entries.sortedBy { it.value.due() }
        return due.take(n).mapNotNull { taskFor(it.key) }
    }

    fun taskFor(key: String): Task? {
        val parts = key.split('|')
        return when (parts.getOrNull(1)) {
            "w" -> course.word(parts[2])?.let { wd ->
                when (rnd.nextInt(if (audio) 4 else 3)) {
                    0 -> meaning(wd); 1 -> targetWord(wd); 2 -> if (spaces) typeWord(wd) else meaning(wd); else -> listen(wd)
                }
            }
            "s" -> course.chapter(parts[2])?.sentences?.getOrNull(parts[3].toIntOrNull() ?: -1)?.let { sentenceTask(it, key, rnd.nextInt(6)) }
            "g" -> course.grammar(parts[2])?.let { g -> g.drills.randomOrNull(rnd)?.let { gap(g, it) } }
            "c" -> Scripts.cached(lang)?.let { d -> glyphTask(d, parts[2], rnd.nextInt(3)) }
            else -> null
        }
    }

    /** Practice of what is due; when nothing is due, of the weakest things met. */
    fun review(size: Int): Lesson {
        var tasks = reviews(size)
        if (tasks.size < size) {
            val weak = w.cards.filter { it.key.startsWith("$lang|") }.entries.sortedBy { it.value.recall(now) }.map { it.key }
            tasks = tasks + weak.filter { k -> tasks.none { it.card == k } }.take(size - tasks.size).mapNotNull { taskFor(it) }
        }
        return Lesson(LessonKind.REVIEW, lang, tasks.shuffled(rnd), title = tr("Повторение", "Review"))
    }

    /** A minute of quick choices over the words met so far. */
    /**
     * A quiz over the whole vocabulary (#10): words from every chapter met, half of them the ones fading most
     * (never practised first – such as the words of chapters a test opened), half picked at random.
     */
    fun vocabQuiz(st: Studied, size: Int): Lesson {
        val all = st.words.distinctBy { it.id }.shuffled(rnd)
        val weak = all.sortedBy { w.cards[Keys.word(lang, it.id)]?.recall(now) ?: -1.0 }.take(size / 2)
        val pick = (weak + (all - weak.toSet()).take(size - weak.size)).shuffled(rnd)
        return Lesson(LessonKind.REVIEW, lang, pick.mapNotNull { taskFor(Keys.word(lang, it.id)) }, title = tr("Весь словарь", "All words"))
    }

    fun blitz(st: Studied): Lesson {
        val pool = st.words.shuffled(rnd)
        val tasks = (pool + pool.shuffled(rnd)).take(60).mapIndexed { j, wd -> if (j % 2 == 0) meaning(wd) else targetWord(wd) }
        return Lesson(LessonKind.REVIEW, lang, tasks, title = tr("Блиц", "Blitz"), blitz = true)
    }

    /** A festive lesson: the festival's words both ways, heard if there is a voice; the choices come from the same festival. */
    fun festival(f: Festival): Lesson {
        val ws = f.words
        fun opts(right: String, all: List<String>): Pair<List<String>, Int> {
            val o = (listOf(right) + all.filter { it != right }.shuffled(rnd)).distinct().take(4)
            val order = o.indices.shuffled(rnd)
            return order.map { o[it] } to order.indexOf(0)
        }
        val tasks = mutableListOf<Task>()
        ws.shuffled(rnd).forEach { wd ->
            val (o, a) = opts(wd.mean(b).first(), ws.map { it.mean(b).first() })
            tasks += Pick(PickKind.MEANING, wd.w, roman(wd), if (audio) wd.w else null, "", o, a, false, null)
        }
        ws.shuffled(rnd).forEach { wd ->
            val (o, a) = opts(wd.w, ws.map { it.w })
            tasks += Pick(PickKind.WORD, wd.mean(b).first(), "", null, "", o, a, true, null)
        }
        if (audio) ws.shuffled(rnd).take(4).forEach { wd ->
            val (o, a) = opts(wd.w, ws.map { it.w })
            tasks += Pick(PickKind.LISTEN, "", "", wd.w, "", o, a, true, null)
        }
        return Lesson(LessonKind.REVIEW, lang, tasks, title = f.title, fest = f.id)
    }

    // ——— the writing trainer ———

    /** A letter asked one of three ways: 0 – what it says, 1 – which one it is, 2 – write it from memory. */
    fun glyphTask(d: ScriptData, c: String, kind: Int): Task? {
        val g = d.glyphs[c] ?: return null
        val key = Scripts.key(lang, c)
        val fam = d.family[c]
        val pool = d.all.filter { it != c && d.family[it] == fam }.shuffled(rnd)
        fun answer(x: Glyph) = if (x.bySense) x.meaning else x.reading
        return when (kind) {
            0 -> {
                val opts = (listOf(answer(g)) + pool.mapNotNull { d.glyphs[it]?.let(::answer) }.filter { it.isNotEmpty() }).distinct().take(4)
                val order = opts.indices.shuffled(rnd)
                Pick(PickKind.MEANING, c, "", if (audio) c else null, "", order.map { opts[it] }, order.indexOf(0), false, key)
            }
            1 -> {
                val opts = (listOf(c) + pool).distinct().take(4)
                val order = opts.indices.shuffled(rnd)
                if (audio && !g.bySense) Pick(PickKind.LISTEN, "", "", c, "", order.map { opts[it] }, order.indexOf(0), true, key)
                else Pick(PickKind.WORD, answer(g), "", null, "", order.map { opts[it] }, order.indexOf(0), true, key)
            }
            else -> Write(c, g, cue(g), false, key)
        }
    }

    private fun cue(g: Glyph) = listOf(g.reading, g.meaning).filter { it.isNotEmpty() }.distinct().joinToString(" · ")

    /** New letters: each shown and traced, then asked both ways and written from memory, mixed. */
    fun script(d: ScriptData, fresh: List<String>, title: String): Lesson {
        val tasks = mutableListOf<Task>()
        for (c in fresh) {
            val g = d.glyphs[c] ?: continue
            tasks += NewGlyph(c, g, if (audio) c else null)
            tasks += Write(c, g, cue(g), true, null)
        }
        val drills = fresh.flatMap { c -> listOfNotNull(glyphTask(d, c, 0), glyphTask(d, c, 1)) }.shuffled(rnd) +
            fresh.shuffled(rnd).mapNotNull { glyphTask(d, it, 2) }
        return Lesson(LessonKind.REVIEW, lang, tasks + drills, title = title)
    }

    /** Letters that are due, else the weakest met; a third of them written. */
    fun scriptReview(d: ScriptData, size: Int): Lesson {
        var keys = w.cards.filter { (k, c) -> k.startsWith("$lang|c|") && c.due() <= now }.entries.sortedBy { it.value.due() }.map { it.key }
        if (keys.size < size) keys = keys + w.cards.filter { it.key.startsWith("$lang|c|") && it.key !in keys }.entries.sortedBy { it.value.recall(now) }.map { it.key }
        val tasks = keys.take(size).mapIndexedNotNull { i, k -> glyphTask(d, k.substringAfterLast('|'), if (i % 3 == 2) 2 else rnd.nextInt(2)) }
        return Lesson(LessonKind.REVIEW, lang, tasks, title = tr("Прописи: повторение", "Writing: review"))
    }

    /** One letter, on its own: trace it, then from memory. */
    fun glyph(d: ScriptData, c: String): Lesson {
        val g = d.glyphs[c] ?: return Lesson(LessonKind.REVIEW, lang, emptyList())
        return Lesson(LessonKind.REVIEW, lang, listOf(Write(c, g, cue(g), true, null), Write(c, g, cue(g), false, Scripts.key(lang, c))), title = c)
    }

    fun mistakes(size: Int): Lesson {
        val keys = w.mistakes.filter { it.key.startsWith("$lang|") && it.value > 0 }.entries.sortedByDescending { it.value }.map { it.key }
        val tasks = keys.take(size).mapNotNull { taskFor(it) }
        return Lesson(LessonKind.REVIEW, lang, tasks, title = tr("Работа над ошибками", "Fix mistakes"))
    }

    fun listening(st: Studied, size: Int): Lesson {
        val tasks = mutableListOf<Task>()
        st.words.shuffled(rnd).take(size / 2).forEach { tasks += listen(it) }
        st.sentences.shuffled(rnd).take(size - tasks.size).forEach { (c, i) ->
            val s = c.sentences[i]
            tasks += if (spaces) Type("", s.s, listOf(s.s) + s.alt, true, true, true, Keys.sentence(lang, c.id, i))
            else build(s.s, s.tok, listOf(s.s), "", s.r, Keys.sentence(lang, c.id, i), toTarget = true, listen = true)
        }
        return Lesson(LessonKind.REVIEW, lang, tasks.shuffled(rnd), title = tr("Аудирование", "Listening"))
    }

    /** Writing only (#27): words and sentences typed from their meaning, nothing to pick from. */
    fun writing(st: Studied, size: Int): Lesson {
        val tasks = mutableListOf<Task>()
        st.words.distinctBy { it.id }.shuffled(rnd).take(size / 2).forEach { tasks += typeWord(it) }
        st.sentences.shuffled(rnd).take(size - tasks.size).forEach { (c, i) ->
            val s = c.sentences[i]
            s.mean(b).firstOrNull()?.let { tasks += Type(it, null, listOf(s.s) + s.alt, true, false, spaces, Keys.sentence(lang, c.id, i), roman = s.r) }
        }
        return Lesson(LessonKind.REVIEW, lang, tasks.shuffled(rnd), title = tr("Письмо", "Writing"))
    }

    fun speaking(st: Studied, size: Int): Lesson {
        val tasks = st.sentences.shuffled(rnd).take(size).map { (c, i) ->
            val s = c.sentences[i]
            Speak(s.s, s.r, s.mean(b).firstOrNull().orEmpty(), tts, Keys.sentence(lang, c.id, i))
        }
        return Lesson(LessonKind.REVIEW, lang, tasks, title = tr("Говорение", "Speaking"))
    }

    /** Shadowing: hear a sentence or a dialog line, repeat it with the voice. */
    fun shadowing(st: Studied, size: Int): Lesson {
        val lines = st.sentences.shuffled(rnd).take(size).map { (c, i) ->
            val s = c.sentences[i]
            Speak(s.s, s.r, s.mean(b).firstOrNull().orEmpty(), tts, Keys.sentence(lang, c.id, i), shadow = true)
        }
        return Lesson(LessonKind.REVIEW, lang, lines, title = tr("Тень", "Shadowing"))
    }

    fun grammarDrill(st: Studied, size: Int, only: String? = null): Lesson {
        val tasks = st.grammar.filter { only == null || it.id == only }.flatMap { g -> g.drills.map { g to it } }.shuffled(rnd).take(size).map { (g, d) -> gap(g, d) }
        return Lesson(LessonKind.REVIEW, lang, tasks, title = tr("Грамматика", "Grammar"), grammarDrill = true)
    }

    /**
     * The placement test: [PLACE_EACH] questions per level, A1 first – words both ways and grammar gaps from all over the level.
     * It stops at the first level with [PLACE_STOP] mistakes; the levels before it open at once.
     */
    fun placement(): Lesson {
        val tasks = mutableListOf<Task>()
        val levels = mutableListOf<String>()
        for (lv in Tips.LEVELS) {
            val chs = course.chapters.filter { it.level == lv }
            if (chs.isEmpty()) continue
            val ws = chs.flatMap { it.words }.shuffled(rnd).take(4)
            val gs = chs.flatMap { c -> c.grammar.flatMap { g -> g.drills.map { g to it } } }.shuffled(rnd).take(PLACE_EACH - ws.size)
            val block = ws.mapIndexed { j, wd -> if (j % 2 == 0) meaning(wd) else targetWord(wd) } + gs.map { (g, d) -> gap(g, d) }
            block.shuffled(rnd).forEach { tasks += it; levels += lv }
        }
        return Lesson(LessonKind.REVIEW, lang, tasks, title = tr("Тест на уровень", "Placement test"), place = levels)
    }

    /** A level exam: words, rules and sentences from all over the level; passing it opens every chapter of it. */
    fun levelTest(level: String): Lesson {
        val chs = course.chapters.filter { it.level == level }
        val tasks = mutableListOf<Task>()
        chs.flatMap { it.words }.distinctBy { it.id }.shuffled(rnd).take(6).forEach { tasks += if (rnd.nextBoolean()) meaning(it) else targetWord(it) }
        chs.flatMap { c -> c.grammar.flatMap { g -> g.drills.map { g to it } } }.shuffled(rnd).take(4).forEach { (g, d) -> tasks += gap(g, d) }
        chs.flatMap { c -> c.sentences.indices.map { c to it } }.shuffled(rnd).take(16 - tasks.size).forEach { (c, i) ->
            tasks += sentenceTask(c.sentences[i], Keys.sentence(lang, c.id, i), rnd.nextInt(2))
        }
        return Lesson(LessonKind.TEST, lang, tasks.shuffled(rnd), title = tr("Экзамен уровня $level", "Level $level test"), level = level)
    }

    /** A chapter test: words, sentences and drills mixed; passing it opens the whole chapter. */
    fun test(c: Chapter): Lesson {
        val tasks = mutableListOf<Task>()
        c.words.shuffled(rnd).take(4).forEach { tasks += if (rnd.nextBoolean()) meaning(it) else targetWord(it) }
        c.grammar.flatMap { g -> g.drills.map { g to it } }.shuffled(rnd).take(3).forEach { (g, d) -> tasks += gap(g, d) }
        c.sentences.shuffled(rnd).take(5).forEach { s -> tasks += sentenceTask(s, Keys.sentence(lang, c.id, c.sentences.indexOf(s)), rnd.nextInt(2)) }
        return Lesson(LessonKind.TEST, lang, tasks.shuffled(rnd), LessonPlan(c.id, -1, LessonKind.TEST, emptyList(), emptyList(), null), c.title.inBase())
    }

    /** A section's short test (#50): its words, rules and sentences. Passed while it is the section in hand, its lessons count as done. */
    fun sectionTest(c: Chapter, sec: Section): Lesson {
        val tasks = mutableListOf<Task>()
        sec.words.shuffled(rnd).take(5).forEach { tasks += if (rnd.nextBoolean()) meaning(it) else targetWord(it) }
        sec.grammar.flatMap { g -> g.drills.map { g to it } }.shuffled(rnd).take(2).forEach { (g, d) -> tasks += gap(g, d) }
        sec.plans.flatMap { it.sentences }.distinct().shuffled(rnd).take(4).forEach { s ->
            val i = c.sentences.indexOf(s)
            if (i >= 0) tasks += sentenceTask(s, Keys.sentence(lang, c.id, i), rnd.nextInt(2))
        }
        return Lesson(LessonKind.TEST, lang, tasks.shuffled(rnd), LessonPlan(c.id, -1, LessonKind.TEST, emptyList(), emptyList(), null, section = sec.key), sec.title.inBase())
    }
}

/** A hint for typing (#26): each word keeps its first and last letter, the rest are dots – «the train» → «t·e t···n». */
fun lettersHint(s: String): String = Regex("\\p{L}+").replace(s) { m ->
    val w = m.value
    when (w.length) {
        1 -> "·"
        2 -> w.take(1) + "·"
        else -> w.first() + "·".repeat(w.length - 2) + w.last()
    }
}
