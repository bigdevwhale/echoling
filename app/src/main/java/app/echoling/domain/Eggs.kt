package app.echoling.domain

import java.time.LocalDate
import kotlin.math.abs
import kotlin.random.Random

/** Everything an egg rule may look at, right after a lesson. */
class EggContext(
    val w: World, val r: LessonResult, val today: Long, val now: Long, val hour: Int, val weather: Weather?,
    val lastStudyDay: Long?, val wrongThenRight: Boolean, val testPassed: Boolean?, val chapterDone: Boolean, val lang: String,
)

/**
 * Eggs come when the moment matches the word: Komorebi on a sunny morning, Mångata under the full moon.
 * One egg a day at most; a pet already owned or waiting in an egg doesn't come again.
 */
object Eggs {
    fun find(c: EggContext, rnd: Random): Pair<String, String>? {
        val have = c.w.pets.map { it.species }.toSet() + c.w.eggs.map { it.species }
        val open = Catalog.ALL.filter { it.key !in have && it.egg != EggWhen.FIRST_OUTING && it.egg != EggWhen.FIRST_UNIT }
        // the pets of the language being studied are looked at first
        // a pet promised for a count (study days, grammar lessons…) goes first: the book shows the count, so a noon egg mustn't take that day
        val order = open.sortedWith(compareBy({ if (progress(it.egg, c.w, c.today) != null) 0 else 1 }, { if (it.lang == c.lang) 0 else if (it.lang.isEmpty()) 1 else 2 }))
        for (s in order) if (matches(s.egg, c, rnd)) return s.key to s.egg.name
        return null
    }

    /** For a pet that comes for a count: (so far, needed); null for a pet of a moment (the rain, noon…). */
    fun progress(e: EggWhen, w: World, today: Long): Pair<Int, Int>? = when (e) {
        EggWhen.DAYS_7 -> w.count("studyDays") to 7
        EggWhen.DAYS_14 -> w.count("studyDays") to 14
        EggWhen.DAYS_30 -> w.count("studyDays") to 30
        EggWhen.GRAMMAR_10 -> w.count("grammar") to 10
        EggWhen.LISTEN_30 -> w.count("heard") to 30
        EggWhen.PAIRS_20 -> w.count("pairs") to 20
        EggWhen.TYPED_50 -> w.count("typed") to 50
        EggWhen.ASK_10 -> w.count("asked") to 10
        EggWhen.MISTAKES_100 -> w.count("wrong") to 100
        EggWhen.PERFECT_3 -> w.day(today).perfect to 3
        else -> null
    }

    /** What [progress] counts, for the book: «Days studied: 5 of 7». */
    fun progressText(e: EggWhen, n: Int, of: Int): String = when (e) {
        EggWhen.DAYS_7, EggWhen.DAYS_14, EggWhen.DAYS_30 -> tr("Дней с занятиями: $n из $of. Считается день, когда пройден хотя бы один урок.", "Days studied: $n of $of. A day counts once at least one lesson is done.")
        EggWhen.GRAMMAR_10 -> tr("Уроков грамматики: $n из $of. Считаются «Правило» на карте курса и «Грамматика» в практике.", "Grammar lessons: $n of $of. «Rule» lessons on the course map and «Grammar» practice both count.")
        EggWhen.LISTEN_30 -> tr("Заданий на слух: $n из $of", "Listening tasks: $n of $of")
        EggWhen.PAIRS_20 -> tr("Заданий на пары: $n из $of", "Pair tasks: $n of $of")
        EggWhen.TYPED_50 -> tr("Ответов, напечатанных самому: $n из $of", "Answers typed: $n of $of")
        EggWhen.ASK_10 -> tr("Раз спросил «Почему?»: $n из $of", "Times «Why?» was asked: $n of $of")
        EggWhen.MISTAKES_100 -> tr("Ошибок за всё время: $n из $of", "Mistakes so far: $n of $of")
        EggWhen.PERFECT_3 -> tr("Уроков без ошибок сегодня: $n из $of", "Perfect lessons today: $n of $of")
        else -> ""
    }

