package app.echoling.domain

import kotlinx.serialization.Serializable

/** A line the pet writes for the day: a wish or a word of cheer, in the language. [when] is "", "mon", "fri" or "wkd". */
@Serializable
data class Wish(val s: String, val r: String = "", val t: Map<String, String> = emptyMap(), val `when`: String = "") {
    fun mean(base: String) = t[base] ?: t.values.firstOrNull().orEmpty()
}

/** A page of history from the countries of the language (#23). */
@Serializable
data class HistoryFact(val id: String, val year: String = "", val title: Map<String, String> = emptyMap(), val text: Map<String, String> = emptyMap()) {
    fun head(base: String) = title[base] ?: title.values.firstOrNull().orEmpty()
    fun body(base: String) = text[base] ?: text.values.firstOrNull().orEmpty()
}

/** assets/notes/<lang>.json */
@Serializable
data class NoteBook(val wishes: List<Wish> = emptyList(), val history: List<HistoryFact> = emptyList())

/**
 * The note of the day with some sense in it (#22): a wish that fits the day of the week, and a fact of history (#23).
 * Both go round in order through the year, so a fact does not come back before the rest have been told.
 */
object Notes {
    private val cache = mutableMapOf<String, NoteBook>()
    fun of(ctx: android.content.Context, lang: String): NoteBook = cache.getOrPut(lang) {
        runCatching { Course.JSON.decodeFromString<NoteBook>(ctx.assets.open("notes/$lang.json").bufferedReader().readText()) }.getOrDefault(NoteBook())
    }

    /** The tag of the day [day] (epoch day): Monday, Friday, the weekend, or nothing special. */
    fun tag(day: Long): String = when (java.time.LocalDate.ofEpochDay(day).dayOfWeek.value) {
        1 -> "mon"; 5 -> "fri"; 6, 7 -> "wkd"; else -> ""
    }

    /** The wish of [day]: one meant for the day when there is one, otherwise one for any day; a different one each time round. */
    fun wish(book: NoteBook, day: Long, lang: String): Wish? {
        val t = tag(day)
        val pool = book.wishes.filter { it.`when` == t }.ifEmpty { book.wishes.filter { it.`when`.isEmpty() } }.ifEmpty { book.wishes }
        if (pool.isEmpty()) return null
        // the n-th Monday (Friday, weekend day, midweek day) takes the n-th wish of its kind; the language shifts the start
        val week = Math.floorDiv(day + 3, 7L)   // epoch day 0 was a Thursday: weeks counted from Monday
        val dow = Math.floorMod(day + 3, 7L)     // Monday 0 … Sunday 6
        val n = when (t) { "mon", "fri" -> week; "wkd" -> week * 2 + (dow - 5); else -> week * 3 + (dow - 1) }
        return pool[Math.floorMod(n + lang.hashCode(), pool.size.toLong()).toInt()]
    }

    /** The fact of [day]: the facts in turn, one a day. */
    fun fact(book: NoteBook, day: Long, lang: String): HistoryFact? =
        book.history.takeIf { it.isNotEmpty() }?.let { it[Math.floorMod(day + lang.hashCode(), it.size.toLong()).toInt()] }
}
