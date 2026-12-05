package app.echoling.domain

import kotlinx.serialization.Serializable

/** An article on how to learn (assets/guide/articles.json) or on one language (course/<lang>/guide.json). */
@Serializable
data class Article(
    val id: String, val topic: String = "", val level: String = "", val min: Int = 3,
    val title: Map<String, String> = emptyMap(), val lead: Map<String, String> = emptyMap(),
    val body: Map<String, List<String>> = emptyMap(), val `try`: Map<String, String> = emptyMap(),
) {
    fun has(base: String) = title[base] != null && body[base].orEmpty().isNotEmpty()
    fun blocks(base: String) = body[base].orEmpty().ifEmpty { body.values.firstOrNull().orEmpty() }
}

@Serializable
data class ArticleFile(val articles: List<Article> = emptyList())

object Guide {
    fun topicTitle(topic: String) = when (topic) {
        "memory" -> tr("Память", "Memory")
        "input" -> tr("Слушать и читать", "Listening and reading")
        "output" -> tr("Говорить и писать", "Speaking and writing")
        "habit" -> tr("Привычка", "Habit")
        "level" -> tr("Уровни", "Levels")
        "script" -> tr("Письмо", "Writing system")
        "sound" -> tr("Звуки", "Sounds")
        "trap" -> tr("Ловушки", "Traps")
        "practice" -> tr("Как практиковать", "How to practise")
        "culture" -> tr("Культура", "Culture")
        else -> topic
    }

    /** The article worth reading next: one for the language first, then unread ones suiting the level. */
    fun next(all: List<Article>, read: Set<String>, level: String, day: Long): Article? {
        val lv = Tips.LEVELS.indexOf(level)
        val fit = all.filter { it.id !in read && (it.level.isEmpty() || Tips.LEVELS.indexOf(it.level) <= lv) }
        if (fit.isEmpty()) return null
        return fit[(day % fit.size).toInt()]
    }
}

/** Numbers for the diary: time, words held, accuracy, what is coming. */
class Diary(val w: World, val lang: String, val today: Long, val now: Long) {
    private val mine = w.cards.filterKeys { it.startsWith("$lang|") }
    val words = mine.count { it.key.startsWith("$lang|w|") }
    val firm = mine.count { it.key.startsWith("$lang|w|") && it.value.recall(now) > 0.9 }
    val shaky = mine.filter { it.key.startsWith("$lang|w|") && it.value.lapses >= 2 }.keys
    val dueNow = mine.count { it.value.due() <= now }

    /** Minutes per day, oldest first. */
    fun minutes(days: Int) = (days - 1 downTo 0).map { w.day(today - it).minutes }

    /** Cards that fall due on each of the next [days] days (today includes what is overdue). */
    fun forecast(days: Int): List<Int> {
        val out = IntArray(days)
        val dayMs = 86_400_000L
        val start = (now / dayMs) * dayMs
        for (c in mine.values) {
            val i = ((c.due() - start) / dayMs).toInt().coerceAtLeast(0)
            if (i < days) out[i]++
        }
        return out.toList()
    }

    private fun week() = (0 until 7).map { w.day(today - it) }
    val weekMinutes get() = week().sumOf { it.minutes }
    val weekDays get() = week().count { it.seconds > 0 }
    val weekRight get() = week().sumOf { it.right }
    val weekWrong get() = week().sumOf { it.wrong }
    val accuracy get() = if (weekRight + weekWrong == 0) -1 else weekRight * 100 / (weekRight + weekWrong)
    val weekSpoke get() = week().sumOf { it.spoke }
    val weekHeard get() = week().sumOf { it.heard }
    val weekNew get() = week().sumOf { it.newWords }
}

/** What would help most today, read from the diary: one piece of advice with one action. */
enum class Advice { START, DEBT, SLOW, SHAKY, SPEAK, LISTEN, OUTSIDE, KEEP }

object Coach {
    fun advice(d: Diary): Advice = when {
        d.words == 0 -> Advice.START
        d.dueNow >= 40 -> Advice.DEBT
        d.accuracy in 0..69 && d.weekRight + d.weekWrong >= 30 -> Advice.SLOW
        d.shaky.size >= 5 && d.w.hooks.keys.count { it in d.shaky } < d.shaky.size / 2 -> Advice.SHAKY
        d.weekDays >= 2 && d.weekSpoke < 5 -> Advice.SPEAK
        d.weekDays >= 2 && d.weekHeard < 10 -> Advice.LISTEN
        d.weekDays >= 4 -> Advice.OUTSIDE
        else -> Advice.KEEP
    }

    fun title(a: Advice) = when (a) {
        Advice.START -> tr("Начни с первого урока", "Start with the first lesson")
        Advice.DEBT -> tr("Сначала долги", "Debts first")
        Advice.SLOW -> tr("Чуть медленнее", "A little slower")
        Advice.SHAKY -> tr("Зацепки для трудных слов", "Hooks for hard words")
        Advice.SPEAK -> tr("Пора поговорить", "Time to speak")
        Advice.LISTEN -> tr("Больше слушать", "More listening")
        Advice.OUTSIDE -> tr("Выйди за пределы приложения", "Step outside the app")
        Advice.KEEP -> tr("Всё идёт как надо", "All on track")
    }

    fun text(a: Advice, d: Diary) = when (a) {
        Advice.START -> tr("Первый урок – пять минут: десяток слов, картинки и звук.", "The first lesson takes five minutes: a dozen words, pictures and sound.")
        Advice.DEBT -> tr("Накопилось ${d.dueNow} повторений. Пока не разберёшь хотя бы половину, новые слова будут только мешать: старые начнут забываться.",
            "${d.dueNow} reviews have piled up. Until at least half are done, new words would only push the old ones out.")
        Advice.SLOW -> tr("За неделю верно только ${d.accuracy}% ответов. Лучше пройти урок ещё раз или разобрать ошибки, чем брать новый.",
            "Only ${d.accuracy}% right this week. Better to redo a lesson or fix mistakes than to take a new one.")
        Advice.SHAKY -> tr("${d.shaky.size} слов уже не раз забывались. Придумай для каждого свою зацепку – картинку или созвучие, – и они перестанут ускользать.",
            "${d.shaky.size} words keep slipping away. Give each your own hook – an image or a sound-alike – and they will stay.")
        Advice.SPEAK -> tr("На этой неделе почти не было речи вслух. «Тень»: слушаешь фразу и повторяешь за голосом – так ставится произношение.",
            "You hardly spoke aloud this week. Shadowing: hear a sentence and repeat it with the voice – that's how pronunciation settles.")
        Advice.LISTEN -> tr("На этой неделе почти ничего не звучало. Десять минут на слух – и речь начнёт распадаться на слова.",
            "Little listening this week. Ten minutes by ear and speech starts falling into words.")
        Advice.OUTSIDE -> tr("Ты занимаешься почти каждый день – отлично. Теперь добавь язык в жизнь: совет на сегодня ниже.",
            "You study nearly every day – great. Now bring the language into your life: today's tip is below.")
        Advice.KEEP -> tr("Следующий урок ждёт. Пять дней из семи – и огонёк недели загорится.", "The next lesson is waiting. Five days of seven and the week's flame lights up.")
    }
}
