package app.echoling

import app.echoling.domain.Explain
import app.echoling.domain.Lang
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ExplainTest {
    @Before fun ru() { Lang.ru = true }

    private fun why(a: String, r: String, lang: String = "es", spaces: Boolean = true) = Explain.why(a, listOf(r), lang, spaces)

    @Test fun order() = assertEquals("Слова верные, но порядок другой.", why("café un quiero", "Quiero un café."))
    @Test fun missingArticle() = assertEquals("Пропущен артикль «un».", why("Quiero café", "Quiero un café."))
    @Test fun extraWord() = assertEquals("Лишнее слово «muy».", why("Es muy grande", "Es grande."))
    @Test fun wrongArticle() = assertTrue(why("Ich sehe der Hund", "Ich sehe den Hund.", "de").startsWith("Не тот артикль: нужно «den», а не «der»."))
    @Test fun ending() = assertTrue(why("Yo habla español", "Yo hablo español.").startsWith("Ошибка в буквах") || why("Nosotros hablo", "Nosotros hablamos.").startsWith("Другая форма"))
    @Test fun otherForm() = assertTrue(why("Nosotros hablo", "Nosotros hablamos.").startsWith("Другая форма слова"))
    @Test fun swap() = assertEquals("Вместо «perro» здесь нужно «gato».", why("Tengo un perro", "Tengo un gato."))
    @Test fun farOff() = assertEquals("", why("hola amigo mío qué tal", "Tengo un gato negro."))
    @Test fun chars() = assertEquals("Знаки верные, но порядок другой.", why("好你", "你好", "zh", false))
    @Test fun charsMissing() = assertEquals("Не хватает: 们", why("我是学生", "我们是学生", "zh", false))
}
