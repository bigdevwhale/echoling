package app.echoling.domain

/** A pet never stops growing: after the three stages it keeps gaining levels, each a little longer than the last. */
object Levels {
    /** Food needed to reach [level] (level 1 at 0): 100, 300, 600, 1000, 1500… */
    fun need(level: Int) = 50 * (level - 1) * level

    fun of(food: Int): Int {
        var l = 1
        while (need(l + 1) <= food) l++
        return l
    }

    /** How far into the current level, 0..1. */
    fun part(food: Int): Float {
        val l = of(food)
        return (food - need(l)).toFloat() / (need(l + 1) - need(l))
    }

    /** Feathers a pet brings home when it reaches [level]. */
    fun reward(level: Int) = 5 * level

    /** What the pet is to you, by level. */
    fun bond(level: Int) = when {
        level >= 20 -> tr("Родная душа", "Kindred soul")
        level >= 15 -> tr("Лучший друг", "Best friend")
        level >= 10 -> tr("Друг", "Friend")
        level >= 5 -> tr("Приятель", "Pal")
        else -> tr("Знакомый", "Acquaintance")
    }
}

/** A treat from the town's kitchen: the leader eats it at once and grows. [pic] is also the word: it shows in the course's language. */
data class Treat(val pic: String, val price: Int, val food: Int)

object Treats {
    val ALL = listOf(
        Treat("bread", 20, 60), Treat("cheese", 25, 80), Treat("strawberry", 25, 80), Treat("chocolate", 30, 100),
        Treat("icecream", 35, 120), Treat("cake", 45, 160),
    )
    fun of(pic: String) = ALL.firstOrNull { it.pic == pic }
}

/** Bet feathers on lighting this week's flame. */
object Wager {
    const val STAKE = 50
    const val WIN = 120
}

/** Badges for things done, in three tiers; each tier is claimed once for feathers. */
data class Badge(val key: String, val ru: String, val en: String, val tiers: List<Int>, val value: (World) -> Int) {
    val title get() = tr(ru, en)
    /** What to do for it, shown when the badge is tapped (#17). */
    val how get() = HOW[key]?.let { (r, e) -> tr(r, e) }.orEmpty()
    fun tier(w: World) = tiers.count { value(w) >= it }
    fun next(w: World) = tiers.firstOrNull { value(w) < it }

    companion object {
        private val HOW = mapOf(
            "words" to ("Учи новые слова на уроках курса. Слова глав, открытых тестом, тоже считаются." to "Learn new words in course lessons. Words of chapters a test opened count too."),
            "days" to ("Занимайся каждый день – хватит одного урока. Считаются дни, когда ты занимался." to "Study every day – one lesson is enough. Counts the days you studied."),
            "lessons" to ("Проходи любые уроки: курс, повторение, тренировки, блиц." to "Finish any lessons: the course, reviews, workouts, blitz."),
            "chapters" to ("Заканчивай главы курса: все уроки главы или её экзамен." to "Finish course chapters: all their lessons or their test."),
            "flames" to ("Зажигай огонёк недели: занимайся пять дней из семи." to "Light the week's flame: study five days out of seven."),
            "voice" to ("Отвечай вслух в заданиях «Скажи вслух» – в уроках и в тренировке «Говорение»." to "Answer out loud in «Say it» tasks – in lessons and in the Speaking workout."),
            "ear" to ("Выполняй задания на слух: выбор услышанного, диктанты, сборка фразы по звуку." to "Do listening tasks: pick what you hear, dictations, build a phrase by ear."),
            "pets" to ("Собирай питомцев: яйца приходят за главы, задания, особые дни и вылазки." to "Collect pets: eggs come for chapters, errands, special days and outings."),
            "stamps" to ("Делай вылазки – настоящие дела на языке. Они в «Практике», за каждую – марка в паспорт." to "Go on outings – real things done in the language. They're in Practice; each brings a stamp in the passport."),
            "blitz" to ("Побей свой рекорд в блице «60 секунд» в «Практике». Считается лучший результат." to "Beat your record in the 60-second blitz in Practice. Your best score counts."),
            "cards" to ("Собирай открытки: они продаются в лавке за пёрышки." to "Collect postcards: they're sold in the shop for feathers."),
            "fests" to ("Проходи праздничные уроки: когда в городе праздник, на главном экране появляется лента." to "Take festival lessons: when there's a festival in town, a ribbon shows on the main screen."),
            "glyphs" to ("Учи письменность языка: буквы и знаки в прописях «Практики»." to "Learn the language's script: letters and signs in Practice's writing drills."),
        )
        val REWARD = listOf(20, 50, 120)
        val ALL = listOf(
            Badge("words", "Словарный запас", "Vocabulary", listOf(50, 250, 1000)) { it.count("learned") },
            Badge("days", "Постоянство", "Steadiness", listOf(7, 30, 100)) { it.count("studyDays") },
            Badge("lessons", "Ученик", "Student", listOf(25, 150, 500)) { it.count("lessons") },
            Badge("chapters", "Путешественник", "Traveller", listOf(3, 15, 40)) { it.count("chapters") },
            Badge("flames", "Огонёк", "Flame", listOf(2, 8, 26)) { it.flames.size },
            Badge("voice", "Голос", "Voice", listOf(30, 200, 800)) { it.count("spoke") },
            Badge("ear", "Чуткое ухо", "Keen ear", listOf(50, 300, 1000)) { it.count("heard") },
            Badge("pets", "Питомник", "Menagerie", listOf(3, 8, 20)) { it.pets.size },
            Badge("stamps", "Паспорт", "Passport", listOf(1, 5, 15)) { it.stamps.size },
            Badge("blitz", "Блиц", "Blitz", listOf(15, 25, 35)) { w -> w.records.values.maxOrNull() ?: 0 },
            Badge("cards", "Открытки", "Postcards", listOf(5, 30, 100)) { it.postcards.size },
            Badge("fests", "Праздники", "Festivals", listOf(1, 4, 12)) { it.fests.size },
            Badge("glyphs", "Каллиграф", "Calligrapher", listOf(20, 100, 400)) { Scripts.countAll(it) },
        )
    }
}