    fun matches(e: EggWhen, c: EggContext, rnd: Random): Boolean {
        val w = c.weather
        val month = LocalDate.ofEpochDay(c.today).monthValue
        val day = c.w.day(c.today)
        val gap = c.lastStudyDay?.let { c.today - it } ?: 0
        return when (e) {
            EggWhen.SUNNY_MORNING -> c.hour in 6..10 && (w?.sunny ?: (month in 4..9))
            EggWhen.DEBT -> Engine.dueCount(c.w, c.lang, c.now) > 50
            EggWhen.STREAK_BROKEN -> c.w.flames.isNotEmpty() && Engine.monday(c.today) - 7 !in c.w.flames && Engine.monday(c.today) - 7 > c.w.flames.min()
            EggWhen.AFTER_DINNER -> c.hour in 19..21
            EggWhen.AFTER_LUNCH -> c.hour in 13..14
            EggWhen.NOON -> c.hour == 12
            EggWhen.EVENING -> c.hour in 20..23 && c.w.count("lessons") >= 10
            EggWhen.DAWN -> c.hour in 4..6
            EggWhen.COLD_DAY -> w?.let { it.temp <= 0 } ?: (month in listOf(12, 1, 2) && rnd.nextInt(5) == 0)
            EggWhen.HOT_DAY -> w?.let { it.temp >= 27 } ?: (month in 7..8 && c.hour in 12..17 && rnd.nextInt(4) == 0)
            EggWhen.WARM_DAY -> w?.let { it.temp >= 15 && month in 3..6 } ?: (month == 5 && rnd.nextInt(4) == 0)
            EggWhen.RAIN -> w?.raining ?: (rnd.nextInt(25) == 0)
            EggWhen.AFTER_RAIN -> w?.let { it.rainedToday && !it.raining } ?: false
            EggWhen.FULL_MOON -> Moon.full(c.now) && (c.hour >= 19 || c.hour < 5)
            EggWhen.WEEKEND -> LocalDate.ofEpochDay(c.today).dayOfWeek.value >= 6 && c.w.count("lessons") >= 5
            EggWhen.MISTAKES_100 -> c.w.count("wrong") >= 100
            EggWhen.GRAMMAR_10 -> c.w.count("grammar") >= 10
            EggWhen.LISTEN_30 -> c.w.count("heard") >= 30
            EggWhen.PAIRS_20 -> c.w.count("pairs") >= 20
            EggWhen.TYPED_50 -> c.w.count("typed") >= 50
            EggWhen.ASK_10 -> c.w.count("asked") >= 10
            EggWhen.COMEBACK -> gap >= 7
            EggWhen.NO_LESSON_3 -> gap in 3..6
            EggWhen.WRONG_THEN_RIGHT -> c.wrongThenRight
            EggWhen.PERFECT_3 -> day.perfect >= 3
            EggWhen.DAYS_7 -> c.w.count("studyDays") >= 7
            EggWhen.DAYS_14 -> c.w.count("studyDays") >= 14
            EggWhen.DAYS_30 -> c.w.count("studyDays") >= 30
            EggWhen.OLD_WORD -> c.r.oldWords > 0
            EggWhen.TEST_PASSED -> c.testPassed == true
            EggWhen.TEST_FAILED -> c.testPassed == false
            EggWhen.HARD_LESSON -> c.r.wrong >= 4
            EggWhen.GOAL_EXACT -> abs(day.minutes - c.w.settings.goal) <= 1 && day.minutes > 0
            EggWhen.RANDOM -> rnd.nextInt(30) == 0
            EggWhen.FIRST_UNIT -> c.chapterDone
            EggWhen.FIRST_OUTING -> false
        }
    }

    /** Why an egg came, from what it stores: an EggWhen name, «CHAPTER», or (older eggs) the text itself. */
    fun why(key: String): String = when (key) {
        "CHAPTER" -> tr("Глава пройдена", "A chapter finished")
        else -> EggWhen.entries.firstOrNull { it.name == key }?.let { riddle(it) } ?: key
    }

