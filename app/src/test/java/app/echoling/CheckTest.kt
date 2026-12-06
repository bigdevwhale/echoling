package app.echoling

import app.echoling.domain.Check
import app.echoling.domain.Verdict
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CheckTest {
    private fun v(a: String, vararg r: String, spaces: Boolean = true, typos: Int = 1) = Check.verdict(a, r.toList(), spaces, typos).first

    @Test fun caseAndPunctuationNeverCount() {
        assertEquals(Verdict.RIGHT, v("hola, ¿qué tal", "¡Hola! ¿Qué tal?"))
        assertEquals(Verdict.RIGHT, v("  Ich bin   müde. ", "Ich bin müde"))
    }

    @Test fun latinAccentsAreForgivenWithANote() {
        assertEquals(Verdict.ACCENTS, v("que tal", "qué tal"))
        assertEquals(Verdict.ACCENTS, v("strasse", "Straße"))
    }

    @Test fun kanaVoicingAndCyrillicShortIAreDifferentWords() {
        assertEquals(Verdict.WRONG, v("かき", "かぎ", spaces = false))
        assertEquals(Verdict.WRONG, v("мои", "мой"))
    }

    @Test fun yoCountsAsYe() = assertEquals(Verdict.RIGHT, v("еще", "ещё"))

    @Test fun oneSlipInALongerWord() {
        assertEquals(Verdict.TYPO, v("bonjuor", "bonjour"))
        assertEquals(Verdict.WRONG, v("bonjuor", "bonjour", typos = 0))
        assertEquals(Verdict.WRONG, v("gato", "pato x"))
    }

    @Test fun shortWordsMustBeExact() = assertEquals(Verdict.WRONG, v("sí", "no"))

    @Test fun anyOfTheAnswersCounts() = assertEquals(Verdict.RIGHT, v("I am a student", "I'm a student", "I am a student"))

    @Test fun languagesWithoutSpaces() = assertEquals(Verdict.RIGHT, v("私は 学生です", "私は学生です。", spaces = false))

    @Test fun speechPassesAtThreeQuarters() {
        assertTrue(Check.spoken(listOf("quiero un café por favor"), "Quiero un café, por favor.", true).second)
        assertTrue(Check.spoken(listOf("quiero café por favor"), "Quiero un café, por favor.", true).second)
        assertFalse(Check.spoken(listOf("quiero"), "Quiero un café, por favor.", true).second)
        assertTrue(Check.spoken(listOf("我要一杯茶"), "我要一杯茶。", false).second)
    }

    // #8: the dash between two lines of a dialogue is not a word to say
    @Test fun speechSkipsDashes() {
        assertTrue(Check.spoken(listOf("danke bitte"), "Danke! – Bitte!", true).second)
        assertTrue(Check.spoken(listOf("danke bitte"), "Danke! - Bitte!", true).second)
        assertFalse(Check.spoken(listOf("danke"), "Danke! – Bitte! – Gern geschehen!", true).second)
    }

    @Test fun tilesDropOuterPunctuation() = assertEquals(listOf("Hola", "qué", "tal"), Check.words("¡Hola, ¿qué tal?"))
}
