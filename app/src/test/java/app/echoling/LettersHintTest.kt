package app.echoling

import app.echoling.domain.lettersHint
import org.junit.Assert.assertEquals
import org.junit.Test

class LettersHintTest {
    @Test fun keepsFirstAndLastLetters() {
        assertEquals("t·e t···n", lettersHint("the train"))
        assertEquals("¿D···e e··á e· b··o?", lettersHint("¿Dónde está el baño?"))
        assertEquals("·, ·'·", lettersHint("a, I'm"))
    }
}
