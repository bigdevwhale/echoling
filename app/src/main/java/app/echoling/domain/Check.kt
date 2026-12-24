package app.echoling.domain

import java.text.Normalizer
import kotlin.math.max
import kotlin.math.min

/** How an answer compares to the right ones. */
enum class Verdict { RIGHT, ACCENTS, TYPO, WRONG }

/** Comparing typed, built and spoken answers: case, punctuation and spaces never count; accents and one slip are forgiven with a note. */
object Check {
    private val MARKS = Regex("[\\u0610-\\u061A\\u064B-\\u065F\\u0670\\u0640\\u0591-\\u05C7]")
    private val PUNCT = Regex("[\\p{P}\\p{S}&&[^'’-]]|[«»“”„\"]")

    /** Words of a sentence as tiles: split at spaces, outer punctuation off. */
    fun words(s: String): List<String> = s.split(Regex("\\s+")).map { it.trim(',', '.', '!', '?', '¿', '¡', ';', ':', '«', '»', '"', '“', '”', '„', '…', '。', '、', '？', '！', '؟', '،', '؛', '।') }.filter { it.isNotEmpty() }

    fun norm(s: String, spaces: Boolean = true): String {
        // Arabic short vowels and Hebrew points are optional in writing: never counted
        var t = MARKS.replace(s.lowercase(), "").replace('’', '\'').replace('ё', 'е')
        t = PUNCT.replace(t, " ")
        t = t.replace(Regex("\\s+"), " ").trim()
        return if (spaces) t else t.replace(" ", "")
    }

    /** Latin letters without their accents (é → e, ñ → n, ß → s, ά → α); kana voicing marks and Cyrillic й stay, they make other words. */
    fun bare(s: String): String = buildString {
        for (c in Normalizer.normalize(s, Normalizer.Form.NFC)) when {
            c == 'ß' -> append("ss")
            c.code in 0xC0..0x24F || c.code in 0x1E00..0x1EFF -> append(Normalizer.normalize(c.toString(), Normalizer.Form.NFD)[0])
            c.code in 0x386..0x3CE -> append(Normalizer.normalize(c.toString(), Normalizer.Form.NFD)[0]) // Greek tonos
            else -> append(c)
        }
    }

    /** The best verdict against any of [right]; [typos] is how many slips are forgiven (0 for build tasks). */
    fun verdict(answer: String, right: List<String>, spaces: Boolean = true, typos: Int = 1): Pair<Verdict, String> {
        val a = norm(answer, spaces)
        if (a.isEmpty()) return Verdict.WRONG to right.firstOrNull().orEmpty()
        var best = Verdict.WRONG to right.firstOrNull().orEmpty()
        for (r in right) {
            val n = norm(r, spaces)
            if (a == n) return Verdict.RIGHT to r
            if (bare(a) == bare(n)) { best = Verdict.ACCENTS to r; continue }
            if (typos > 0 && best.first == Verdict.WRONG && n.length >= 4) {
                val allowed = if (n.length >= 12) typos + 1 else typos
                if (distance(bare(a), bare(n)) <= allowed) best = Verdict.TYPO to r
            }
        }
        return best
    }

    /** The same words in any order (#18): for a sentence built in the learner's own language, where the order isn't what is learnt. */
    fun sameWords(answer: String, right: String): Boolean {
        val a = norm(answer).split(' ').filter { it.isNotEmpty() }.map(::bare).sorted()
        return a.isNotEmpty() && a == norm(right).split(' ').filter { it.isNotEmpty() }.map(::bare).sorted()
    }

    /** Edit distance where swapping two neighbouring letters is one slip (optimal string alignment). */
    fun distance(a: String, b: String): Int {
        if (a == b) return 0
        val d = Array(a.length + 1) { IntArray(b.length + 1) }
        for (i in 0..a.length) d[i][0] = i
        for (j in 0..b.length) d[0][j] = j
        for (i in 1..a.length) for (j in 1..b.length) {
            val cost = if (a[i - 1] == b[j - 1]) 0 else 1
            d[i][j] = min(min(d[i - 1][j] + 1, d[i][j - 1] + 1), d[i - 1][j - 1] + cost)
            if (i > 1 && j > 1 && a[i - 1] == b[j - 2] && a[i - 2] == b[j - 1]) d[i][j] = min(d[i][j], d[i - 2][j - 2] + 1)
        }
        return d[a.length][b.length]
    }

    /**
     * Speech: which words of [expected] were heard among the recogniser's guesses; the share heard decides.
     * Returns the matched flags per expected word (for colouring) and whether it passes.
     */
    fun spoken(heard: List<String>, expected: String, spaces: Boolean): Pair<List<Boolean>, Boolean> {
        val exp = if (spaces) words(expected) else expected.filter { !it.isWhitespace() && !PUNCT.matches(it.toString()) }.map { it.toString() }
        var bestFlags = exp.map { false }
        for (h in heard) {
            val hn = bare(norm(h, spaces))
            val flags = if (spaces) {
                val hw = hn.split(' ').toMutableList()
                exp.map { w ->
                    val wn = bare(norm(w))
                    // a lone dash or other mark is not a word anyone can say
                    if (wn.none { it.isLetterOrDigit() }) return@map true
                    val i = hw.indexOfFirst { it == wn || (wn.length >= 5 && distance(it, wn) <= 1) }
                    if (i >= 0) { hw.removeAt(i); true } else false
                }
            } else {
                var rest = hn
                exp.map { ch -> val i = rest.indexOf(bare(norm(ch, false))); if (i >= 0) { rest = rest.removeRange(i, i + 1); true } else false }
            }
            if (flags.count { it } > bestFlags.count { it }) bestFlags = flags
        }
        val say = if (spaces) exp.indices.filter { bare(norm(exp[it])).any { c -> c.isLetterOrDigit() } } else exp.indices.toList()
        val share = if (say.isEmpty()) 0f else say.count { bestFlags[it] } / say.size.toFloat()
        return bestFlags to (share >= 0.75f || (say.size <= 2 && share >= 0.5f && heard.isNotEmpty()))
    }

    /** Similarity 0..1 of two strings, for picking near distractors. */
    fun near(a: String, b: String): Float {
        val l = max(a.length, b.length)
        return if (l == 0) 1f else 1f - distance(a, b) / l.toFloat()
    }
}
