package app.echoling.domain

/**
 * Cuts a chapter into its sections and each section into short lessons:
 * new words a handful at a time (more at higher levels), a rule right after the words it needs,
 * one lesson by ear or aloud in the middle, and a little story of the section's sentences to close it.
 * Each sentence goes to the first lesson after which all of its words are known, so a sentence is built from what was just learned.
 */
class Cutter(private val course: Course, private val c: Chapter, private val meta: List<SectionMeta>) {
    private val spaced = course.spaces
    private val lang = course.lang

    private class Draft(val kind: LessonKind, val words: List<Word> = emptyList(), val grammar: Grammar? = null) {
        val sentences = mutableListOf<Sentence>()
    }

    fun run(): List<Section> {
        val groups = groups()
        // the lessons of every section, still without sentences
        val drafts = groups.mapIndexed { si, (_, ws, gs) -> draft(si, ws, gs) }
        val flat = drafts.flatten()
        place(flat, drafts)
        var n = 0
        val sections = groups.mapIndexed { si, (ref, ws, gs) ->
            val key = ref.key
            val plans = drafts[si].map { d ->
                LessonPlan(c.id, n++, d.kind, d.words.map { it.id }, d.sentences.toList(), d.grammar?.id, key)
            }.toMutableList()
            if (si == groups.lastIndex && c.dialog != null && c.dialog.lines.isNotEmpty()) plans += LessonPlan(c.id, n++, LessonKind.DIALOG, emptyList(), emptyList(), null, key)
            if (si == groups.lastIndex && c.reading != null && c.reading.lines.isNotEmpty()) plans += LessonPlan(c.id, n++, LessonKind.READING, emptyList(), emptyList(), null, key)
            val m = meta.firstOrNull { it.key == key } ?: meta.getOrNull(si)
            val title = m?.title ?: mapOf("ru" to "Часть ${si + 1}", "en" to "Part ${si + 1}")
            Section(key, si, title, ws, gs, plans, m?.pic?.ifEmpty { null } ?: "sec_$key")
        }
        return sections
    }

    /** The unit's own sorting, made whole (a word or rule it forgot goes to the last / the matching section); without one, even parts. */
    private fun groups(): List<Triple<SectionRef, List<Word>, List<Grammar>>> {
        val byId = c.words.associateBy { it.id }
        val gById = c.grammar.associateBy { it.id }
        val refs = c.sections.filter { it.words.isNotEmpty() }
        if (refs.isNotEmpty()) {
            val used = refs.flatMap { it.words }.toSet()
            val gUsed = refs.flatMap { it.grammar }.toSet()
            val left = c.words.filter { it.id !in used }
            val gLeft = c.grammar.filter { it.id !in gUsed }
            return refs.mapIndexed { i, r ->
                val ws = r.words.mapNotNull { byId[it] } + if (i == refs.lastIndex) left else emptyList()
                val gs = r.grammar.mapNotNull { gById[it] } + gLeft.filterIndexed { k, _ -> (k + 1).coerceAtMost(refs.lastIndex) == i }
                Triple(r, ws, gs)
            }
        }
        val parts = when (c.level) { "A1", "A2" -> 4; "B1", "B2" -> 5; else -> 6 }.coerceAtMost(maxOf(1, c.words.size / 6))
        val chunks = even(c.words, parts)
        return chunks.mapIndexed { i, ws ->
            val key = meta.getOrNull(i)?.key ?: "${c.id}s${i + 1}"
            val gs = c.grammar.filterIndexed { k, _ -> (k + 1).coerceAtMost(chunks.lastIndex) == i }
            Triple(SectionRef(key), ws, gs)
        }
    }

    private fun perLesson() = when (c.level) { "A1" -> 5; "A2" -> 6; "B1" -> 7; else -> 8 }

    /** W, rule, W, rule, …, by ear (even sections) or aloud (odd ones) after the middle, the story last. */
    private fun draft(si: Int, ws: List<Word>, gs: List<Grammar>): List<Draft> {
        val chunks = even(ws, (ws.size + perLesson() - 1) / perLesson())
        val out = mutableListOf<Draft>()
        val practiceAt = (chunks.size - 1) / 2
        chunks.forEachIndexed { i, ch ->
            out += Draft(LessonKind.WORDS, ch)
            gs.getOrNull(i)?.let { out += Draft(LessonKind.GRAMMAR, grammar = it) }
            if (i == practiceAt) out += Draft(if (si % 2 == 0) LessonKind.LISTEN else LessonKind.SPEAK)
        }
        gs.drop(chunks.size).forEach { out += Draft(LessonKind.GRAMMAR, grammar = it) }
        if (chunks.isEmpty()) gs.forEach { out += Draft(LessonKind.GRAMMAR, grammar = it) }
        out += Draft(LessonKind.STORY)
        return out
    }

