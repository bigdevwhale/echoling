package app.echoling.ui.lesson

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.echoling.domain.Glyph
import app.echoling.domain.NewGlyph
import app.echoling.domain.Strokes
import app.echoling.domain.Verdict
import app.echoling.domain.Write
import app.echoling.domain.tr
import app.echoling.speech.Voice
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Still
import app.echoling.ui.kit.T
import app.echoling.ui.kit.card
import app.echoling.ui.kit.tinted
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private typealias Pt = Pair<Float, Float>

/** The square a letter is written in: a cross and diagonals, faint, like a copybook cell. */
private fun DrawScope.cell() {
    val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 10f))
    val c = C.frame
    val w = size.width
    drawLine(c, Offset(w / 2, 0f), Offset(w / 2, w), 2f, pathEffect = dash)
    drawLine(c, Offset(0f, w / 2), Offset(w, w / 2), 2f, pathEffect = dash)
    drawLine(c.copy(alpha = 0.5f), Offset(0f, 0f), Offset(w, w), 1.5f, pathEffect = dash)
    drawLine(c.copy(alpha = 0.5f), Offset(w, 0f), Offset(0f, w), 1.5f, pathEffect = dash)
}

/** A stroke as a brush line; [part] < 1 draws only its beginning (the stroke-order demo). */
private fun DrawScope.stroke(p: List<Pt>, color: Color, width: Float, part: Float = 1f) {
    if (p.isEmpty()) return
    val w = size.width
    val pts = if (part >= 1f) p else {
        val n = (p.size - 1) * part
        val k = n.toInt()
        val t = n - k
        p.take(k + 1) + listOfNotNull(p.getOrNull(k + 1)?.let { b -> (p[k].first + (b.first - p[k].first) * t) to (p[k].second + (b.second - p[k].second) * t) })
    }
    val path = Path().apply {
        moveTo(pts[0].first * w, pts[0].second * w)
        if (pts.size == 1) lineTo(pts[0].first * w + 0.5f, pts[0].second * w)
        else if (pts.size == 2) lineTo(pts[1].first * w, pts[1].second * w)
        else {
            // through the midpoints, each point a control: a soft brush line instead of a polyline
            for (i in 1 until pts.size - 1) {
                val mx = (pts[i].first + pts[i + 1].first) / 2 * w
                val my = (pts[i].second + pts[i + 1].second) / 2 * w
                quadraticTo(pts[i].first * w, pts[i].second * w, mx, my)
            }
            lineTo(pts.last().first * w, pts.last().second * w)
        }
    }
    drawPath(path, color, style = Stroke(width, cap = StrokeCap.Round, join = StrokeJoin.Round))
}

private fun DrawScope.startDot(p: List<Pt>, color: Color) {
    p.firstOrNull()?.let { drawCircle(color, size.width * 0.028f, Offset(it.first * size.width, it.second * size.width)) }
}

/** The letter drawing itself, stroke by stroke, again and again. */
@Composable
fun GlyphDemo(g: Glyph, modifier: Modifier, loop: Boolean = true) {
    val strokes = remember(g) { g.strokes }
    val a = remember(g) { Animatable(if (Still.on) strokes.size.toFloat() else 0f) }
    LaunchedEffect(g, loop) {
        if (Still.on) return@LaunchedEffect
        do {
            a.snapTo(0f)
            a.animateTo(strokes.size.toFloat(), tween(650 * strokes.size, easing = LinearEasing))
            delay(1400)
        } while (loop)
    }
    Canvas(modifier.aspectRatio(1f)) {
        cell()
        val bw = size.width * 0.064f
        strokes.forEach { stroke(it, C.paper3, bw) }
        val v = a.value
        strokes.forEachIndexed { i, s -> if (i < v) stroke(s, C.ink, bw, (v - i).coerceAtMost(1f)) }
        strokes.getOrNull(v.toInt())?.let { if (v < strokes.size) startDot(it, C.wrong) }
    }
}

/** A new letter: how it is written, how it sounds, what it means. */
@Composable
internal fun NewGlyphView(t: NewGlyph, tts: String, step: Step) {
    step.info = true
    LaunchedEffect(t) { t.say?.let { Voice.say(it, tts) } }
    Prompt(tr("Новый знак", "New character"))
    t.from?.let { wd ->
        Text(tr("Он есть в слове ", "It is in the word ") + "${wd.w} – ${wd.mean(app.echoling.domain.base()).firstOrNull().orEmpty()}",
            style = T.small, modifier = Modifier.padding(bottom = 10.dp))
    }
    Column(Modifier.fillMaxWidth().card(20.dp).padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        GlyphDemo(t.glyph, Modifier.size(190.dp))
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(t.glyph.reading, style = T.big.copy(fontSize = 26.sp))
            if (t.say != null) { Spacer(Modifier.width(10.dp)); SayButton(t.c, tts, 40.dp) }
        }
        if (t.say != null) NoVoice(tts)
        if (t.glyph.meaning.isNotEmpty()) Text(t.glyph.meaning, style = T.body, textAlign = TextAlign.Center)
        if (t.glyph.on.isNotEmpty() || t.glyph.kun.isNotEmpty()) Text(
            listOfNotNull(t.glyph.on.takeIf { it.isNotEmpty() }?.let { tr("он: ", "on: ") + it }, t.glyph.kun.takeIf { it.isNotEmpty() }?.let { tr("кун: ", "kun: ") + it }).joinToString("   "),
            style = T.small, modifier = Modifier.padding(top = 4.dp),
        )
        Text(tr("Черт: ${t.glyph.s.size}", "Strokes: ${t.glyph.s.size}"), style = T.tiny, modifier = Modifier.padding(top = 2.dp))
        for (e in t.glyph.ex) Row(
            Modifier.fillMaxWidth().padding(top = 8.dp).tinted(C.moss, 12.dp).clickable { Voice.say(e.w, tts) }.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Ic.SPEAKER, C.moss, 16.dp)
            Spacer(Modifier.width(8.dp))
            Text(e.w, style = T.uiM)
            Spacer(Modifier.width(8.dp))
            Text(listOf(e.r, e.t[app.echoling.domain.base()].orEmpty()).filter { it.isNotEmpty() }.joinToString(" · "), style = T.small)
        }
    }
}

