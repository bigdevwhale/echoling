package app.echoling.domain

import kotlinx.serialization.Serializable

/** Everything the learner has: one small JSON document (see data/Store). */
@Serializable
data class World(
    val settings: Settings = Settings(),
    /** Progress per target language. */
    val courses: Map<String, Progress> = emptyMap(),
    /** Memory of every studied thing, by key: "<lang>|w|<word>", "<lang>|s|<chapter>|<n>", "<lang>|g|<grammar>", "d<deck>|<note>". */
    val cards: Map<String, Card> = emptyMap(),
    val pets: List<Pet> = emptyList(),
    val eggs: List<Egg> = emptyList(),
    /** The day the last egg came: one a day at most, even when it hatches the same day. */
    val eggDay: Long = 0,
    val shells: Int = 0,
    /** Per day (epoch day). */
    val days: Map<Long, Day> = emptyMap(),
    /** How often each grammar topic or word went wrong, by card key. */
    val mistakes: Map<String, Int> = emptyMap(),
    val decks: List<DeckMeta> = emptyList(),
    /** Bought backgrounds, as "<lang>/<variant>". */
    val scenes: Set<String> = emptySet(),
    /** The chosen background per language: a variant key, «» = the town's own. */
    val scene: Map<String, String> = emptyMap(),
    /** Flame rests in store: each lights a week that fell short. */
    val rests: Int = 0,
    /** The week (its Monday) bet on lighting the flame; 0 = no bet. */
    val wager: Long = 0,
    /** Percent off the next background, found by a pet. */
    val coupon: Int = 0,
    /** Postcards collected, as "<lang>/<id>". */
    val postcards: Set<String> = emptySet(),
    /** Badge tiers already claimed, by badge key. */
    val badges: Map<String, Int> = emptyMap(),
    /** Best blitz score per language. */
    val records: Map<String, Int> = emptyMap(),
    /** Festive lessons done: "lang/id/year". */
    val fests: Set<String> = emptySet(),
    val stamps: List<Stamp> = emptyList(),
    /** Pets out for a walk now, and what walks brought home. */
    val walks: List<Walk> = emptyList(),
    val finds: List<Found> = emptyList(),
    /** Tips from outside the app that were done: "<lang>|<tip key>" → the day. */
    val tips: Map<String, Long> = emptyMap(),
    /** The learner's own memory hooks for hard things, by card key. */
    val hooks: Map<String, String> = emptyMap(),
    /** Articles read, by id. */
    val read: Set<String> = emptySet(),
    val quests: Quests = Quests(),
    /** Counters that grow for good (eggs and badges look at them). */
    val counts: Map<String, Int> = emptyMap(),
    /** Weeks (their Monday) when the weekly flame was lit. */
    val flames: List<Long> = emptyList(),
    /** The month (yyyymm) when Hygge last kept a flame. */
    val shieldMonth: Int = 0,
    val nextId: Long = 1,
) {
    val progress get() = courses[settings.course] ?: Progress(settings.course)
    val team get() = pets.filter { it.team > 0 }.sortedBy { it.team }
    val leader get() = pets.firstOrNull { it.team == 1 } ?: pets.firstOrNull()
    fun day(d: Long) = days[d] ?: Day()
    fun count(k: String) = counts[k] ?: 0
    /** The picture of a language's town as the learner chose it. */
    fun sceneArt(lang: String) = Scenes.art(lang, scene[lang].orEmpty())
}

@Serializable
data class Settings(
    val onboarded: Boolean = false,
    /** The target language being studied now. */
    val course: String = "es",
    /** Minutes a day. */
    val goal: Int = 10,
    /** Reminder minute of the day; -1 = off. */
    val remind: Int = 19 * 60,
    /** Until when speaking tasks are off (epoch ms). */
    val noMicUntil: Long = 0,
    val noAudio: Boolean = false,
    /** Little sound effects: right and wrong, taps, rewards, pets. */
    val sounds: Boolean = true,
    val showRoman: Boolean = true,
    /** Japanese, Chinese, Korean: the characters of a lesson's new words taught in that lesson. */
    val glyphs: Boolean = true,
    /** The town for real weather («» = none): name, latitude, longitude. */
    val town: String = "",
    val lat: Double = 0.0,
    val lon: Double = 0.0,
    val sound: Boolean = true,
    /** 0 = as the phone, 1 = light, 2 = dark. */
    val theme: Int = 0,
)

/** One language's course: lessons done per chapter, chapters passed without a mistake. */
@Serializable
data class Progress(
    val lang: String,
    val done: Map<String, Int> = emptyMap(),
    val gold: Set<String> = emptySet(),
    /** Chapters passed by a test. */
    val tested: Set<String> = emptySet(),
    /** Sections whose test was passed: "chapter|section". */
    val passed: Set<String> = emptySet(),
    val started: Long = 0,
) {
    fun lessonsDone(chapter: String) = done[chapter] ?: 0
}

/** A remembered thing: FSRS stability/difficulty, last review (ms), number of reviews and lapses. */
@Serializable
data class Card(val s: Double, val d: Double, val at: Long, val n: Int = 1, val lapses: Int = 0) {
    fun trace() = Trace(s, d, at)
    fun due(retention: Double = 0.9) = Memory.due(trace(), retention)
    fun recall(now: Long) = Memory.recall(trace(), now)
}

@Serializable
data class Pet(
    val id: Long,
    val species: String,
    val name: String = "",
    val born: Long,
    /** Food eaten (grows it). */
    val food: Int = 0,
    /** 1 = leader, 2–3 = companions, 0 = resting at home. */
    val team: Int = 0,
    val shiny: Boolean = false,
    /** Words learned while it was in the team. */
    val words: Int = 0,
) {
    val stage get() = when { food >= GROWN -> 2; food >= YOUNG -> 1; else -> 0 }
    /** Levels never end: see [Levels]. */
    val level get() = Levels.of(food)

    companion object {
        const val YOUNG = 300
        const val GROWN = 1200
    }
}

@Serializable
data class Egg(val id: Long, val species: String, val got: Long, val warmth: Int = 0, val why: String = "") {
    val ready get() = warmth >= HATCH

    companion object { const val HATCH = 3 }
}

@Serializable
data class Day(
    val seconds: Int = 0,
    val lessons: Int = 0,
    val food: Int = 0,
    val newWords: Int = 0,
    val reviews: Int = 0,
    val spoke: Int = 0,
    val heard: Int = 0,
    val typed: Int = 0,
    val right: Int = 0,
    val wrong: Int = 0,
    val perfect: Int = 0,
) {
    val minutes get() = seconds / 60
}

@Serializable
data class DeckMeta(val id: Long, val name: String, val lang: String, val size: Int, val added: Long, val origin: String = "Anki")

@Serializable
data class Stamp(val outing: String, val day: Long, val lang: String)

/** This week's three errands and which were claimed. */
@Serializable
data class Quests(val week: Long = 0, val keys: List<String> = emptyList(), val claimed: Set<String> = emptySet())