    /** Sentences into lessons: each after its last word is taught, spread so no lesson gets too many; the story retells its section. */
    private fun place(flat: List<Draft>, bySection: List<List<Draft>>) {
        val carriers = flat.filter { it.kind != LessonKind.STORY }
        if (carriers.isEmpty() || c.sentences.isEmpty()) return
        val taught = HashMap<String, Int>()
        flat.forEachIndexed { i, d -> d.words.forEach { taught[it.id] = i } }
        val forms = c.words.map { it.id to forms(it) }
        val cap = (c.sentences.size + carriers.size - 1) / carriers.size + 1
        for (s in c.sentences) {
            val text = text(s.s)
            val ready = forms.filter { (_, fs) -> fs.any { has(text, it) } }.maxOfOrNull { (id, _) -> taught[id] ?: -1 } ?: -1
            val after = flat.indices.filter { it >= ready && flat[it].kind != LessonKind.STORY }
            val pick = after.take(4).firstOrNull { flat[it].sentences.size < cap }
                ?: after.minByOrNull { flat[it].sentences.size }
                ?: flat.indices.filter { flat[it].kind != LessonKind.STORY }.minBy { flat[it].sentences.size }
            flat[pick].sentences += s
        }
        // a story of up to six of its section's sentences, borrowing from the sections before when its own are few
        val seen = mutableListOf<Sentence>()
        for (sec in bySection) {
            val own = sec.filter { it.kind != LessonKind.STORY }.flatMap { it.sentences }
            seen += own
            val story = sec.last()
            val lines = (own.takeLast(6) + if (own.size < 3) (seen - own.toSet()).takeLast(3 - own.size) else emptyList()).distinct()
            story.sentences += lines.take(6)
        }
    }

    /** The words of [pool] met in [s], in the order they come in it. */
    fun wordsIn(s: String, pool: List<Word>): List<Word> {
        val t = text(s)
        return pool.distinctBy { it.id }.mapNotNull { w ->
            forms(w).filter { has(t, it) }.minOfOrNull { f -> t.indexOf(if (spaced && lang != "ko") " $f " else f).let { if (it < 0) Int.MAX_VALUE else it } }?.let { w to it }
        }.sortedBy { it.second }.map { it.first }
    }

    /** Words of [s] that no word of [pool] covers – «abrigue», «cueste» (#55); none for languages written without spaces. */
    fun unknownIn(s: String, pool: List<Word>): List<String> {
        if (!spaced) return emptyList()
        val t = text(s)
        val covered = HashSet<String>()
        pool.distinctBy { it.id }.forEach { w -> forms(w).filter { has(t, it) }.forEach { f -> covered += f.split(' ') } }
        val arts = ARTICLES[lang]?.split('|').orEmpty()
        return Check.words(s).filter { tok -> val l = tok.lowercase().removePrefix("l'"); l !in covered && l !in arts && l.any { it.isLetter() } }
            .distinctBy { it.lowercase() }
    }

    /** For each word the lines it is met in, the shortest first, [max] at most, with the form it takes there (#61). Words met nowhere are left out. */
    fun uses(words: List<Word>, lines: List<Line>, max: Int = 3): List<InUse> {
        val texts = lines.distinctBy { it.s }.sortedBy { it.s.length }.map { it to text(it.s) }
        return words.distinctBy { it.id }.mapNotNull { w ->
            val fs = forms(w)
            val hits = texts.asSequence().mapNotNull { (l, t) -> fs.filter { has(t, it) }.maxByOrNull { it.length }?.let { l to it } }.take(max).toList()
            if (hits.isEmpty()) null else InUse(w, hits)
        }
    }

    // a word's written forms: articles and notes in brackets dropped, «encantado, encantada» split
    private fun forms(w: Word): List<String> {
        val base = w.w.lowercase().replace(Regex("\\s*\\([^)]*\\)"), "")
        val parts = base.split(',', '/').map { strip(it.trim()) }.filter { it.isNotEmpty() }
        return (parts + listOfNotNull(w.k.takeIf { it.isNotEmpty() }?.lowercase()) + w.f.map { it.lowercase() }).distinct()
    }

    private fun strip(s: String): String {
        val art = ARTICLES[lang] ?: return s.trim(' ', '.', '!', '?', '¡', '¿', '…')
        return s.replace(Regex("^($art)\\s+"), "").removePrefix("l'").trim(' ', '.', '!', '?', '¡', '¿', '…')
    }

