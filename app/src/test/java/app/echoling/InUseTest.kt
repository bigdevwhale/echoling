package app.echoling

import app.echoling.domain.Chapter
import app.echoling.domain.Course
import app.echoling.domain.CourseHead
import app.echoling.domain.Cutter
import app.echoling.domain.Found
import app.echoling.domain.Lang
import app.echoling.domain.LessonKind
import app.echoling.domain.Maker
import app.echoling.domain.Pet
import app.echoling.domain.Progress
import app.echoling.domain.Settings
import app.echoling.domain.Story
import app.echoling.domain.Studied
import app.echoling.domain.Walk
import app.echoling.domain.WalkFind
import app.echoling.domain.Walks
import app.echoling.domain.World
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

/** Words in sentences (#61), a town searched through (#58), a section's phrases (#34). */
class InUseTest {
    private val root = File("src/main/assets/course")
    private fun load(lang: String, n: Int): Course {
        val dir = File(root, lang)
        return Course(Course.JSON.decodeFromString(CourseHead.serializer(), File(dir, "course.json").readText()),
            (1..n).map { Course.JSON.decodeFromString(Chapter.serializer(), File(dir, "u$it.json").readText()) })
    }

    @Test fun everyLanguageShowsItsWordsInSentences() {
        for (lang in root.list()!!.filter { File(root, it).isDirectory }.sorted()) {
            val c = load(lang, 50)
            val st = Studied(c, Progress(lang, tested = c.chapters.take(10).map { it.id }.toSet()))
            val t = System.nanoTime()
            val uses = Cutter.uses(c, st)
            val ms = (System.nanoTime() - t) / 1_000_000
            val words = st.words.distinctBy { it.id }.size
            val lines = uses.flatMap { it.lines }
            val marked = lines.count { (l, f) -> Cutter.spot(l.s, f) != null }
            println("$lang: ${uses.size} of $words words, marked $marked of ${lines.size}, $ms ms")
            assertTrue("$lang: only ${uses.size} of $words words have a sentence", uses.size >= words * 0.55)
            assertTrue("$lang: marked $marked of ${lines.size}", marked >= lines.size * 0.95)
            assertTrue(uses.all { it.lines.size in 1..3 && it.lines.all { (l, _) -> l.t["ru"].orEmpty().isNotEmpty() || l.t["en"].orEmpty().isNotEmpty() } })
        }
    }

    @Test fun nothingStudiedNothingShown() = load("es", 3).let { assertTrue(Cutter.uses(it, Studied(it, Progress("es"))).isEmpty()) }

    @Test fun theWordIsMarkedWhole() {
        assertEquals(3 until 7, Cutter.spot("La casa es grande.", "casa"))
        assertNull(Cutter.spot("Me voy a casarme.", "casa"))
        assertEquals(0 until 4, Cutter.spot("Casa.", "casa"))
        assertEquals(3 until 5, Cutter.spot("我想买裤子。", "裤子"))
    }

    @Test fun aTownSearchedThroughSendsThePetElsewhere() {
        Lang.ru = true
        val finds = mapOf("es" to listOf(WalkFind("a", "idiom", "x"), WalkFind("b", "recipe", "y")), "fr" to listOf(WalkFind("a", "idiom", "z")), "ru" to listOf(WalkFind("a", "idiom", "z")))
        val of = { l: String -> finds[l].orEmpty() }
        val w = World(settings = Settings(course = "es"), pets = listOf(Pet(1, "abbiocco", born = 0)))
        assertEquals(2, Walks.left(w, "es", of("es")))
        // a pet already out there will bring one of them
        assertEquals(1, Walks.left(w.copy(walks = listOf(Walk(1, "es", 0, 1))), "es", of("es")))
        val all = w.copy(finds = listOf(Found("es/a", 1, 1), Found("es/b", 1, 2)))
        assertEquals(0, Walks.left(all, "es", of("es")))
        // French is left; Russian is the learner's own
        assertEquals(listOf("fr"), Walks.towns(all, of).map { it.code })
    }

    @Test fun theSectionsPhrasesAreNotATalk() {
        val c = load("zh", 2)
        val m = Maker(c, World(settings = Settings(course = "zh")), Random(1), 0L)
        val plan = c.lessons(c.chapters[0]).first { it.kind == LessonKind.STORY }
        val s = m.lesson(plan).tasks.filterIsInstance<Story>().single()
        assertTrue(s.phrases)
        assertTrue(s.dialog.lines.all { it.who == "text" })
        val d = c.lessons(c.chapters[0]).first { it.kind == LessonKind.DIALOG }
        assertFalse(m.lesson(d).tasks.filterIsInstance<Story>().single().phrases)
    }
}
