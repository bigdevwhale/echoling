package app.echoling.domain

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/** A course as it lies in assets/course/<lang>/ (see design/COURSE_FORMAT.md): content only, the tasks are made from it. */
@Serializable
data class CourseHead(val lang: String, val tts: String, val spaces: Boolean = true, val bases: List<String> = emptyList())

@Serializable
data class Word(
    val id: String, val w: String, val r: String = "", val k: String = "", val g: String = "",
    val t: Map<String, List<String>> = emptyMap(), val pic: String = "",
    /** Other written forms met in the course's sentences (tengo, tienes for tener): a sentence with one waits for this word. */
    val f: List<String> = emptyList(),
) {
    fun mean(base: String) = t[base].orEmpty().ifEmpty { t.values.firstOrNull().orEmpty() }
}

@Serializable
data class Example(val s: String, val r: String = "", val t: Map<String, String> = emptyMap())

@Serializable
data class Drill(val s: String, val a: String, val opts: List<String> = emptyList(), val t: Map<String, String> = emptyMap(), val why: Map<String, String> = emptyMap())

@Serializable
data class Grammar(
    val id: String, val title: Map<String, String> = emptyMap(), val note: Map<String, String> = emptyMap(),
    val table: List<List<String>> = emptyList(), val examples: List<Example> = emptyList(), val drills: List<Drill> = emptyList(),
)

@Serializable
data class Sentence(
    val s: String, val tok: List<String> = emptyList(), val r: String = "", val alt: List<String> = emptyList(),
    val t: Map<String, List<String>> = emptyMap(),
) {
    fun mean(base: String) = t[base].orEmpty().ifEmpty { t.values.firstOrNull().orEmpty() }
}

@Serializable
data class Line(val who: String = "pet", val s: String, val tok: List<String> = emptyList(), val r: String = "", val t: Map<String, String> = emptyMap())

@Serializable
data class Question(val q: Map<String, String> = emptyMap(), val opts: Map<String, List<String>> = emptyMap(), val a: Int = 0)

@Serializable
data class Dialog(val title: Map<String, String> = emptyMap(), val lines: List<Line> = emptyList(), val questions: List<Question> = emptyList())

/** How a chapter's words and grammar are sorted into one of its sections (the unit file's "sections"). */
@Serializable
data class SectionRef(val key: String, val words: List<String> = emptyList(), val grammar: List<String> = emptyList())

/** A section as all languages share it (assets/course/sections.json): its key and title. */
@Serializable
data class SectionMeta(val key: String, val title: Map<String, String> = emptyMap(), val pic: String = "")

@Serializable
data class Chapter(
    val id: String, val level: String = "A1", val place: String = "cafe", val title: Map<String, String> = emptyMap(),
    val words: List<Word> = emptyList(), val grammar: List<Grammar> = emptyList(), val sentences: List<Sentence> = emptyList(),
    val dialog: Dialog? = null, val sections: List<SectionRef> = emptyList(),
    /** A short text to read and listen to at the end of the chapter, of its words and the ones before; lines are told by "text". */
    val reading: Dialog? = null,
)

/** A part of a chapter with its own small topic: its words and rules, cut into a few short lessons of different kinds. */
class Section(
    val key: String, val n: Int, val title: Map<String, String>, val words: List<Word>, val grammar: List<Grammar>, val plans: List<LessonPlan>,
    /** The picture of the section, drawn once for all languages (or borrowed from another section). */
    val pic: String = "sec_$key",
)

/** One language's course: its head and its chapters in order, with the sections and lessons each chapter is cut into. */
class Course(val head: CourseHead, val chapters: List<Chapter>, private val meta: Map<String, List<SectionMeta>> = emptyMap()) {
    val lang get() = head.lang
    val spaces get() = head.spaces
    private val wordIndex = chapters.flatMap { c -> c.words.map { it.id to (c to it) } }.toMap()
    fun word(id: String) = wordIndex[id]?.second
    fun chapterOfWord(id: String) = wordIndex[id]?.first
    fun chapter(id: String) = chapters.firstOrNull { it.id == id }
    fun index(id: String) = chapters.indexOfFirst { it.id == id }
    val grammars get() = chapters.flatMap { c -> c.grammar.map { c to it } }
    fun grammar(id: String) = chapters.firstNotNullOfOrNull { c -> c.grammar.firstOrNull { it.id == id } }

    private val cut = HashMap<String, List<Section>>()

    /** A chapter's sections, each with its lessons (see [Cutter]); the chapter's dialog closes the last one. */
    fun sections(c: Chapter): List<Section> = synchronized(cut) { cut.getOrPut(c.id) { Cutter(this, c, meta[c.id].orEmpty()).run() } }