    private fun text(s: String) = if (spaced) " " + Check.words(s.lowercase().replace("l'", "l' ")).joinToString(" ") + " " else s.lowercase()

    private fun has(text: String, form: String): Boolean = when {
        !spaced -> form.isNotEmpty() && text.contains(form)
        lang == "ko" -> form.length >= 2 && text.split(' ').any { it.startsWith(form) }
        else -> text.contains(" $form ")
    }

    companion object {
        /** The course's words in a sentence, for its glossary after an answer (#13). */
        fun wordsIn(course: Course, s: String): List<Word> =
            Cutter(course, course.chapters.firstOrNull() ?: Chapter(""), emptyList()).wordsIn(s, course.chapters.flatMap { it.words })
        /** The studied words in the course's own sentences: the ones taught, the examples of the rules, the dialogs and texts of finished chapters (#61). */
        fun uses(course: Course, st: Studied): List<InUse> {
            val done = course.chapters.filter { c -> c.id in st.p.tested || course.lessons(c).let { it.isNotEmpty() && st.p.lessonsDone(c.id) >= it.size } }
            val lines = st.sentences.map { (c, n) -> line(c.sentences[n]) } +
                st.grammar.flatMap { g -> g.examples.map { Line("text", it.s, emptyList(), it.r, it.t) } } +
                done.flatMap { it.dialog?.lines.orEmpty() + it.reading?.lines.orEmpty() }
            val cutter = Cutter(course, course.chapters.firstOrNull() ?: Chapter(""), emptyList())
            val met = cutter.uses(st.words, lines).associateBy { it.word.id }
            // a word met in none of them yet borrows from the chapters ahead: a new word or two there beats no sentence at all
            val rest = st.words.filter { it.id !in met }
            val ahead = if (rest.isEmpty()) emptyMap() else cutter.uses(rest, course.chapters.flatMap { c ->
                c.sentences.map(::line) + c.grammar.flatMap { g -> g.examples.map { Line("text", it.s, emptyList(), it.r, it.t) } } + c.dialog?.lines.orEmpty() + c.reading?.lines.orEmpty()
            }, 2).associateBy { it.word.id }
            return st.words.distinctBy { it.id }.mapNotNull { met[it.id] ?: ahead[it.id] }
        }

        // the vowel signs of Devanagari are marks, not letters, and still part of the word
        private fun inWord(c: Char) = c.isLetter() || Character.getType(c).let { it == Character.NON_SPACING_MARK.toInt() || it == Character.COMBINING_SPACING_MARK.toInt() }

        private fun line(s: Sentence) = Line("text", s.s, s.tok, s.r, s.t.mapValues { it.value.firstOrNull().orEmpty() })

        /** Where [form] stands in [s], as a whole word where words are spaced; null when it is written otherwise. */
        fun spot(s: String, form: String): IntRange? {
            // Thai puts spaces between phrases, not words: like Japanese, a word is found anywhere
            val spaced = s.any { it == ' ' } && form.none { it.code in 0x3040..0x9FFF || it.code in 0x0E00..0x0E7F }
            var i = s.indexOf(form, ignoreCase = true)
            while (i >= 0) {
                val end = i + form.length
                val ko = form.any { it.code in 0xAC00..0xD7A3 }
                if (!spaced || ((i == 0 || !inWord(s[i - 1])) && (ko || end >= s.length || !inWord(s[end])))) return i until end
                i = s.indexOf(form, i + 1, ignoreCase = true)
            }
            return null
        }

        fun unknownIn(course: Course, s: String): List<String> =
            Cutter(course, course.chapters.firstOrNull() ?: Chapter(""), emptyList()).unknownIn(s, course.chapters.flatMap { it.words })

        private val ARTICLES = mapOf(
            "es" to "el|la|los|las|un|una", "fr" to "le|la|les|un|une", "de" to "der|die|das|ein|eine",
            "it" to "il|lo|la|i|gli|le|un|una", "pt" to "o|a|os|as|um|uma", "en" to "the|to|a|an",
            "nl" to "de|het|een", "sv" to "en|ett", "el" to "ο|η|το|οι|τα|ένας|μια|μία|ένα",
        )

        /** n parts as even as can be, in order. */
        fun <T> even(list: List<T>, n: Int): List<List<T>> {
            if (n <= 0 || list.isEmpty()) return emptyList()
            val k = n.coerceAtMost(list.size)
            val base = list.size / k
            val extra = list.size % k
            var at = 0
            return (0 until k).map { i -> val len = base + if (i < extra) 1 else 0; list.subList(at, at + len).also { at += len } }
        }
    }
}

/** A word and the sentences it is met in, each with the form the word takes there (#61). */
class InUse(val word: Word, val lines: List<Pair<Line, String>>)
