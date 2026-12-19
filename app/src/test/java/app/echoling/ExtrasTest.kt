package app.echoling

import app.echoling.domain.Course
import app.echoling.domain.Festival
import app.echoling.domain.Festivals
import app.echoling.domain.Postcard
import java.io.File
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The festival and postcard files parse, and every course has a festival somewhere in the year. */
class ExtrasTest {
    private val assets = File("src/main/assets")
    private val langs = File(assets, "course").list()!!.filter { File(assets, "course/$it").isDirectory }.sorted()

    @Test fun festivalsParse() {
        for (l in langs) {
            val fs = Course.JSON.decodeFromString<List<Festival>>(File(assets, "events/$l.json").readText())
            assertEquals(l, 4, fs.size)
            fs.forEach { assertTrue("$l ${it.id}", it.words.size >= 4 && it.from <= it.to && it.title.isNotBlank()) }
        }
        val de = Course.JSON.decodeFromString<List<Festival>>(File(assets, "events/de.json").readText())
        assertNotNull(Festivals.on(de, LocalDate.of(2026, 12, 5).toEpochDay()))
    }

    @Test fun postcardsParse() {
        for (l in langs) {
            val cs = Course.JSON.decodeFromString<List<Postcard>>(File(assets, "postcards/$l.json").readText())
            assertEquals(l, 12, cs.size)
        }
    }
}
