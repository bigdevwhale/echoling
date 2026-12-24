package app.echoling

import app.echoling.domain.Chapter
import app.echoling.domain.Course
import app.echoling.domain.CourseHead
import app.echoling.domain.Engine
import app.echoling.domain.LessonKind
import app.echoling.domain.LessonResult
import app.echoling.domain.Maker
import app.echoling.domain.Tips
import app.echoling.domain.World
import kotlinx.serialization.builtins.ListSerializer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

/** A level exam opens its level; «start from a level» closes what a test opened from there on. */
class LevelsTest {
    private val root = File("src/main/assets")
    private val now = 1_800_000_000_000L
    private val today = 20_000L

    private fun load(lang: String): Course {
        val dir = File(root, "course/$lang")
        val head = Course.JSON.decodeFromString(CourseHead.serializer(), File(dir, "course.json").readText())
        val units = dir.listFiles { f -> f.name.matches(Regex("""u\d+\.json""")) }!!.sortedBy { it.name.drop(1).substringBefore('.').toInt() }
        val meta = Course.JSON.decodeFromString(
            kotlinx.serialization.builtins.MapSerializer(kotlinx.serialization.serializer<String>(), ListSerializer(app.echoling.domain.SectionMeta.serializer())),
            File(root, "course/sections.json").readText(),
        )
        return Course(head, units.map { Course.JSON.decodeFromString(Chapter.serializer(), it.readText()) }, meta)
    }

    private fun placedAtC1(c: Course): World {
        val all = Tips.LEVELS.associateWith { 6 }
        val r = LessonResult(LessonKind.REVIEW, "es", null, -1, emptyMap(), right = 30, wrong = 0, seconds = 300, placeAsked = all)
        return Engine.finish(World(), r, c, now, today, null).first
    }

    @Test fun aChapterCanBeTakenAgain() {
        val c = load("es")
        val p0 = placedAtC1(c).courses.getValue("es")
        val third = c.chapters[2]
        val p1 = Engine.restart(p0.copy(gold = p0.gold + third.id, passed = p0.passed + "${third.id}|x"), third.id)
        assertFalse(third.id in p1.tested)
        assertFalse(third.id in p1.gold)
        assertEquals(0, p1.lessonsDone(third.id))
        assertTrue(p1.passed.none { it.startsWith("${third.id}|") })
        // the others stay as they were, and the chapter is the next to study
        assertEquals(p0.tested.size - 1, p1.tested.size)
        assertEquals(third.id, app.echoling.ui.shore.nextPlan(c, p1)?.chapter)
    }

    @Test fun startFromClosesWhatTheTestOpened() {
        val c = load("es")
        var w = placedAtC1(c)
        val p0 = w.courses.getValue("es")
        assertEquals(c.chapters.size, p0.tested.size)
        // the first A2 chapter was done lesson by lesson before: it stays done
        val a2 = c.chapters.first { it.level == "A2" }
        val p1 = p0.copy(tested = p0.tested - a2.id)
        val closes = c.chapters.count { Tips.LEVELS.indexOf(it.level) >= 1 } - 1
        assertEquals(closes, Engine.openedByTest(c, p1, "A2"))
        val p2 = Engine.startFrom(c, p1, "A2")
        for (ch in c.chapters) when {
            ch.level == "A1" -> assertTrue(ch.id, ch.id in p2.tested)
            ch.id == a2.id -> assertEquals(c.lessons(ch).size, p2.lessonsDone(ch.id))
            else -> { assertFalse(ch.id, ch.id in p2.tested); assertEquals(0, p2.lessonsDone(ch.id)) }
        }
        assertEquals(0, Engine.openedByTest(c, p2, "A2"))
        // the next lesson is the first of A2's second chapter
        w = w.copy(courses = w.courses + ("es" to p2))
        val next = app.echoling.ui.shore.nextPlan(c, w.courses.getValue("es"))
        assertEquals(c.chapters.filter { it.level == "A2" }[1].id, next?.chapter)
    }

    @Test fun levelExamOpensItsLevel() {
        for (lang in File(root, "course").listFiles()!!.filter { File(it, "course.json").exists() }.map { it.name }) {
            val c = load(lang)
            for (lv in Tips.LEVELS) {
                val l = Maker(c, World(), Random(7), now).levelTest(lv)
                assertEquals("$lang $lv", 16, l.tasks.size)
                assertEquals(lv, l.level)
            }
        }
        val c = load("es")
        val b1 = c.chapters.filter { it.level == "B1" }
        fun exam(wrong: Int) = LessonResult(LessonKind.TEST, "es", null, -1, emptyMap(), right = 16 - wrong, wrong = wrong, seconds = 300, level = "B1")
        val (w, o) = Engine.finish(World(), exam(3), c, now, today, null)
        assertEquals(true, o.testPassed)
        assertEquals("B1", o.levelExam)
        assertEquals(b1.size, o.placedOpened)
        assertEquals(b1.map { it.id }.toSet(), w.courses.getValue("es").tested)
        val (w2, o2) = Engine.finish(World(), exam(4), c, now, today, null)
        assertEquals(false, o2.testPassed)
        assertTrue(w2.courses["es"]?.tested.orEmpty().isEmpty())
    }
}
