package app.echoling

import app.echoling.domain.Course
import app.echoling.domain.HistoryFact
import app.echoling.domain.NoteBook
import app.echoling.domain.Notes
import app.echoling.domain.Wish
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** The note of the day (#22): wishes by the day of the week; the facts of history (#23). */
class NotesTest {
    private val assets = File("src/main/assets")
    private val langs = File(assets, "course").list()!!.filter { File(assets, "course/$it").isDirectory }.sorted()

    @Test fun everyCourseHasItsNotes() {
        for (l in langs) {
            val b = Course.JSON.decodeFromString<NoteBook>(File(assets, "notes/$l.json").readText())
            assertTrue("$l: wishes", b.wishes.size >= 20)
            assertTrue("$l: history", b.history.size >= 20)
            for (t in listOf("mon", "fri", "wkd", "")) assertTrue("$l: no wish for «$t»", b.wishes.any { it.`when` == t })
            assertTrue("$l: unknown tag", b.wishes.all { it.`when` in setOf("", "mon", "fri", "wkd") })
            for (w in b.wishes) assertTrue("$l: ${w.s}", w.s.isNotBlank() && w.t["ru"].orEmpty().isNotBlank() && w.t["en"].orEmpty().isNotBlank())
            assertEquals("$l: ids", b.history.size, b.history.map { it.id }.toSet().size)
            for (f in b.history) for (base in listOf("ru", "en"))
                assertTrue("$l/${f.id}/$base", f.head(base).isNotBlank() && f.body(base).length >= 80)
        }
    }

    private val book = NoteBook(
        wishes = listOf(Wish("m1", `when` = "mon"), Wish("m2", `when` = "mon"), Wish("f", `when` = "fri"),
            Wish("w1", `when` = "wkd"), Wish("w2", `when` = "wkd"), Wish("a1"), Wish("a2"), Wish("a3")),
        history = List(5) { HistoryFact("h$it") },
    )
    // 2026-12-07 was a Monday
    private val monday = java.time.LocalDate.of(2026, 12, 7).toEpochDay()

    @Test fun theWishFitsTheDay() {
        assertEquals("mon", Notes.tag(monday))
        assertEquals("fri", Notes.tag(monday + 4))
        assertEquals("wkd", Notes.tag(monday + 5))
        assertEquals("wkd", Notes.tag(monday + 6))
        assertEquals("", Notes.tag(monday + 2))
        assertTrue(Notes.wish(book, monday, "fr")!!.s.startsWith("m"))
        assertEquals("f", Notes.wish(book, monday + 4, "fr")!!.s)
        assertTrue(Notes.wish(book, monday + 5, "fr")!!.s.startsWith("w"))
        assertTrue(Notes.wish(book, monday + 2, "fr")!!.s.startsWith("a"))
        // Saturday and Sunday of a weekend get different wishes; two Mondays in a row too
        assertTrue(Notes.wish(book, monday + 5, "fr") != Notes.wish(book, monday + 6, "fr"))
        assertTrue(Notes.wish(book, monday, "fr") != Notes.wish(book, monday + 7, "fr"))
        // Tuesday, Wednesday, Thursday: each midweek wish once before any comes back
        assertEquals(3, (1..3).map { Notes.wish(book, monday + it, "fr")!!.s }.toSet().size)
    }

    @Test fun factsGoRoundBeforeRepeating() {
        val seen = (0 until 5).map { Notes.fact(book, monday + it, "de")!!.id }
        assertEquals(5, seen.toSet().size)
        assertEquals(Notes.fact(book, monday, "de"), Notes.fact(book, monday + 5, "de"))
        assertEquals(null, Notes.fact(NoteBook(), monday, "de"))
    }
}
