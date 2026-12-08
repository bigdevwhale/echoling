package app.echoling

import app.echoling.domain.Check
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SameWordsTest {
    @Test fun anyOrderOfTheSameWords() {
        val right = "Как я ни стараюсь, не могу убедить её, что она ошибается."
        assertTrue(Check.sameWords("не могу убедить её что она ошибается как я ни стараюсь", right))
        assertFalse(Check.sameWords("не могу убедить её что она ошибается как я стараюсь", right))
        assertFalse(Check.sameWords("не могу убедить её что она ошибается как я ни ни стараюсь", right))
        assertFalse(Check.sameWords("", right))
    }
}
