package app.echoling.domain

/**
 * Why a typed or built answer is wrong, in a line: the words lined up against the closest right answer,
 * then the difference named – order, a missing or extra word, the wrong article, another form of the word, a slip in letters.
 * Empty when the answer is too far off to say anything useful (the right answer is shown anyway).
 */
object Explain {
    private val ARTICLES = mapOf(
        "es" to setOf("el", "la", "los", "las", "un", "una", "unos", "unas", "lo"),
        "fr" to setOf("le", "la", "les", "l'", "un", "une", "des", "du", "de", "d'"),
        "de" to setOf("der", "die", "das", "den", "dem", "des", "ein", "eine", "einen", "einem", "einer", "eines"),
        "it" to setOf("il", "lo", "la", "i", "gli", "le", "l'", "un", "uno", "una", "un'"),
        "pt" to setOf("o", "a", "os", "as", "um", "uma", "uns", "umas"),
        "nl" to setOf("de", "het", "een"),
        "sv" to setOf("en", "ett"),
        "el" to setOf("ο", "η", "το", "οι", "τα", "τον", "την", "του", "της", "των", "τους", "τις", "ένας", "μια", "μία", "ένα", "έναν"),
        "en" to setOf("the", "a", "an"),
    )

    private sealed interface Op
    private data class Miss(val w: String) : Op
    private data class Extra(val w: String) : Op
    private data class Swap(val was: String, val want: String) : Op

    /** [lang]: the language the answer is written in. */
    fun why(answer: String, right: List<String>, lang: String, spaces: Boolean): String {
        if (answer.isBlank() || right.isEmpty()) return ""
        val r = right.minBy { Check.distance(Check.norm(answer, spaces), Check.norm(it, spaces)) }
        return if (spaces) words(answer, r, lang) else chars(answer, r)
    }

    private fun toks(s: String) = Check.words(s.replace("’", "'")).map { Check.norm(it) }.filter { it.isNotEmpty() }

    private fun words(answer: String, right: String, lang: String): String {
        val a = toks(answer)
        val b = toks(right)
        if (a.isEmpty() || b.isEmpty()) return ""
        if (a.size == b.size && a.map(Check::bare).sorted() == b.map(Check::bare).sorted()) return tr("Слова верные, но порядок другой.", "The words are right, the order isn't.")
        val ops = diff(a, b)
        if (ops.isEmpty() || ops.size > 2) return ""
        return ops.joinToString(" ") { say(it, lang) }.trim()
    }

    private fun say(op: Op, lang: String): String {
        val arts = ARTICLES[lang].orEmpty()
        return when (op) {
            is Miss -> if (op.w in arts) tr("Пропущен артикль «${op.w}».", "The article «${op.w}» is missing.") else tr("Пропущено слово «${op.w}».", "The word «${op.w}» is missing.")
            is Extra -> if (op.w in arts) tr("Здесь не нужен артикль «${op.w}».", "No article «${op.w}» here.") else tr("Лишнее слово «${op.w}».", "The word «${op.w}» isn't needed.")
            is Swap -> {
                val u = op.was
                val x = op.want
                val bu = Check.bare(u)
                val bx = Check.bare(x)
                val stem = bu.commonPrefixWith(bx).length
                when {
                    u in arts && x in arts -> tr("Не тот артикль: нужно «$x», а не «$u».", "Wrong article: «$x», not «$u».") + when (lang) {
                        "de" -> tr(" Артикль зависит от рода слова и падежа.", " The article follows the noun's gender and case.")
                        "en" -> ""
                        else -> tr(" Артикль зависит от рода и числа слова.", " The article follows the noun's gender and number.")
                    }
                    stem >= 3 && stem * 2 >= minOf(bu.length, bx.length) && Check.distance(bu, bx) > 1 ->
                        tr("Другая форма слова: нужно «$x», а не «$u». Проверь окончание.", "Another form of the word: «$x», not «$u». Check the ending.")
                    bx.length >= 3 && Check.distance(bu, bx) <= maxOf(1, bx.length / 4) -> tr("Ошибка в буквах: «$x», а не «$u».", "A slip in the letters: «$x», not «$u».")
                    else -> tr("Вместо «$u» здесь нужно «$x».", "«$x» goes here, not «$u».")
                }
            }
        }
    }

    /** Word-level alignment (longest common run on accent-free words), a removal next to an insertion read as one swap. */
    private fun diff(a: List<String>, b: List<String>): List<Op> {
        val ka = a.map(Check::bare)
        val kb = b.map(Check::bare)
        val l = Array(a.size + 1) { IntArray(b.size + 1) }
        for (i in a.indices.reversed()) for (j in b.indices.reversed())
            l[i][j] = if (ka[i] == kb[j]) l[i + 1][j + 1] + 1 else maxOf(l[i + 1][j], l[i][j + 1])
        // runs of differences between matched words; in a run, removed and added words pair up as swaps
        val out = mutableListOf<Op>()
        val ex = mutableListOf<String>()
        val ms = mutableListOf<String>()
        fun flush() {
            val n = minOf(ex.size, ms.size)
            for (q in 0 until n) out += Swap(ex[q], ms[q])
            ex.drop(n).forEach { out += Extra(it) }
            ms.drop(n).forEach { out += Miss(it) }
            ex.clear(); ms.clear()
        }
        var i = 0
        var j = 0
        while (i < a.size || j < b.size) when {
            i < a.size && j < b.size && ka[i] == kb[j] -> { flush(); i++; j++ }
            j < b.size && (i == a.size || l[i][j + 1] >= l[i + 1][j]) -> ms += b[j++]
            else -> ex += a[i++]
        }
        flush()
        return out
    }

    /** Languages without spaces: the same characters in another order, or what is missing / extra. */
    private fun chars(answer: String, right: String): String {
        val a = Check.norm(answer, false)
        val b = Check.norm(right, false)
        if (a.isEmpty()) return ""
        if (a.length == b.length && a.toList().sorted() == b.toList().sorted()) return tr("Знаки верные, но порядок другой.", "The characters are right, the order isn't.")
        val miss = b.toMutableList().apply { a.forEach { remove(it) } }.joinToString("")
        val extra = a.toMutableList().apply { b.forEach { remove(it) } }.joinToString("")
        return when {
            miss.isNotEmpty() && extra.isEmpty() && miss.length <= 3 -> tr("Не хватает: $miss", "Missing: $miss")
            extra.isNotEmpty() && miss.isEmpty() && extra.length <= 3 -> tr("Лишнее: $extra", "Not needed: $extra")
            miss.length in 1..2 && extra.length in 1..2 -> tr("Вместо $extra нужно $miss", "$miss, not $extra")
            else -> ""
        }
    }
}
