package app.echoling.data

import android.content.Context
import app.echoling.domain.Card
import app.echoling.domain.Day
import app.echoling.domain.Egg
import app.echoling.domain.Keys
import app.echoling.domain.Pet
import app.echoling.domain.Progress
import app.echoling.domain.Quests
import app.echoling.domain.Settings
import app.echoling.domain.Stamp
import app.echoling.domain.World
import app.echoling.domain.base
import app.echoling.domain.Engine
import kotlin.random.Random

/** Demo builds only: five weeks of study in one language, a grown team, eggs on the way, a bought autumn view. */
object Demo {
    fun world(ctx: Context, today: Long): World {
        val lang = if (base() == "ru") "es" else "ja"
        val course = Courses.get(ctx, lang)
        val rnd = Random(7)
        val now = System.currentTimeMillis()
        val chapters = course?.chapters.orEmpty()
        val done = chapters.take(4).associate { c -> c.id to course!!.lessons(c).size } +
            (chapters.getOrNull(4)?.let { mapOf(it.id to 2) } ?: emptyMap())
        val p = Progress(lang, done = done, gold = chapters.take(2).map { it.id }.toSet(), started = today - 36)
        val cards = HashMap<String, Card>()
        for (c in chapters.take(5)) for (w in c.words) {
            cards[Keys.word(lang, w.id)] = Card(s = 2.0 + rnd.nextDouble() * 30, d = 4.0 + rnd.nextDouble() * 3, at = now - rnd.nextLong(1, 20) * 86_400_000L, n = rnd.nextInt(2, 9), lapses = rnd.nextInt(0, 3))
        }
        val sp = app.echoling.domain.Catalog.ofLang(lang).map { it.key }
        val pets = listOf(
            Pet(1, sp[0], born = today - 36, food = 1500, team = 1, words = 120),
            Pet(2, sp[1], born = today - 20, food = 640, team = 2, words = 60),
            Pet(3, "hygge", born = today - 12, food = 180, team = 3, words = 20),
            Pet(4, "petrichor", born = today - 8, food = 90, team = 0),
        )
        val eggs = listOf(Egg(5, sp[2], today - 1, warmth = 2, why = "CHAPTER"), Egg(6, "mangata", today, warmth = 0, why = "FULL_MOON"))
        val days = (1..35).filter { it % 6 != 0 }.associate { d ->
            (today - d) to Day(seconds = 60 * rnd.nextInt(6, 22), lessons = rnd.nextInt(1, 4), food = rnd.nextInt(40, 120), newWords = rnd.nextInt(0, 8), reviews = rnd.nextInt(5, 25), right = 30, wrong = 4)
        } + (today to Day(seconds = 7 * 60, lessons = 1, food = 60, newWords = 5, reviews = 10, right = 18, wrong = 2))
        val mon = Engine.monday(today)
        val w = World(
            settings = Settings(onboarded = true, course = lang, goal = 10, town = ""),
            courses = mapOf(lang to p), cards = cards, pets = pets, eggs = eggs, shells = 340, days = days,
            mistakes = cards.keys.shuffled(rnd).take(6).associateWith { rnd.nextInt(1, 4) },
            scenes = setOf("ja/autumn"),
            postcards = setOf("es/alhambra", "es/paella", "es/churros", "es/guitar", "ja/mount_fuji", "ja/maneki_neko"),
            rests = 1,
            stamps = listOf(Stamp("menu", today - 9, lang), Stamp("song", today - 4, lang), Stamp("film", today - 2, lang)),
            counts = mapOf("lessons" to 64, "words" to 120),
            flames = (1..4).map { mon - it * 7L },
            nextId = 10,
        )
        return Engine.quests(w.copy(quests = Quests()), today)
    }
}