    /** The riddle the book shows for a pet not met yet – and, once it comes, why it came. */
    fun riddle(e: EggWhen): String = when (e) {
        EggWhen.SUNNY_MORNING -> tr("Приходит солнечным утром", "Comes on a sunny morning")
        EggWhen.DEBT -> tr("Приходит, когда непрочитанное копится стопками", "Comes when the unread piles up")
        EggWhen.STREAK_BROKEN -> tr("Приходит к тем, кто вернулся после пропущенной недели", "Comes to those back after a missed week")
        EggWhen.AFTER_DINNER -> tr("Приходит после ужина, когда не хочется вставать из-за стола", "Comes after dinner, when nobody leaves the table")
        EggWhen.AFTER_LUNCH -> tr("Приходит после обеда, когда клонит в сон", "Comes after lunch, when you get sleepy")
        EggWhen.NOON -> tr("Приходит ровно в полдень", "Comes at noon sharp")
        EggWhen.EVENING -> tr("Приходит тихим вечером", "Comes on a quiet evening")
        EggWhen.DAWN -> tr("Приходит на рассвете, с первыми птицами", "Comes at dawn, with the first birds")
        EggWhen.COLD_DAY -> tr("Приходит в мороз", "Comes on a frosty day")
        EggWhen.HOT_DAY -> tr("Приходит в жару", "Comes on a hot day")
        EggWhen.WARM_DAY -> tr("Приходит в первый тёплый день весны", "Comes on the first warm day of spring")
        EggWhen.RAIN -> tr("Приходит в дождь", "Comes in the rain")
        EggWhen.AFTER_RAIN -> tr("Приходит, когда дождь только что кончился", "Comes just after the rain")
        EggWhen.FULL_MOON -> tr("Приходит, когда луна кладёт дорожку на воду", "Comes when the moon lays a road on the water")
        EggWhen.WEEKEND -> tr("Приходит в выходные, когда спешить некуда", "Comes at the weekend, when nothing is urgent")
        EggWhen.MISTAKES_100 -> tr("Приходит к тем, кто ошибся сто раз и не бросил", "Comes to those who made a hundred mistakes and kept going")
        EggWhen.GRAMMAR_10 -> tr("Приходит после десяти уроков грамматики", "Comes after ten grammar lessons")
        EggWhen.LISTEN_30 -> tr("Приходит к тем, кто много слушает", "Comes to those who listen a lot")
        EggWhen.PAIRS_20 -> tr("Приходит к тем, кто нашёл много пар", "Comes to those who matched many pairs")
        EggWhen.TYPED_50 -> tr("Приходит к тем, кто много печатает сам", "Comes to those who type a lot")
        EggWhen.ASK_10 -> tr("Приходит к тем, кто часто спрашивает «почему?»", "Comes to those who often ask «why?»")
        EggWhen.COMEBACK -> tr("Приходит к тем, кто вернулся после долгой разлуки", "Comes to those back after a long time away")
        EggWhen.NO_LESSON_3 -> tr("Приходит, если пропустить пару дней", "Comes if you skip a couple of days")
        EggWhen.WRONG_THEN_RIGHT -> tr("Приходит, когда ответ, который не давался, наконец находится", "Comes when an answer that kept escaping is found at last")
        EggWhen.PERFECT_3 -> tr("Приходит после трёх уроков без ошибок за день", "Comes after three perfect lessons in a day")
        EggWhen.DAYS_7 -> tr("Приходит на седьмой день занятий", "Comes on the seventh day of study")
        EggWhen.DAYS_14 -> tr("Приходит на четырнадцатый день занятий", "Comes on the fourteenth day of study")
        EggWhen.DAYS_30 -> tr("Приходит на тридцатый день занятий", "Comes on the thirtieth day of study")
        EggWhen.OLD_WORD -> tr("Приходит, когда вспоминаешь давно забытое слово", "Comes when you recall a long-forgotten word")
        EggWhen.TEST_PASSED -> tr("Приходит, если сдать главу экзаменом", "Comes when you pass a chapter by a test")
        EggWhen.TEST_FAILED -> tr("Приходит к тем, кто свернул не туда на экзамене", "Comes to those who took a wrong turn in a test")
        EggWhen.HARD_LESSON -> tr("Приходит после урока, который дался тяжело", "Comes after a lesson that was hard going")
        EggWhen.GOAL_EXACT -> tr("Приходит, когда занимаешься ровно столько, сколько задумал", "Comes when you study just as long as you meant to")
        EggWhen.RANDOM -> tr("Приходит совершенно случайно", "Comes quite by chance")
        EggWhen.FIRST_UNIT -> tr("Приходит за первую пройденную главу", "Comes for the first chapter finished")
        EggWhen.FIRST_OUTING -> tr("Приходит после первой вылазки", "Comes after the first outing")
    }
}

/** The moon's phase, from a known new moon and the mean synodic month. */
object Moon {
    private const val NEW = 947182440000L // 2000-01-06 18:14 UTC
    private const val MONTH = 29.530588853

    /** Age in days since the new moon, 0..29.5. */
    fun age(ms: Long): Double {
        val days = (ms - NEW) / 86_400_000.0
        return ((days % MONTH) + MONTH) % MONTH
    }

    fun full(ms: Long) = abs(age(ms) - MONTH / 2) <= 1.2
}
