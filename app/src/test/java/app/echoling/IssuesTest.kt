package app.echoling

import app.echoling.domain.Chapter
import app.echoling.domain.Course
import app.echoling.domain.CourseHead
import app.echoling.domain.Cutter
import app.echoling.domain.Engine
import app.echoling.domain.Found
import app.echoling.domain.Grade
import app.echoling.domain.Keys
import app.echoling.domain.LessonKind
import app.echoling.domain.LessonResult
import app.echoling.domain.Maker
import app.echoling.domain.Outing
import app.echoling.domain.Pet
import app.echoling.domain.Studied
import app.echoling.domain.Tips
import app.echoling.domain.WalkFind
import app.echoling.domain.Walks
import app.echoling.domain.World
import kotlinx.serialization.builtins.ListSerializer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

/** The outings, the placement's words, the sentence glossary, the vocabulary quiz and the walks. */
class IssuesTest {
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

    /** #55: the words the dictionary doesn't know are offered to add with a meaning of one's own; known ones aren't. */
    @Test fun unknownWordsOfASentence() {
        val es = load("es")
        val u = app.echoling.domain.Cutter.unknownIn(es, "Busco un abrigo que abrigue bien y que no cueste un ojo de la cara.").map { it.lowercase() }
        assertTrue(u.toString(), "abrigue" in u && "cueste" in u)
        assertTrue(u.toString(), "abrigo" !in u && "un" !in u && "que" !in u)
        assertTrue(app.echoling.domain.Cutter.unknownIn(load("zh"), "这条裤子比那条贵。").isEmpty())
    }

    @Test fun outingsHaveLevelsAndOwnStamps() {
        assertEquals(64, Outing.ALL.size)
        assertEquals(Outing.ALL.size, Outing.ALL.map { it.key }.toSet().size)
        assertEquals((0 until 64).toList(), Outing.ALL.map { it.stamp }.sorted())
        for (lv in Tips.LEVELS) assertTrue(lv, Outing.ALL.count { it.level == lv } >= 12)
        for (o in Outing.ALL) assertTrue("stamp_${o.stamp}", File(root, "../res/drawable-nodpi/stamp_${o.stamp}.webp").exists())
        assertEquals(listOf("A1", "A2", "B1"), Outing.open("B1"))
    }

    // #11: chapters a placement test opens bring their words into the vocabulary count
    @Test fun placementCountsOpenedWords() {
        val c = load("es")
        val r = LessonResult(LessonKind.REVIEW, "es", null, -1, emptyMap(), right = 18, wrong = 0, seconds = 300,
            placeAsked = mapOf("A1" to 6, "A2" to 6, "B1" to 6), placeWrong = mapOf("B1" to 3))
        val (w, o) = Engine.finish(World(), r, c, now, today, null)
        assertEquals("B1", o.placed)
        val opened = c.chapters.filter { it.level in listOf("A1", "A2") }
        assertEquals(opened.size, o.placedOpened)
        assertEquals(opened.flatMap { ch -> ch.words.map { it.id } }.toSet().size, w.count("learned"))
        // practising those words later is not learning them a second time
        val st = Studied(c, w.progress)
        val quiz = Maker(c, w, Random(1), now).vocabQuiz(st, 15)
        assertEquals(15, quiz.tasks.size)
        val grades = quiz.tasks.mapNotNull { it.card }.associateWith { Grade.GOOD }
        val w2 = Engine.finish(w, LessonResult(quiz.kind, "es", null, -1, grades, right = 15, wrong = 0, seconds = 100), c, now, today, null).first
        assertEquals(w.count("learned"), w2.count("learned"))
    }

    // #13: the words of a sentence, in the order they come
    @Test fun glossaryFindsSentenceWords() {
        val c = load("es")
        val s = c.chapters.first().sentences.first().s
        val found = Cutter.wordsIn(c, s)
        assertTrue("no words in «$s»", found.isNotEmpty())
    }

    // #16: walks – only from home, once a day, back with a find not brought before
    @Test fun walksBringNewFinds() {
        val finds = Course.JSON.decodeFromString(ListSerializer(WalkFind.serializer()), """[
            {"id":"a","kind":"idiom","s":"x","t":{"ru":"x"},"note":{"ru":"x"}},
            {"id":"b","kind":"recipe","s":"y","t":{"ru":"y"},"note":{"ru":"y"}}]""")
        val w0 = World(pets = listOf(Pet(1, "duende", born = 0, team = 1), Pet(2, "toska", born = 0, team = 0)))
        assertEquals(w0, Walks.go(w0, 1, "es", now, today))
        val w1 = Walks.go(w0, 2, "es", now, today)
        assertEquals(1, w1.walks.size)
        assertEquals(w1, Engine.place(w1, 2, 2))
        assertNull(Walks.back(w1, 2, finds, now + 1000, today, Random(1)).second)
        val (w2, f) = Walks.back(w1, 2, finds, now + Walks.HOURS * 3600_000L, today, Random(1))
        assertNotNull(f)
        assertTrue(w2.walks.isEmpty())
        assertEquals(w1.shells + Walks.SHELLS, w2.shells)
        assertFalse(Walks.canGo(w2, w2.pets[1], today))
        val w3 = Walks.go(w2, 2, "es", now, today + 1)
        val f2 = Walks.back(w3, 2, finds, now + Walks.HOURS * 3600_000L, today + 1, Random(1)).second
        assertNotNull(f2)
        assertTrue(f!!.id != f2!!.id)
    }

    @Test fun walkFilesAreSane() {
        val dir = File(root, "walks")
        val langs = File(root, "course").listFiles { f -> f.isDirectory }!!.map { it.name }
        for (lang in langs) {
            val f = File(dir, "$lang.json")
            assertTrue("missing walks/$lang.json", f.exists())
            val list = Course.JSON.decodeFromString(ListSerializer(WalkFind.serializer()), f.readText())
            assertEquals(lang, list.size, list.map { it.id }.toSet().size)
            for (k in Walks.KINDS) assertTrue("$lang $k", list.count { it.kind == k } >= 6)
            for (x in list) assertTrue("$lang ${x.id}", x.s.isNotBlank() && x.t["ru"].orEmpty().isNotBlank() && x.note["ru"].orEmpty().isNotBlank() && x.note["en"].orEmpty().isNotBlank())
        }
    }

    @Test fun foundKeysStayUnique() {
        val w = World(finds = listOf(Found("es/a", 1, today)))
        assertTrue(Walks.walkedToday(w, 1, today))
        assertFalse(Walks.walkedToday(w, 1, today + 1))
        assertEquals(Keys.word("es", "x"), "es|w|x")
    }
}
