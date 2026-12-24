package app.echoling.domain

import kotlinx.serialization.Serializable
import kotlin.math.hypot

/** An example word for a letter, from the course. */
@Serializable
data class GlyphEx(val w: String, val r: String = "", val t: Map<String, String> = emptyMap())

/**
 * One letter of a writing system: kana, kanji, hanzi, a hangul letter or syllable, an Arabic letter, a Devanagari letter or sign.
 * [s]: strokes in writing order, each a centre line of x, y pairs in a 0..100 box (tools/build_script.py).
 */
@Serializable
data class Glyph(
    val r: Map<String, String> = emptyMap(), val m: Map<String, String> = emptyMap(), val on: String = "", val kun: String = "",
    val ex: List<GlyphEx> = emptyList(), val s: List<List<Int>> = emptyList(),
) {
    val reading get() = r[base()] ?: r["en"].orEmpty()
    val meaning get() = m[base()] ?: m["en"].orEmpty()
    /** Kanji and hanzi are asked by meaning; kana and hangul by sound. */
    val bySense get() = meaning.isNotEmpty()
    /** Strokes as points in 0..1. */
    val strokes: List<List<Pair<Float, Float>>> get() = s.map { st -> (st.indices step 2).map { st[it] / 100f to st[it + 1] / 100f } }
}

@Serializable
data class GlyphGroup(val id: String, val title: Map<String, String> = emptyMap(), val c: List<String> = emptyList()) {
    val name get() = title.inBase()
    /** The family a group belongs to (hira, kata, kanji, hanzi, jamo, syl): wrong choices come from the same family. */
    val family get() = id.substringBefore('_')
}

@Serializable
data class ScriptData(val groups: List<GlyphGroup> = emptyList(), val glyphs: Map<String, Glyph> = emptyMap()) {
    val family: Map<String, String> by lazy { groups.flatMap { g -> g.c.map { it to g.family } }.toMap() }
    val all: List<String> by lazy { groups.flatMap { it.c } }
}

/** The writing trainer («Прописи») for the languages with their own letters. */
object Scripts {
    val LANGS = setOf("ja", "zh", "ko", "ar", "hi", "el", "he", "th")
    private val cache = mutableMapOf<String, ScriptData?>()

    fun of(ctx: android.content.Context, lang: String): ScriptData? = if (lang !in LANGS) null else cache.getOrPut(lang) {
        runCatching { Course.JSON.decodeFromString<ScriptData>(ctx.assets.open("script/$lang.json").bufferedReader().readText()) }.getOrNull()
    }
    /** Already loaded (the lesson maker has no context). */
    fun cached(lang: String) = cache[lang]
    fun put(lang: String, d: ScriptData) { cache[lang] = d }

    fun key(lang: String, c: String) = "$lang|c|$c"
    /** Met in a lesson. */
    fun met(w: World, lang: String, c: String) = w.cards.containsKey(key(lang, c))
    /** Recalled at least twice: the transcription under it may go. */
    fun known(w: World, lang: String, c: String) = (w.cards[key(lang, c)]?.n ?: 0) >= 2
    fun count(w: World, lang: String) = w.cards.keys.count { it.startsWith("$lang|c|") }
    fun countAll(w: World) = w.cards.keys.count { it.contains("|c|") }

    /** The first group with letters not met yet. */
    fun next(w: World, lang: String, d: ScriptData) = d.groups.firstOrNull { g -> g.c.any { !met(w, lang, it) } }

    private const val JAMO_I = "ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ"
    private const val JAMO_V = "ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ"
    private val JAMO_F = listOf("", "ㄱ", "ㄲ", "ㄱㅅ", "ㄴ", "ㄴㅈ", "ㄴㅎ", "ㄷ", "ㄹ", "ㄹㄱ", "ㄹㅁ", "ㄹㅂ", "ㄹㅅ", "ㄹㅌ", "ㄹㅍ", "ㄹㅎ", "ㅁ", "ㅂ", "ㅂㅅ", "ㅅ", "ㅆ", "ㅇ", "ㅈ", "ㅊ", "ㅋ", "ㅌ", "ㅍ", "ㅎ")

    /** The letters of [text] the trainer teaches: hangul is read by its letters, so a syllable counts as its jamo. */
    fun letters(lang: String, text: String, d: ScriptData): List<String> = plain(lang, text).flatMap { ch ->
        val n = ch.code - 0xAC00
        if (lang == "ko" && n in 0 until 11172) listOf(JAMO_I[n / 588].toString(), JAMO_V[(n % 588) / 28].toString()) + JAMO_F[n % 28].map { it.toString() }
        else listOf(ch.toString())
    }.filter { it in d.glyphs }.distinct()

    /** Greek is read without its accents and in small letters: ά is α, Α is α. */
    private fun plain(lang: String, text: String) =
        if (lang == "el") java.text.Normalizer.normalize(text.lowercase(), java.text.Normalizer.Form.NFD) else text

    /** Every letter of [text] is known, so it can be read without the transcription. */
    fun reads(w: World, lang: String, text: String): Boolean {
        val d = cached(lang) ?: return false
        val cs = letters(lang, text, d)
        return cs.isNotEmpty() && cs.all { known(w, lang, it) }
    }
}

/** Telling whether a finger's stroke is the one expected: the same path, begun at the same end. */
object Strokes {
    fun resample(p: List<Pair<Float, Float>>, n: Int = 12): List<Pair<Float, Float>> {
        if (p.size < 2) return List(n) { p.firstOrNull() ?: (0f to 0f) }
        val seg = (0 until p.size - 1).map { dist(p[it], p[it + 1]) }
        val total = seg.sum().takeIf { it > 0f } ?: return List(n) { p[0] }
        val out = ArrayList<Pair<Float, Float>>(n)
        out += p[0]
        var i = 0
        var acc = 0f
        for (k in 1 until n - 1) {
            val target = total * k / (n - 1)
            while (i < seg.size - 1 && acc + seg[i] < target) { acc += seg[i]; i++ }
            val t = if (seg[i] > 0f) (target - acc) / seg[i] else 0f
            out += (p[i].first + (p[i + 1].first - p[i].first) * t) to (p[i].second + (p[i + 1].second - p[i].second) * t)
        }
        out += p.last()
        return out
    }

    fun length(p: List<Pair<Float, Float>>) = (0 until p.size - 1).sumOf { dist(p[it], p[it + 1]).toDouble() }.toFloat()

    /** Close enough along its whole length, both ends near the right places. Points are in 0..1. */
    fun matches(user: List<Pair<Float, Float>>, target: List<Pair<Float, Float>>): Boolean {
        if (user.size < 2) return length(target) < 0.08f && dist(user.firstOrNull() ?: return false, target.first()) < 0.12f
        val a = resample(user)
        val b = resample(target)
        val avg = a.indices.map { dist(a[it], b[it]) }.average()
        val tol = if (length(target) < 0.15f) 0.10f else 0.13f
        return avg < tol && dist(a.first(), b.first()) < 0.18f && dist(a.last(), b.last()) < 0.18f
    }

    private fun dist(a: Pair<Float, Float>, b: Pair<Float, Float>) = hypot(a.first - b.first, a.second - b.second)
}
