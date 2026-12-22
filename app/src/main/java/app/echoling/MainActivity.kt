package app.echoling

import app.echoling.ui.shore.nextPlan
import android.content.Intent
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import app.echoling.ui.kit.C
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.lifecycleScope
import app.echoling.data.Courses
import app.echoling.data.Demo
import app.echoling.domain.Lang
import app.echoling.domain.Lesson
import app.echoling.domain.LessonKind
import app.echoling.domain.Walks
import app.echoling.domain.Maker
import app.echoling.domain.Pick
import app.echoling.domain.Studied
import app.echoling.domain.base
import app.echoling.ui.Root
import app.echoling.ui.Screen
import app.echoling.ui.stats.ShareReq
import app.echoling.ui.stats.CardKind
import app.echoling.ui.Tab
import app.echoling.ui.Ui
import app.echoling.ui.kit.EchoTheme
import app.echoling.ui.kit.Coach
import app.echoling.ui.kit.Still
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (BuildConfig.DEMO && BuildConfig.DEMO_LANG.isNotEmpty() && AppCompatDelegate.getApplicationLocales().toLanguageTags() != BuildConfig.DEMO_LANG) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(BuildConfig.DEMO_LANG)); return
        }
        Lang.ru = resources.configuration.locales[0].language == "ru"
        Still.on = BuildConfig.SHOTS
        val w = store.now()
        if (BuildConfig.DEMO && w.pets.isEmpty()) store.replace(Demo.world(this, store.today()))
        // the interface language is the base: a course in that same language can't be studied from it
        if (w.settings.onboarded && w.settings.course == base()) store.switchCourse(if (base() == "ru") "en" else "ru")
        val t = android.graphics.Color.TRANSPARENT
        setContent {
            val sys = androidx.compose.foundation.isSystemInDarkTheme()
            val settings = store.world.collectAsState().value.settings
            val theme = settings.theme
            val dark = when (theme) { 1 -> false; 2 -> true; else -> sys }
            C.dark = dark
            LaunchedEffect(dark) {
                val bar = if (dark) SystemBarStyle.dark(t) else SystemBarStyle.light(t, t)
                enableEdgeToEdge(statusBarStyle = bar, navigationBarStyle = bar)
            }
            EchoTheme { Root(store) }
        }
        handle(intent)
    }

    override fun onResume() {
        super.onResume()
        store.tick()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handle(intent)
    }

    /** «Share» and the text menu bring a word; the reminder opens the shore; demo builds open screens for screenshots. */
    private fun handle(intent: Intent?) {
        intent ?: return
        val open = intent.getStringExtra("open")
        intent.removeExtra("open")
        if (BuildConfig.DEMO && open != null) { lifecycleScope.launch { openDemo(open) }; return }
        if (!store.now().settings.onboarded) return
        // the widget's button (#40): the review, or the next lesson, straight away
        intent.getStringExtra("widget")?.let { what ->
            intent.removeExtra("widget")
            val w = store.now()
            Ui.home(Tab.SHORE)
            if (what.isNotEmpty()) lifecycleScope.launch {
                val c = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) { Courses.get(this@MainActivity, w.settings.course) } ?: return@launch
                val m = Maker(c, w, kotlin.random.Random(System.nanoTime()), System.currentTimeMillis())
                if (what == "review") Ui.start(m.review(15)) else nextPlan(c, w.progress)?.let { Ui.start(m.lesson(it)) }
            }
            return
        }
        val text = when (intent.action) {
            Intent.ACTION_SEND -> intent.getStringExtra(Intent.EXTRA_TEXT)
            Intent.ACTION_PROCESS_TEXT -> intent.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT)?.toString()
            else -> null
        }?.trim()
        if (!text.isNullOrEmpty()) {
            intent.action = null
            val word = if (text.length <= 40) text else ""
            Ui.adding = word to text.take(300)
        }
    }

    /** Demo builds only: `--es open shore|course|practice|pets|note|quests|shop|pet|egg|chapter|words|grammar|outings|passport|finds|settings|welcome|help|lesson`. */
    private suspend fun openDemo(what: String) {
        kotlinx.coroutines.delay(2500)
        val w = store.now()
        if (what.startsWith("lang:")) { store.switchCourse(what.removePrefix("lang:")); Ui.home(Tab.SHORE); return }
        if (what.startsWith("task:")) { demoTask(what.removePrefix("task:")); return }
        if (what.startsWith("plan:")) {
            // a real lesson of one kind from chapter 5, e.g. plan:STORY, plan:LISTEN, plan:SPEAK
            val c = Courses.get(this, w.settings.course) ?: return
            val ch = c.chapters.getOrNull(4) ?: return
            val plan = c.lessons(ch).firstOrNull { it.kind.name == what.removePrefix("plan:") } ?: return
            Ui.home(Tab.COURSE); Ui.start(Maker(c, w, kotlin.random.Random(4), System.currentTimeMillis()).lesson(plan)); return
        }
        when (what) {
            "shore" -> Ui.home(Tab.SHORE)
            "course" -> Ui.home(Tab.COURSE)
            "practice" -> Ui.home(Tab.PRACTICE)
            "pets" -> Ui.home(Tab.PETS)
            "note" -> { Ui.home(Tab.SHORE); Ui.noteOpen = true }
            "quests" -> { Ui.home(Tab.SHORE); Ui.questsOpen = true }
            "shop" -> { Ui.home(Tab.SHORE); Ui.shopOpen = true }
            "postcards" -> { Ui.home(Tab.SHORE); Ui.go(Screen.Postcards) }
            "script" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Script) }
            "journey" -> { Ui.home(Tab.PETS); Ui.petsTab = 2 }
            "sharecard" -> { Ui.home(Tab.PETS); Ui.petsTab = 2; Ui.share = ShareReq(CardKind.PROGRESS) }
            "glyph" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Script); Ui.glyph = intent.getStringExtra("c") }
            "placement" -> Courses.get(this, w.settings.course)?.let { c -> Ui.home(Tab.COURSE); Ui.start(Maker(c, w, kotlin.random.Random(3), System.currentTimeMillis()).placement()) }
            "langs" -> { Ui.home(Tab.SHORE); Ui.langOpen = true }
            "pet" -> { Ui.home(Tab.PETS); Ui.pet = w.leader?.id }
            "egg" -> { Ui.home(Tab.PETS); Ui.egg = w.eggs.firstOrNull()?.id }
            "chapter" -> { Ui.home(Tab.COURSE); Ui.chapter = Courses.get(this, w.settings.course)?.chapters?.getOrNull(4)?.id }
            "words" -> { Ui.home(Tab.COURSE); Ui.go(Screen.Words) }
            "grammar" -> { Ui.home(Tab.COURSE); Ui.go(Screen.Grammar) }
            "inuse" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.InUse) }
            "outings" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Outings) }
            "passport" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Passport) }
            "finds" -> { Ui.home(Tab.PETS); Ui.go(Screen.Finds) }
            "find" -> { Ui.home(Tab.PETS); Ui.find = Walks.of(this, w.settings.course).firstOrNull()?.let { "${w.settings.course}/${it.id}" } }
            "settings" -> { Ui.home(); Ui.go(Screen.Settings) }
            "test" -> Courses.get(this, w.settings.course)?.let { c -> Ui.start(Maker(c, w, kotlin.random.Random(2), System.currentTimeMillis()).test(c.chapters[4])) }
            "welcome" -> { Ui.closeSheets(); Ui.stack = listOf(Screen.Welcome) }
            "help" -> Coach.reset(this)
            "tips" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Tips) }
            "import" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Import) }
            "dark" -> store.settings { it.copy(theme = 2) }
            "light" -> store.settings { it.copy(theme = 1) }
            "diary" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Diary) }
            "library" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Library) }
            "article" -> { Ui.home(Tab.PRACTICE); Ui.article = Courses.articles(this, w.settings.course).firstOrNull()?.id; Ui.go(Screen.Article) }
            "hard" -> { Ui.home(Tab.PRACTICE); Ui.wordsHard = true; Ui.go(Screen.Words) }
            "word" -> { Ui.home(Tab.PRACTICE); Ui.go(Screen.Words); Ui.word = Courses.get(this, w.settings.course)?.chapters?.firstOrNull()?.words?.getOrNull(2)?.id }
            "shadow" -> Courses.get(this, w.settings.course)?.let { c -> Ui.start(Maker(c, w, kotlin.random.Random(2), System.currentTimeMillis()).shadowing(Studied(c, w.progress), 8)) }
        }
    }
}

