package app.echoling

import app.echoling.domain.Catalog
import app.echoling.domain.Chapter
import app.echoling.domain.Course
import app.echoling.domain.CourseHead
import app.echoling.domain.EggWhen
import app.echoling.domain.Eggs
import app.echoling.domain.Engine
import app.echoling.domain.Grade
import app.echoling.domain.Lang
import app.echoling.domain.LessonKind
import app.echoling.domain.LessonResult
import app.echoling.domain.Maker
import app.echoling.domain.Pet
import app.echoling.domain.World
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.time.LocalDate
import java.time.ZoneId
import kotlin.random.Random

/** #47: grammar practice counts for the grammar pet; #49: a counted pet goes before the day's other eggs; #50: section tests. */
class PetsAndSectionsTest {
    private val root = File("src/main/assets/course")
    private val day = LocalDate.of(2026, 12, 13)
    private val today = day.toEpochDay()
    private val noon = day.atTime(12, 30).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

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

    @Test fun grammarPracticeCountsAsAGrammarLesson() {
        val w0 = World(pets = listOf(Pet(1, "kolaygelsin", born = today - 30, team = 1)), nextId = 2)
        val drill = LessonResult(LessonKind.REVIEW, "fr", null, -1, emptyMap(), right = 10, wrong = 0, seconds = 120, grammar = true)
        assertEquals(1, Engine.finish(w0, drill, null, noon, today, null).first.count("grammar"))
        val review = drill.copy(grammar = false)
        assertEquals(0, Engine.finish(w0, review, null, noon, today, null).first.count("grammar"))
    }

    @Test fun aCountedPetComesBeforeTheDaysOtherEggs() {
        // ten grammar lessons done, at noon (the noon pet would match too): the grammar pet comes
        val w0 = World(pets = listOf(Pet(1, "kolaygelsin", born = today - 30, team = 1)), nextId = 2, counts = mapOf("grammar" to 10))
        val o = Engine.finish(w0, LessonResult(LessonKind.REVIEW, "fr", null, -1, emptyMap(), right = 10, wrong = 1, seconds = 120), null, noon, today, null).second
        val s = Catalog.of(o.egg!!)!!
        assertTrue("came: ${s.key} for ${s.egg}", Eggs.progress(s.egg, w0, today) != null)
    }

    @Test fun progressCountsWhatTheBookShows() {
        val w = World(counts = mapOf("studyDays" to 5, "grammar" to 4))
        assertEquals(5 to 7, Eggs.progress(EggWhen.DAYS_7, w, today))
        assertEquals(4 to 10, Eggs.progress(EggWhen.GRAMMAR_10, w, today))
        assertEquals(null, Eggs.progress(EggWhen.NOON, w, today))
    }

    @Test fun aPassedSectionTestCountsItsLessons() {
        Lang.ru = true
        val course = load("fr")
        val c = course.chapters.first()
        val secs = course.sections(c)
        val sec = secs.first()
        var w = Engine.start(World(), "fr", Catalog.ofLang("fr").first().key, today)
        val l = Maker(course, w, Random(1), noon).sectionTest(c, sec)
        assertEquals(LessonKind.TEST, l.kind)
        assertEquals(sec.key, l.plan?.section)
        assertTrue("tasks: ${l.tasks.size}", l.tasks.size >= 6)
        val grades = l.tasks.mapNotNull { it.card }.associateWith { Grade.GOOD }
        val r = LessonResult(LessonKind.TEST, "fr", c.id, -1, grades, right = l.tasks.size, wrong = 0, seconds = 200, section = sec.key)
        val (w1, o) = Engine.finish(w, r, course, noon, today, null)
        assertEquals(true, o.testPassed)
        assertTrue(o.sectionOpened)
        assertEquals(sec.plans.last().n + 1, w1.progress.lessonsDone(c.id))
        assertTrue("${c.id}|${sec.key}" in w1.progress.passed)
        // the same test again, the section done: a check only, the progress stays
        val (w2, o2) = Engine.finish(w1, r, course, noon + 60_000, today, null)
        assertFalse(o2.sectionOpened)
        assertEquals(w1.progress.lessonsDone(c.id), w2.progress.lessonsDone(c.id))
        // failed: nothing moves
        w = Engine.start(World(), "fr", Catalog.ofLang("fr").first().key, today)
        val (w3, o3) = Engine.finish(w, r.copy(wrong = 5), course, noon, today, null)
        assertEquals(false, o3.testPassed)
        assertEquals(0, w3.progress.lessonsDone(c.id))
    }

    @Test fun aLaterSectionsTestDoesNotSkipAhead() {
        Lang.ru = true
        val course = load("fr")
        val c = course.chapters.first()
        val sec = course.sections(c)[1]
        val w = Engine.start(World(), "fr", Catalog.ofLang("fr").first().key, today)
        val r = LessonResult(LessonKind.TEST, "fr", c.id, -1, emptyMap(), right = 10, wrong = 0, seconds = 200, section = sec.key)
        val (w1, o) = Engine.finish(w, r, course, noon, today, null)
        assertFalse(o.sectionOpened)
        assertEquals(0, w1.progress.lessonsDone(c.id))
    }
}
