package app.echoling

import app.echoling.domain.Build
import app.echoling.domain.Catalog
import app.echoling.domain.Chapter
import app.echoling.domain.Course
import app.echoling.domain.CourseHead
import app.echoling.domain.Engine
import app.echoling.domain.Grade
import app.echoling.domain.Lang
import app.echoling.domain.Lesson
import app.echoling.domain.LessonKind
import app.echoling.domain.LessonResult
import app.echoling.domain.Maker
import app.echoling.domain.Pairs
import app.echoling.domain.Pick
import app.echoling.domain.Speak
import app.echoling.domain.Studied
import app.echoling.domain.Type
import app.echoling.domain.World
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

/** Every course, walked end to end through the engine: every lesson builds sane tasks, finishing it moves the progress on. */
class CourseFlowTest {
    private val root = File("src/main/assets/course")

    private fun load(lang: String): Course {
        val dir = File(root, lang)
        val head = Course.JSON.decodeFromString(CourseHead.serializer(), File(dir, "course.json").readText())
        val units = dir.listFiles { f -> f.name.matches(Regex("""u\d+\.json""")) }!!.sortedBy { it.name.drop(1).substringBefore('.').toInt() }
        val meta = Course.JSON.decodeFromString(
            kotlinx.serialization.builtins.MapSerializer(kotlinx.serialization.serializer<String>(), kotlinx.serialization.builtins.ListSerializer(app.echoling.domain.SectionMeta.serializer())),
            File(root, "sections.json").readText(),
        )
        return Course(head, units.map { Course.JSON.decodeFromString(Chapter.serializer(), it.readText()) }, meta)
    }

    private fun sane(l: Lesson, where: String) {
        assertTrue("$where: empty lesson", l.tasks.isNotEmpty())
        for (t in l.tasks) when (t) {
            is Pick -> {
                assertTrue("$where: pick needs 2+ options: $t", t.options.size >= 2)
                assertTrue("$where: answer out of range: $t", t.answer in t.options.indices)
                assertEquals("$where: duplicate options: ${t.options}", t.options.size, t.options.map { it.lowercase().trim() }.toSet().size)
            }
            is Build -> {
                assertTrue("$where: build without answer", t.right.isNotEmpty())
                assertTrue("$where: build needs tiles: $t", t.tiles.size >= 2)
            }
            is Type -> assertTrue("$where: type without answer", t.right.any { it.isNotBlank() })
            is Pairs -> assertTrue("$where: pairs ${t.pairs}", t.pairs.size in 3..5 && t.pairs.map { it.first.lowercase() }.toSet().size == t.pairs.size &&
                t.pairs.map { it.second.lowercase() }.toSet().size == t.pairs.size)
            is Speak -> assertTrue("$where: speak empty", t.text.isNotBlank())
            else -> {}
        }
    }

    private fun walk(lang: String, ru: Boolean) {
        Lang.ru = ru
        val course = load(lang)
        val today = 20_000L
        var now = today * 86_400_000L + 10 * 3_600_000L
        var w = Engine.start(World(), lang, Catalog.ofLang(lang).firstOrNull()?.key ?: "hygge", today)
        for (c in course.chapters) {
            val plans = course.lessons(c)
            assertTrue("$lang ${c.id}: no lessons", plans.isNotEmpty())
            for (plan in plans) {
                val l = Maker(course, w, Random(plan.n + c.id.hashCode()), now).lesson(plan)
                sane(l, "$lang ${c.id} #${plan.n} ${plan.kind}")
                val cards = l.tasks.mapNotNull { it.card } + l.tasks.filterIsInstance<Pairs>().flatMap { it.cards }
                val r = LessonResult(l.kind, lang, c.id, plan.n, cards.associateWith { Grade.GOOD }, right = l.tasks.size, wrong = 0, seconds = 300,
                    newWords = plan.words.size)
                val before = w.progress.lessonsDone(c.id)
                w = Engine.finish(w, r, course, now, today, null).first
                assertEquals("$lang ${c.id}: progress after #${plan.n}", before + 1, w.progress.lessonsDone(c.id))
                now += 600_000L
            }
            sane(Maker(course, w, Random(3), now).test(c), "$lang ${c.id} test")
            for (sec in course.sections(c)) sane(Maker(course, w, Random(4), now).sectionTest(c, sec), "$lang ${c.id} ${sec.key} section test")
        }
        val st = Studied(course, w.progress)
        assertEquals(course.chapters.sumOf { it.words.size }, st.words.distinctBy { it.id }.size)
        val m = Maker(course, w, Random(9), now + 40L * 86_400_000L)
        sane(m.review(15), "$lang review")
        sane(m.listening(st, 10), "$lang listening")
        sane(m.speaking(st, 8), "$lang speaking")
        sane(m.grammarDrill(st, 12), "$lang grammar")
        assertTrue("$lang: the team should have eaten", w.pets.first().food > 0)
    }

    /** Every course but [skip], a few at a time: each has a world of its own, and one after another they take a quarter of an hour. */
    private fun walkAll(skip: String, ru: Boolean) {
        Lang.ru = ru
        val pool = java.util.concurrent.Executors.newFixedThreadPool((Runtime.getRuntime().availableProcessors() / 2).coerceIn(1, 6))
        try {
            root.list()!!.filter { File(root, it).isDirectory && it != skip }.sorted().map { lang -> pool.submit { walk(lang, ru) } }
                .forEach { try { it.get() } catch (e: java.util.concurrent.ExecutionException) { throw e.cause ?: e } }
        } finally { pool.shutdownNow() }
    }

    @Test fun everyCourseFromEnglish() {
        walkAll(skip = "en", ru = false)
    }

    @Test fun everyCourseFromRussian() {
        walkAll(skip = "ru", ru = true)
    }

    @Test fun reviewKindIsReview() {
        Lang.ru = false
        val course = load("es")
        val w = Engine.start(World(), "es", "sobremesa", 20_000L)
        assertEquals(LessonKind.REVIEW, Maker(course, w, Random(1), 0).review(5).kind)
    }
}