/** Demo only: a lesson that opens on a task of one kind, e.g. `task:Build`, `task:Pick.LISTEN`, `task:Story`. */
private fun MainActivity.demoTask(kind: String) {
    val w = store.now()
    val course = Courses.get(this, w.settings.course) ?: return
    val m = Maker(course, w, kotlin.random.Random(5), System.currentTimeMillis())
    // lazily: lessons are built only until a task of that kind turns up
    val all = course.chapters.take(5).asSequence().flatMap { c -> course.lessons(c).asSequence().flatMap { m.lesson(it).tasks } + m.test(c).tasks }
    val (cls, sub) = kind.split('.').let { it[0] to it.getOrNull(1) }
    val first = all.firstOrNull { t -> t::class.simpleName == cls && (sub == null || (t as? Pick)?.kind?.name == sub) } ?: return
    Ui.home()
    Ui.start(Lesson(LessonKind.REVIEW, w.settings.course, listOf(first) + all.take(6).toList()))
}

/** Switches the app language: "" follows the phone, "ru" or "en" pins it. */
fun setLanguage(tag: String) = AppCompatDelegate.setApplicationLocales(if (tag.isEmpty()) LocaleListCompat.getEmptyLocaleList() else LocaleListCompat.forLanguageTags(tag))
fun currentLanguage(): String = AppCompatDelegate.getApplicationLocales().toLanguageTags().substringBefore('-')
