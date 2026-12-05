package app.echoling.domain

import kotlin.random.Random

/** What a pet says: only what the learner already knows. The words it knows grow with the learner's. */
object Talk {
    /** How far the pet's speech has come, by words known. */
    enum class Level(val from: Int, val ru: String, val en: String) {
        BABBLE(0, "Лепет", "Babble"), WORD(15, "Слово", "Words"), PHRASE(50, "Фраза", "Phrases"), TALK(150, "Беседа", "Talk");

        val title get() = tr(ru, en)

        companion object {
            fun of(words: Int) = entries.last { words >= it.from }
            fun next(words: Int) = entries.firstOrNull { it.from > words }
        }
    }

    /** One line: (target text, its meaning in the base language). */
    data class Said(val text: String, val roman: String, val meaning: String)

    fun line(st: Studied, rnd: Random): Said? {
        val words = st.words
        if (words.isEmpty()) return null
        return when (Level.of(words.size)) {
            Level.BABBLE -> {
                // a word half-said: its first syllable, twice, then the whole word
                val wd = words.random(rnd)
                val bare = wd.w.substringAfter(' ')
                val cut = bare.take(if (st.course.spaces) 2 else 1)
                Said("$cut… $cut… ${wd.w}!", wd.r, wd.mean(base()).first())
            }
            Level.WORD -> {
                val wd = words.random(rnd)
                Said(wd.w + if (st.course.spaces) "!" else "！", wd.r, wd.mean(base()).first())
            }
            Level.PHRASE, Level.TALK -> {
                val dialogs = if (Level.of(words.size) == Level.TALK)
                    st.course.chapters.filter { c -> st.p.lessonsDone(c.id) >= st.course.lessons(c).size || c.id in st.p.tested }.mapNotNull { it.dialog }.flatMap { it.lines }
                else emptyList()
                val pool = st.sentences.map { (c, i) -> c.sentences[i].let { Said(it.s, it.r, it.mean(base()).firstOrNull().orEmpty()) } } +
                    dialogs.map { Said(it.s, it.r, it.t.inBase()) }
                pool.randomOrNull(rnd)
            }
        }
    }

    /** The note of the day: two lines the learner knows, and one new word to take with one tap. */
    fun note(st: Studied, course: Course, rnd: Random): Pair<List<Said>, Word?> {
        val lines = List(2) { line(st, rnd) }.filterNotNull().distinctBy { it.text }
        val known = st.words.map { it.id }.toSet()
        val next = course.chapters.flatMap { it.words }.firstOrNull { it.id !in known }
        return lines to next
    }
}

/** Real-life errands in the language: done honestly, stamped into the passport. */
data class Outing(val key: String, val stamp: Int, val ru: String, val en: String) {
    val title get() = tr(ru, en)

    companion object {
        val ALL = listOf(
            Outing("coffee", 0, "Закажи кофе или чай на изучаемом языке", "Order a coffee or tea in the language"),
            Outing("ticket", 1, "Спроси о билете или расписании", "Ask about a ticket or a timetable"),
            Outing("bakery", 2, "Купи что-нибудь в пекарне или кафе", "Buy something at a bakery or café"),
            Outing("shop", 3, "Спроси в магазине, сколько это стоит", "Ask in a shop how much something costs"),
            Outing("chat", 4, "Поговори пять минут с носителем языка", "Talk with a native speaker for five minutes"),
            Outing("way", 5, "Спроси дорогу", "Ask for the way"),
            Outing("film", 6, "Посмотри серию без субтитров на родном языке", "Watch an episode without subtitles in your own language"),
            Outing("book", 7, "Прочитай страницу книги или статьи", "Read a page of a book or an article"),
            Outing("song", 8, "Выучи куплет песни и спой его", "Learn a verse of a song and sing it"),
            Outing("phone", 9, "Переключи телефон на изучаемый язык на день", "Switch your phone to the language for a day"),
            Outing("letter", 10, "Напиши кому-нибудь сообщение на изучаемом языке", "Write someone a message in the language"),
            Outing("recipe", 11, "Приготовь блюдо по рецепту на изучаемом языке", "Cook from a recipe in the language"),
            Outing("podcast", 12, "Послушай подкаст или радио 15 минут", "Listen to a podcast or radio for 15 minutes"),
            Outing("diary", 13, "Запиши три предложения о своём дне", "Write three sentences about your day"),
            Outing("thanks", 14, "Поблагодари кого-нибудь на изучаемом языке", "Thank someone in the language"),
            Outing("label", 15, "Подпиши стикерами десять вещей дома", "Label ten things at home with sticky notes"),
        )
        fun of(key: String) = ALL.firstOrNull { it.key == key }
    }
}