    /** All the lessons of a chapter, in order: their [LessonPlan.n] is their place in this list. */
    fun lessons(c: Chapter): List<LessonPlan> = sections(c).flatMap { it.plans }

    fun section(c: Chapter, key: String) = sections(c).firstOrNull { it.key == key }

    private val pools = HashMap<String, List<Pair<String, String>>>()

    /** Every word tile of the course's sentences (base = null) or of their meanings in a base language, with its normal form: made once, the spare tiles for building. */
    fun tilePool(base: String?): List<Pair<String, String>> = synchronized(pools) {
        pools.getOrPut(base ?: "") {
            val all = if (base == null) chapters.flatMap { c -> c.sentences.flatMap { tiles(it.s, it.tok) } }
            else chapters.flatMap { c -> c.sentences.flatMap { Check.words(it.mean(base).firstOrNull().orEmpty()) } }
            all.distinct().map { it to Check.norm(it) }
        }
    }

    /** A sentence's word tiles: given ones for ja/zh, otherwise split at spaces. */
    fun tiles(s: String, tok: List<String>): List<String> = if (tok.isNotEmpty()) tok else Check.words(s)

    companion object {
        const val WORDS_PER_LESSON = 5
        val JSON = Json { ignoreUnknownKeys = true; isLenient = true; coerceInputValues = true }
    }
}

/** WORDS: new words; GRAMMAR: a rule; LISTEN / SPEAK: the section so far by ear / aloud; STORY: the section's little scene that closes it. */
enum class LessonKind { WORDS, GRAMMAR, DIALOG, REVIEW, TEST, LISTEN, SPEAK, STORY, READING }

/** Which part of a chapter a lesson teaches; [sentences] are the chapter's sentences it uses; [section] the key of its section. */
data class LessonPlan(
    val chapter: String, val n: Int, val kind: LessonKind, val words: List<String>, val sentences: List<Sentence>, val grammar: String?,
    val section: String = "",
)

/** The languages, as taught and as named; [hello]: how the town greets you, in its own language. */
enum class Tongue(val code: String, val ru: String, val en: String, val native: String, val hello: String) {
    EN("en", "Английский", "English", "English", "Hello!"),
    ES("es", "Испанский", "Spanish", "Español", "¡Hola!"),
    FR("fr", "Французский", "French", "Français", "Bonjour !"),
    DE("de", "Немецкий", "German", "Deutsch", "Hallo!"),
    JA("ja", "Японский", "Japanese", "日本語", "こんにちは"),
    IT("it", "Итальянский", "Italian", "Italiano", "Ciao!"),
    KO("ko", "Корейский", "Korean", "한국어", "안녕하세요"),
    ZH("zh", "Китайский", "Chinese", "中文", "你好"),
    RU("ru", "Русский", "Russian", "Русский", "Привет!"),
    PT("pt", "Португальский", "Portuguese", "Português", "Olá!"),
    TR("tr", "Турецкий", "Turkish", "Türkçe", "Merhaba!"),
    AR("ar", "Арабский", "Arabic", "العربية", "مرحبًا!"),
    HI("hi", "Хинди", "Hindi", "हिन्दी", "नमस्ते!"),
    NL("nl", "Нидерландский", "Dutch", "Nederlands", "Hallo!"),
    PL("pl", "Польский", "Polish", "Polski", "Cześć!"),
    SV("sv", "Шведский", "Swedish", "Svenska", "Hej!"),
    EL("el", "Греческий", "Greek", "Ελληνικά", "Γεια σου!"),
    HE("he", "Иврит", "Hebrew", "עברית", "!שלום"),
    TH("th", "Тайский", "Thai", "ภาษาไทย", "สวัสดี");

    /** Written right to left (Arabic, Hebrew): tiles and answers are laid out that way. */
    val rtl get() = code in RTL

    val title get() = tr(ru, en)

    companion object {
        fun of(code: String) = entries.firstOrNull { it.code == code } ?: ES
        val RTL = setOf("ar", "he")
        /** Written without spaces between words: sentences come cut into tiles ("tok"). */
        val NOSPACE = setOf("ja", "zh", "th")
        /** Languages whose dictionary forms carry an article in front ("der Bahnhof", "het huis"). */
        val ARTICLED = setOf("es", "fr", "de", "it", "pt", "nl", "sv", "el")
    }
}

/** The base language: the one the interface speaks (Russian or English). */
fun base() = if (Lang.ru) "ru" else "en"

/** A two-language text from the course in the base language, falling back to whatever there is. */
fun Map<String, String>.inBase(): String = this[base()] ?: this["en"] ?: this["ru"] ?: values.firstOrNull().orEmpty()
fun Map<String, List<String>>.inBaseList(): List<String> = this[base()] ?: this["en"] ?: this["ru"] ?: values.firstOrNull().orEmpty()