/** What the pet found in town after the day's first lesson. */
enum class Find { FEATHERS, COUPON, REST }

/** Postcards of a language: a picture, a caption in the language and a fact (assets/postcards/<lang>.json). */
@kotlinx.serialization.Serializable
data class Postcard(val id: String, val s: String, val r: String = "", val t: Map<String, String> = emptyMap(), val fact: Map<String, String> = emptyMap(), val art: String = "") {
    fun mean(base: String) = t[base] ?: t.values.firstOrNull().orEmpty()
}

/** A festival of a language's country (assets/events/<lang>.json): a window of days, a few words, a festive lesson. */
@kotlinx.serialization.Serializable
data class Festival(val id: String, val from: String, val to: String, val name: Map<String, String> = emptyMap(), val about: Map<String, String> = emptyMap(), val words: List<Word> = emptyList()) {
    val title get() = tr(name["ru"] ?: name["en"].orEmpty(), name["en"] ?: name["ru"].orEmpty())
    val text get() = tr(about["ru"] ?: about["en"].orEmpty(), about["en"] ?: about["ru"].orEmpty())
    /** The festival's own name in its language, when it has one. */
    val own get() = name["t"].orEmpty()
    /** «1–7 января», «20 марта – 15 апреля». */
    val dates: String get() {
        val (m1, d1) = from.split('-').map { it.toInt() }
        val (m2, d2) = to.split('-').map { it.toInt() }
        val ru = listOf("января", "февраля", "марта", "апреля", "мая", "июня", "июля", "августа", "сентября", "октября", "ноября", "декабря")
        val en = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
        return if (m1 == m2) tr("$d1–$d2 ${ru[m1 - 1]}", "${en[m1 - 1]} $d1–$d2")
        else tr("$d1 ${ru[m1 - 1]} – $d2 ${ru[m2 - 1]}", "${en[m1 - 1]} $d1 – ${en[m2 - 1]} $d2")
    }
}

object Festivals {
    private val cache = mutableMapOf<String, List<Festival>>()
    fun of(ctx: android.content.Context, lang: String): List<Festival> = cache.getOrPut(lang) {
        runCatching { Course.JSON.decodeFromString<List<Festival>>(ctx.assets.open("events/$lang.json").bufferedReader().readText()) }.getOrDefault(emptyList())
    }
    /** The festival on [day] (an epoch day), if any: windows never cross the new year. */
    fun on(list: List<Festival>, day: Long): Festival? {
        val d = java.time.LocalDate.ofEpochDay(day)
        val md = "%02d-%02d".format(d.monthValue, d.dayOfMonth)
        return list.firstOrNull { md >= it.from && md <= it.to }
    }
    fun key(lang: String, id: String, day: Long) = "$lang/$id/${java.time.LocalDate.ofEpochDay(day).year}"
    const val FEATHERS = 40
}

object Postcards {
    const val PRICE = 60
    private val cache = mutableMapOf<String, List<Postcard>>()
    fun of(ctx: android.content.Context, lang: String): List<Postcard> = cache.getOrPut(lang) {
        runCatching { Course.JSON.decodeFromString<List<Postcard>>(ctx.assets.open("postcards/$lang.json").bufferedReader().readText()) }.getOrDefault(emptyList())
    }
}
