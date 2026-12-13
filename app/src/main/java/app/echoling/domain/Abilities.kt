package app.echoling.domain

import java.time.Instant
import java.time.ZoneId

/** What the team's pets do in study. Every pet in the team (leader and both companions) lends its ability. */
class Abilities(private val set: Set<Ability>) {
    fun has(a: Ability) = a in set

    /** Food multiplier for a finished lesson at [hour], with what it held. */
    fun food(hour: Int, r: LessonResult, w: Weather?): Float {
        var k = 1f
        if (has(Ability.MORNING) && hour in 5..10) k += 0.5f
        if (has(Ability.DAWN) && hour in 4..6) k += 1f
        if (has(Ability.MIDDAY) && hour in 12..14) k += 0.5f
        if (has(Ability.CALM) && (hour >= 20 || hour < 2)) k += 0.3f
        if (has(Ability.NIGHT) && (hour >= 21 || hour < 4) && r.kind == LessonKind.REVIEW) k += 1f
        if (has(Ability.REVIEW) && r.kind == LessonKind.REVIEW) k += 0.5f
        if (has(Ability.MISTAKES) && r.mistakesPractice) k += 1f
        if (has(Ability.LISTEN) && r.heard > 0) k += 0.2f
        if (has(Ability.SPEAK) && r.spoke > 0) k += 0.2f
        if (has(Ability.PAIRS) && r.pairs > 0) k += 0.2f
        if (has(Ability.TYPE) && r.typed > 0) k += 0.2f
        if (has(Ability.NEW_WORDS) && r.newWords > 0) k += 0.2f
        if (has(Ability.BOND)) k += 0.2f
        if (has(Ability.COLD_DAY) && (w?.let { it.temp < 5 } ?: (java.time.LocalDate.now().monthValue in listOf(12, 1, 2)))) k += 0.5f
        if (has(Ability.HARD) && r.wrong >= 3) k += 0.5f
        if (has(Ability.OLD_WORDS) && r.oldWords > 0) k += 0.3f
        return k
    }

    /** Wrong answers allowed in a chapter test. */
    val testSlack get() = if (has(Ability.PLACEMENT)) 3 else 2
    /** A level exam is longer: one mistake more. */
    val levelSlack get() = testSlack + 1

    /** Days of seven with study that light the week's flame. */
    val flameTarget get() = if (has(Ability.FLAME)) 4 else 5

    /** Slips forgiven in typed answers. */
    val typos get() = if (has(Ability.TYPE)) 2 else 1

    companion object {
        fun of(w: World) = Abilities(w.team.mapNotNull { Catalog.of(it.species)?.ability }.toSet())
        fun hour(ms: Long) = Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault()).hour
    }
}

/** What a finished lesson held, counted by the lesson screen. */
data class LessonResult(
    val kind: LessonKind,
    val lang: String,
    val chapter: String?,
    val lessonN: Int,
    /** Card key → the worst grade it got in this lesson. */
    val grades: Map<String, Grade>,
    val right: Int,
    val wrong: Int,
    val seconds: Int,
    val newWords: Int = 0,
    val spoke: Int = 0,
    val heard: Int = 0,
    val typed: Int = 0,
    val pairs: Int = 0,
    /** Times a wrong answer was put right at the second try. */
    val secondTries: Int = 0,
    /** Times the learner opened «why». */
    val asked: Int = 0,
    val mistakesPractice: Boolean = false,
    val oldWords: Int = 0,
    val deck: Long = 0,
    val blitz: Boolean = false,
    val fest: String = "",
    /** A placement test: mistakes and questions asked per level. */
    val placeWrong: Map<String, Int> = emptyMap(),
    val placeAsked: Map<String, Int> = emptyMap(),
    /** A level exam: its level. */
    val level: String = "",
    /** A section's test: the section's key. */
    val section: String = "",
    /** Practice of the rules, a grammar lesson for the pets. */
    val grammar: Boolean = false,
) {
    val perfect get() = wrong == 0 && right > 0
}

/** The weather at the learner's town, when one is set (data/WeatherFetch). */
data class Weather(val temp: Double, val code: Int, val rainedToday: Boolean, val isDay: Boolean) {
    val sunny get() = code <= 1
    val raining get() = code in 51..67 || code in 80..82 || code in 95..99
}
