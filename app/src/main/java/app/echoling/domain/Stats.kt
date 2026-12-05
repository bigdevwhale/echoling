package app.echoling.domain

import java.time.LocalDate

/** Everything «Мой путь» shows, worked out once from the world: totals, the calendar, the curve of words, skills, memory. */
class Stats(val w: World, val lang: String, val today: Long, val now: Long) {
    private val studied = w.days.filter { it.value.seconds > 0 || it.value.lessons > 0 }
    val firstDay: Long = studied.keys.minOrNull() ?: today
    /** Days since the first lesson, the first one counted. */
    val daysWith get() = (today - firstDay + 1).toInt()
    val studyDays get() = studied.size
    val minutes get() = w.days.values.sumOf { it.seconds } / 60
    val lessons get() = w.days.values.sumOf { it.lessons }
    val streak get() = Engine.streak(w, today)
    val bestStreak: Int get() {
        var best = 0
        var run = 0
        var prev = Long.MIN_VALUE
        for (d in studied.keys.sorted()) {
            run = if (d == prev + 1) run + 1 else 1
            best = maxOf(best, run)
            prev = d
        }
        return best
    }
    val words get() = w.cards.keys.count { it.startsWith("$lang|w|") }
    val wordsAll get() = w.cards.keys.count { it.contains("|w|") }
    val flames get() = w.flames.size
    val glyphs get() = Scripts.count(w, lang)

    /** The calendar: [weeks] columns of seven days, Monday on top, the last column holding today. Minutes per day; null after today. */
    fun heat(weeks: Int): List<List<Int?>> {
        val mon = Engine.monday(today)
        return (weeks - 1 downTo 0).map { k ->
            val start = mon - 7L * k
            (0 until 7).map { i -> val d = start + i; if (d > today) null else w.day(d).minutes }
        }
    }
    /** Monday of the calendar's first column. */
    fun heatStart(weeks: Int) = Engine.monday(today) - 7L * (weeks - 1)

    /** Minutes for each of the last [n] weeks, oldest first, this week last. */
    fun weeks(n: Int): List<Int> {
        val mon = Engine.monday(today)
        return (n - 1 downTo 0).map { k -> (0 until 7).sumOf { w.day(mon - 7L * k + it).minutes } }
    }

    /** Words held at the end of each of the last [n] days (all languages): today's total, less what came after. */
    fun curve(n: Int): List<Int> {
        var total = wordsAll
        val out = IntArray(n)
        for (k in 0 until n) {
            out[n - 1 - k] = total.coerceAtLeast(0)
            total -= w.day(today - k).newWords
        }
        return out.toList()
    }

    /** Skill totals, all time. */
    val heard get() = w.days.values.sumOf { it.heard }
    val spoke get() = w.days.values.sumOf { it.spoke }
    val typed get() = w.days.values.sumOf { it.typed }
    val reviews get() = w.days.values.sumOf { it.reviews }
    val accuracy: Int get() {
        val r = w.days.values.sumOf { it.right }
        val x = w.days.values.sumOf { it.wrong }
        return if (r + x == 0) -1 else 100 * r / (r + x)
    }

    /** Words of the course by how well they are held: firm, settling, slipping. */
    val memory: Triple<Int, Int, Int> get() {
        val mine = w.cards.filter { it.key.startsWith("$lang|w|") }.values
        val firm = mine.count { it.recall(now) >= 0.9 && it.n >= 3 }
        val slip = mine.count { it.recall(now) < 0.7 || it.lapses >= 3 }
        return Triple(firm, mine.size - firm - slip, slip)
    }

    val badgesEarned get() = Badge.ALL.sumOf { it.tier(w) }
    val badgesMax get() = Badge.ALL.size * 3

    companion object {
        fun date(day: Long): LocalDate = LocalDate.ofEpochDay(day)
        private val RU_MONTHS = listOf("янв", "фев", "мар", "апр", "май", "июн", "июл", "авг", "сен", "окт", "ноя", "дек")
        private val EN_MONTHS = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
        fun month(day: Long) = date(day).monthValue.let { tr(RU_MONTHS[it - 1], EN_MONTHS[it - 1]) }
    }
}
