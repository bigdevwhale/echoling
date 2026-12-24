package app.echoling

import app.echoling.domain.Course
import app.echoling.domain.ScriptData
import app.echoling.domain.Scripts
import app.echoling.domain.Strokes
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScriptTest {
    private fun data(lang: String) = Course.JSON.decodeFromString<ScriptData>(File("src/main/assets/script/$lang.json").readText())

    @Test fun filesParseAndEveryLetterHasStrokes() {
        for (lang in Scripts.LANGS) {
            val d = data(lang)
            assertTrue(lang, d.groups.size >= 5)
            d.all.forEach { c -> val g = d.glyphs.getValue(c); assertTrue("$lang $c", g.s.isNotEmpty() && g.reading.isNotEmpty()) }
        }
        assertEquals("вода", data("ja").glyphs.getValue("水").m["ru"])
    }

    @Test fun aStrokeMatchesItselfRoughlyButNotBackwardsOrElsewhere() {
        val target = listOf(0.1f to 0.5f, 0.5f to 0.52f, 0.9f to 0.5f)
        val wobbly = listOf(0.12f to 0.47f, 0.3f to 0.53f, 0.6f to 0.5f, 0.88f to 0.54f)
        assertTrue(Strokes.matches(wobbly, target))
        assertFalse(Strokes.matches(wobbly.reversed(), target))
        assertFalse(Strokes.matches(listOf(0.1f to 0.1f, 0.9f to 0.1f), target))
    }

    @Test fun alphabetsAreReadByTheirLettersAndSoundsDiffer() {
        val ar = data("ar")
        // vowel marks and the shadda are not letters to learn
        assertEquals(listOf("س", "ل", "ا", "م"), Scripts.letters("ar", "سَلَّام", ar))
        val hi = data("hi")
        assertEquals(listOf("न", "म", "स", "्", "त", "े"), Scripts.letters("hi", "नमस्ते", hi))
        val el = data("el")
        // Greek: accents and capitals are the same letters
        assertEquals(listOf("κ", "α", "λ", "η", "μ", "ε", "ρ"), Scripts.letters("el", "Καλημέρα", el))
        assertEquals(listOf("π", "ω", "ς"), Scripts.letters("el", "Πώς", el))
        val he = data("he")
        assertEquals(listOf("ש", "ל", "ו", "ם"), Scripts.letters("he", "שלום", he))
        val th = data("th")
        assertEquals(listOf("ส", "ว", "ั", "ด", "ี"), Scripts.letters("th", "สวัสดี", th))
        // the quiz picks a letter by its sound, so no two sound the same
        val all = listOf(ar, hi, el, he, th)
        for (d in all) assertEquals(d.all.size, d.all.map { d.glyphs.getValue(it).r.getValue("ru") }.toSet().size)
        for (d in all) assertEquals(d.all.size, d.all.map { d.glyphs.getValue(it).r.getValue("en") }.toSet().size)
    }

    @Test fun hangulIsReadByItsLetters() {
        val d = data("ko")
        assertEquals(listOf("ㅎ", "ㅏ", "ㄴ"), Scripts.letters("ko", "한", d))
        assertEquals(listOf("ㅇ", "ㅓ", "ㅂ", "ㅅ"), Scripts.letters("ko", "없", d))
    }
}