/**
 * Writing by hand. Each finger stroke is held up against the next stroke of the letter: right – it is inked in;
 * wrong – it flashes and is wiped. After two misses on a stroke its line shows faintly; after three it is drawn for you.
 */
@Composable
internal fun WriteView(t: Write, tts: String, step: Step, locked: Boolean) {
    val strokes = remember(t) { t.glyph.strokes }
    var done by remember(t) { mutableIntStateOf(0) }
    var misses by remember(t) { mutableIntStateOf(0) }
    var missHere by remember(t) { mutableIntStateOf(0) }
    val live = remember(t) { mutableStateListOf<Pt>() }
    var flash by remember(t) { mutableStateOf<List<Pt>>(emptyList()) }
    val demo = remember(t) { Animatable(if (t.trace && !Still.on) 0f else -1f) }
    val scope = rememberCoroutineScope()
    fun play() = scope.launch { demo.snapTo(0f); demo.animateTo(strokes.size.toFloat(), tween(600 * strokes.size, easing = LinearEasing)); demo.snapTo(-1f) }
    LaunchedEffect(t) { if (t.trace && !Still.on) { delay(300); play() } }
    LaunchedEffect(flash) { if (flash.isNotEmpty()) { delay(450); flash = emptyList() } }

    fun accept(missed: Boolean) {
        if (missed) misses++
        done++
        missHere = 0
        if (done == strokes.size) {
            val v = when { misses == 0 -> Verdict.RIGHT; misses <= strokes.size / 2 + 2 -> Verdict.ACCENTS; else -> Verdict.WRONG }
            step.auto = v to t.c
        }
    }

    Prompt(if (t.trace) tr("Обведи по чертам", "Trace it stroke by stroke") else tr("Напиши по памяти", "Write it from memory"))
    Text(t.cue, style = T.h3, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp))
    Canvas(
        Modifier.fillMaxWidth().aspectRatio(1f).card(20.dp).padding(10.dp).pointerInput(t) {
            awaitEachGesture {
                val down = awaitFirstDown()
                down.consume()
                if (locked || done >= strokes.size || demo.value >= 0f) return@awaitEachGesture
                val w = size.width.toFloat()
                live.clear()
                live += down.position.x / w to down.position.y / w
                while (true) {
                    val ev = awaitPointerEvent()
                    val ch = ev.changes.firstOrNull() ?: break
                    if (!ch.pressed) break
                    live += ch.position.x / w to ch.position.y / w
                    ch.consume()
                }
                val drawn = live.toList()
                live.clear()
                val target = strokes[done]
                if (Strokes.matches(drawn, target)) accept(missed = missHere > 0)
                else {
                    flash = drawn
                    missHere++
                    if (missHere >= 3) accept(missed = true)
                }
            }
        },
    ) {
        cell()
        val bw = size.width * 0.064f
        if (t.trace) strokes.forEach { stroke(it, C.paper3, bw) }
        strokes.take(done).forEach { stroke(it, C.ink, bw) }
        val d = demo.value
        if (d >= 0f) strokes.forEachIndexed { i, s -> if (i < d) stroke(s, C.moss, bw, (d - i).coerceAtMost(1f)) }
        else if (done < strokes.size) {
            val next = strokes[done]
            if (missHere >= 2 || (t.trace && missHere >= 1)) stroke(next, C.moss.copy(alpha = 0.35f), bw)
            if (t.trace || missHere >= 1) startDot(next, C.moss)
        }
        if (flash.isNotEmpty()) stroke(flash, C.wrong.copy(alpha = 0.7f), bw * 0.8f)
        if (live.isNotEmpty()) stroke(live.toList(), C.moss, bw * 0.8f)
    }
    Row(Modifier.fillMaxWidth().padding(top = 10.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(tr("черта ${(done + 1).coerceAtMost(strokes.size)} из ${strokes.size}", "stroke ${(done + 1).coerceAtMost(strokes.size)} of ${strokes.size}"), style = T.small)
        if (!locked && done < strokes.size) Text(
            tr("Показать порядок", "Show the order"), style = T.uiM.copy(color = C.moss, fontWeight = FontWeight.Bold),
            modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable { misses++; play() }.padding(horizontal = 10.dp, vertical = 6.dp),
        )
    }
}
