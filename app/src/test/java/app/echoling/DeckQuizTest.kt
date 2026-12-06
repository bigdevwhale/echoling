package app.echoling

import app.echoling.domain.DeckQuiz
import app.echoling.domain.Pairs
import app.echoling.domain.Pick
import app.echoling.domain.Type
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class DeckQuizTest {
    private fun items(vararg p: Pair<String, String>) = p.mapIndexed { i, (f, b) -> DeckQuiz.Item(i, f, b) }

    @Test fun needsFourCardsWithMeaning() {
        assertNull(DeckQuiz.make(7, items("a" to "1", "b" to "2", "c" to "3", "d" to ""), emptySet(), emptySet(), true, Random(1)))
        // the same word twice is one card
        assertNull(DeckQuiz.make(7, items("a" to "1", "b" to "2", "c" to "3", "A" to "4"), emptySet(), emptySet(), true, Random(1)))
    }

    @Test fun everyKindAndOnlyOneRightChoice() {
        val deck = items("Hund" to "собака", "Katze" to "кошка", "Haus" to "дом", "Baum" to "дерево", "Buch" to "книга", "Wasser" to "вода")
        repeat(30) { seed ->
            val tasks = DeckQuiz.make(7, deck, emptySet(), emptySet(), true, Random(seed))!!
            assertTrue(tasks.any { it is Pick } && tasks.any { it is Type } && tasks.any { it is Pairs })
            for (t in tasks.filterIsInstance<Pick>()) {
                assertEquals(4, t.options.size)
                assertEquals(4, t.options.map { it.lowercase() }.toSet().size)
                val card = deck[t.card!!.substringAfter('|').toInt()]
                assertEquals(if (t.optionsTarget) card.front else card.back, t.options[t.answer])
            }
            assertTrue(tasks.all { it.card == null || it.card!!.startsWith("d7|") })
        }
    }

    @Test fun dueCardsComeFirst() {
        val deck = (0 until 30).map { DeckQuiz.Item(it, "w$it", "m$it") }
        val tasks = DeckQuiz.make(7, deck, setOf(25, 26), (0 until 30).toSet(), true, Random(3))!!
        val asked = tasks.mapNotNull { it.card }.toSet()
        assertTrue("d7|25" in asked && "d7|26" in asked)
    }
}
