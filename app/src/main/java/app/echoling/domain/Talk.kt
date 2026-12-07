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

/** Real-life errands in the language, by level: done honestly, stamped into the passport. */
data class Outing(val key: String, val stamp: Int, val level: String, val ru: String, val en: String) {
    val title get() = tr(ru, en)

    companion object {
        val ALL = listOf(
            // A1: a word or two, said out loud to someone or to yourself
            Outing("coffee", 0, "A1", "Закажи кофе или чай на изучаемом языке", "Order a coffee or tea in the language"),
            Outing("hello", 16, "A1", "Поздоровайся и попрощайся с кем-нибудь на изучаемом языке", "Say hello and goodbye to someone in the language"),
            Outing("intro", 17, "A1", "Представься вслух: имя, откуда ты, чем занимаешься", "Introduce yourself out loud: your name, where you're from, what you do"),
            Outing("thanks", 14, "A1", "Поблагодари кого-нибудь на изучаемом языке", "Thank someone in the language"),
            Outing("label", 15, "A1", "Подпиши стикерами десять вещей дома", "Label ten things at home with sticky notes"),
            Outing("list", 18, "A1", "Напиши список покупок на изучаемом языке", "Write a shopping list in the language"),
            Outing("kitchen", 19, "A1", "Назови вслух десять вещей на кухне", "Name ten things in the kitchen out loud"),
            Outing("numbers", 20, "A1", "Прочитай вслух все цены в чеке", "Read every price on a receipt out loud"),
            Outing("weather", 21, "A1", "Скажи вслух, какая сегодня погода и что ты наденешь", "Say out loud what the weather is like and what you'll wear"),
            Outing("bakery", 2, "A1", "Купи что-нибудь в пекарне или кафе", "Buy something at a bakery or café"),
            Outing("shop", 3, "A1", "Спроси в магазине, сколько это стоит", "Ask in a shop how much something costs"),
            Outing("cartoon", 22, "A1", "Посмотри мультфильм или детскую передачу", "Watch a cartoon or a children's show"),
            Outing("phone", 9, "A1", "Переключи телефон на изучаемый язык на день", "Switch your phone to the language for a day"),
            // A2: short exchanges and short texts
            Outing("menu", 23, "A2", "Прочитай меню и закажи блюдо, не заглядывая в перевод", "Read a menu and order a dish without looking at a translation"),
            Outing("ticket", 1, "A2", "Спроси о билете или расписании", "Ask about a ticket or a timetable"),
            Outing("way", 5, "A2", "Спроси дорогу", "Ask for the way"),
            Outing("market", 29, "A2", "Купи что-нибудь на рынке, назвав, сколько тебе нужно", "Buy something at a market, saying how much you want"),
            Outing("weekend", 24, "A2", "Расскажи кому-нибудь о своих выходных", "Tell someone about your weekend"),
            Outing("postcard", 25, "A2", "Напиши открытку или короткое письмо другу", "Write a postcard or a short letter to a friend"),
            Outing("letter", 10, "A2", "Напиши кому-нибудь сообщение на изучаемом языке", "Write someone a message in the language"),
            Outing("diary", 13, "A2", "Запиши три предложения о своём дне", "Write three sentences about your day"),
            Outing("photo", 28, "A2", "Опиши вслух пять фотографий из телефона", "Describe five photos on your phone out loud"),
            Outing("recipe", 11, "A2", "Приготовь блюдо по рецепту на изучаемом языке", "Cook from a recipe in the language"),
            Outing("song", 8, "A2", "Выучи куплет песни и спой его", "Learn a verse of a song and sing it"),
            Outing("video", 26, "A2", "Посмотри короткое видео блогера на изучаемом языке", "Watch a short video by a blogger in the language"),
            Outing("game", 27, "A2", "Поиграй в игру на изучаемом языке", "Play a game in the language"),
            // B1: real conversations, whole texts, things you arrange yourself
            Outing("chat", 4, "B1", "Поговори пять минут с носителем языка", "Talk with a native speaker for five minutes"),
            Outing("call", 30, "B1", "Позвони и запишись куда-нибудь или забронируй столик", "Phone to book an appointment or a table"),
            Outing("news", 31, "B1", "Прочитай новость и перескажи её своими словами", "Read a news story and retell it in your own words"),
            Outing("book", 7, "B1", "Прочитай страницу книги или статьи", "Read a page of a book or an article"),
            Outing("podcast", 12, "B1", "Послушай подкаст или радио 15 минут", "Listen to a podcast or radio for 15 minutes"),
            Outing("film", 6, "B1", "Посмотри серию без субтитров на родном языке", "Watch an episode without subtitles in your own language"),
            Outing("forum", 32, "B1", "Задай вопрос или напиши комментарий на форуме", "Ask a question or leave a comment on a forum"),
            Outing("exchange", 33, "B1", "Сходи на языковой обмен или созвонись с партнёром по языку", "Go to a language exchange or call a language partner"),
            Outing("museum", 34, "B1", "Пройди экскурсию или аудиогид на изучаемом языке", "Take a tour or an audio guide in the language"),
            Outing("complain", 35, "B1", "Вежливо пожалуйся или верни покупку", "Politely complain or return something you bought"),
            Outing("trip", 36, "B1", "Спланируй поездку по сайтам на изучаемом языке", "Plan a trip using websites in the language"),
            Outing("voice", 37, "B1", "Запиши голосовое о фильме или книге: что понравилось и почему", "Record a voice message about a film or a book: what you liked and why"),
            Outing("review", 38, "B1", "Напиши отзыв о кафе, месте или покупке", "Write a review of a café, a place or something you bought"),
            Outing("teach", 39, "B1", "Объясни кому-нибудь, как что-то сделать, шаг за шагом", "Explain to someone how to do something, step by step"),
            // B2: long stretches, opinions, the language at full speed
            Outing("movie", 40, "B2", "Посмотри фильм целиком без субтитров", "Watch a whole film with no subtitles at all"),
            Outing("debate", 41, "B2", "Поспорь с кем-нибудь, отстаивая своё мнение", "Argue with someone, standing up for your view"),
            Outing("novel", 42, "B2", "Прочитай главу романа", "Read a chapter of a novel"),
            Outing("lecture", 43, "B2", "Посмотри лекцию или выступление и перескажи главное", "Watch a lecture or a talk and retell the main points"),
            Outing("joke", 44, "B2", "Расскажи анекдот или смешную историю так, чтобы засмеялись", "Tell a joke or a funny story so that people laugh"),
            Outing("email", 45, "B2", "Напиши официальное письмо: в компанию, школу или службу", "Write a formal letter: to a company, a school or an office"),
            Outing("story", 46, "B2", "Расскажи историю из детства, говоря пять минут без остановки", "Tell a story from your childhood, talking for five minutes straight"),
            Outing("think", 47, "B2", "Целый час думай на изучаемом языке, не переводя", "Think in the language for a whole hour, without translating"),
            Outing("interview", 48, "B2", "Пройди пробное собеседование на изучаемом языке", "Do a mock job interview in the language"),
            Outing("translate", 49, "B2", "Переведи страницу текста на родной язык, а потом обратно", "Translate a page into your own language, then back again"),
            Outing("dub", 50, "B2", "Озвучь сцену из фильма вместе с актёрами", "Dub a scene from a film along with the actors"),
            Outing("comments", 51, "B2", "Прочитай спор в комментариях и выскажись сам", "Read an argument in the comments and give your own view"),
            // C1: a whole day, a stage, nuance
            Outing("allday", 52, "C1", "Проведи целый день только на изучаемом языке", "Spend a whole day in the language only"),
            Outing("present", 53, "C1", "Сделай доклад или презентацию на десять минут", "Give a ten-minute talk or presentation"),
            Outing("essay", 54, "C1", "Напиши эссе на страницу о том, что тебя волнует", "Write a one-page essay about something you care about"),
            Outing("ownpod", 55, "C1", "Запиши свой подкаст или видео на пять минут", "Record your own five-minute podcast or video"),
            Outing("slang", 56, "C1", "Выпиши пять сленговых выражений из сериала и употреби одно в разговоре", "Note five slang phrases from a show and use one in a conversation"),
            Outing("theatre", 57, "C1", "Сходи в театр, на стендап или на живое выступление", "Go to a play, a stand-up show or a live performance"),
            Outing("poem", 58, "C1", "Выучи стихотворение наизусть", "Learn a poem by heart"),
            Outing("helper", 59, "C1", "Помоги новичку: ответь на его вопрос о языке", "Help a beginner: answer their question about the language"),
            Outing("classic", 60, "C1", "Прочитай рассказ классика в оригинале", "Read a short story by a classic author in the original"),
            Outing("pun", 61, "C1", "Найди игру слов и объясни её кому-нибудь", "Find a pun and explain it to someone"),
            Outing("meeting", 62, "C1", "Проведи встречу или рабочий созвон на изучаемом языке", "Run a meeting or a work call in the language"),
            Outing("tale", 63, "C1", "Напиши короткий рассказ", "Write a short story"),
        )
        /** The levels the learner has reached, up to and including [level]. */
        fun open(level: String) = Tips.LEVELS.indexOf(level).let { i -> Tips.LEVELS.take(if (i < 0) 1 else i + 1) }
        fun of(key: String) = ALL.firstOrNull { it.key == key }
    }
}
