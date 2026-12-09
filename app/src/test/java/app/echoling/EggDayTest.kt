package app.echoling

import app.echoling.domain.Egg
import app.echoling.domain.Engine
import app.echoling.domain.LessonKind
import app.echoling.domain.LessonResult
import app.echoling.domain.Pet
import app.echoling.domain.World
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId

/** One egg a day: hatching an older egg today does not use up the day's egg (the noon one did not come). */
class EggDayTest {
    private val day = LocalDate.of(2026, 12, 9)
    private val today = day.toEpochDay()
    private val noon = day.atTime(12, 30).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
    private fun lesson() = LessonResult(LessonKind.REVIEW, "it", null, -1, emptyMap(), right = 10, wrong = 0, seconds = 120)

    @Test fun hatchingTodayLeavesTheDaysEgg() {
        // the first pet, and one hatched this morning from an egg that came two days ago
        val w0 = World(pets = listOf(Pet(1, "kolaygelsin", born = today - 30, team = 1), Pet(2, "flaneur", born = today, team = 2)), nextId = 3)
        val (w1, o1) = Engine.finish(w0, lesson(), null, noon, today, null)
        assertNotNull(o1.egg)
        assertEquals(today, w1.eggDay)
        // and still one a day: the egg is there even once it hatches
        val w2 = w1.copy(eggs = emptyList(), pets = w1.pets + Pet(w1.nextId, o1.egg!!, born = today))
        assertNull(Engine.finish(w2, lesson(), null, noon + 60_000, today, null).second.egg)
    }

    @Test fun anEggFromEarlierTodayStillCounts() {
        // a save from before eggDay: the egg that came today is in the basket
        val w0 = World(pets = listOf(Pet(1, "kolaygelsin", born = today - 30, team = 1)), eggs = listOf(Egg(2, "flaneur", today)), nextId = 3)
        assertNull(Engine.finish(w0, lesson(), null, noon, today, null).second.egg)
    }
}
