package app.echoling.ui.stats

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.echoling.domain.Stats
import app.echoling.domain.tr
import app.echoling.ui.kit.C
import app.echoling.ui.kit.T

/** One hue, light to dark, for «how much»: the calendar's steps. The empty step is the paper. */
object Ramp {
    val steps: List<Color> get() = if (C.dark) listOf(Color(0xFF1E4C45), Color(0xFF2E7568), Color(0xFF4DB3A3), Color(0xFF9CDCD0))
    else listOf(Color(0xFFBFE3DB), Color(0xFF7FC8BA), Color(0xFF34998A), Color(0xFF1F6E62))

    /** Minutes against the day's goal: none, under half, under the goal, met, twice over. */
    fun of(min: Int, goal: Int): Color = when {
        min <= 0 -> C.paper3
        min * 2 < goal -> steps[0]
        min < goal -> steps[1]
        min < goal * 2 -> steps[2]
        else -> steps[3]
    }
}

private fun dayRu(d: Long) = Stats.date(d).let { "${it.dayOfMonth} ${Stats.month(d)}" }

/** The calendar: a column a week, a cell a day, darker for more minutes. Tap a day to read it. */
@Composable
fun Heatmap(s: Stats, weeks: Int, goal: Int, modifier: Modifier = Modifier, interactive: Boolean = true, labels: Boolean = true, legend: Boolean = true) {
    val data = remember(s, weeks) { s.heat(weeks) }
    val start = remember(s, weeks) { s.heatStart(weeks) }
    var picked by remember(s) { mutableStateOf<Long?>(null) }
    val ink = C.ink
    Column(modifier) {
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val left = if (labels) 24.dp else 0.dp
            val top = if (labels) 18.dp else 0.dp
            val cell = (maxWidth - left) / weeks
            Box(Modifier.fillMaxWidth().height(top + cell * 7)) {
                if (labels) {
                    // the month over the first week it begins in
                    var last = Stats.date(start).monthValue
                    for (k in 1 until weeks) {
                        val m = Stats.date(start + 7L * k).monthValue
                        if (m != last && k < weeks - 1) Text(Stats.month(start + 7L * k), style = T.tiny, modifier = Modifier.offset(x = left + cell * k))
                        last = m
                    }
                    listOf(0 to tr("пн", "M"), 2 to tr("ср", "W"), 4 to tr("пт", "F")).forEach { (i, n) ->
                        Text(n, style = T.tiny, modifier = Modifier.offset(y = top + cell * i + (cell - 15.dp) / 2))
                    }
                }
                Canvas(
                    Modifier.offset(x = left, y = top).width(cell * weeks).height(cell * 7).then(
                        if (interactive) Modifier.pointerInput(data) {
                            detectTapGestures { p ->
                                val c = size.width / weeks.toFloat()
                                val k = (p.x / c).toInt().coerceIn(0, weeks - 1)
                                val i = (p.y / c).toInt().coerceIn(0, 6)
                                picked = if (data[k][i] != null) start + 7L * k + i else null
                            }
                        } else Modifier,
                    ),
                ) {
                    val c = size.width / weeks
                    val gap = c * 0.16f
                    val side = c - gap
                    data.forEachIndexed { k, col ->
                        col.forEachIndexed { i, m ->
                            if (m == null) return@forEachIndexed
                            val day = start + 7L * k + i
                            val o = Offset(k * c + gap / 2, i * c + gap / 2)
                            drawRoundRect(Ramp.of(m, goal), o, Size(side, side), CornerRadius(side * 0.24f))
                            if (interactive && day == (picked ?: s.today)) drawRoundRect(ink, o, Size(side, side), CornerRadius(side * 0.24f), style = Stroke(1.5.dp.toPx()))
                        }
                    }
                }
            }
        }
        if (legend) Row(Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            val p = picked
            if (interactive) Text(
                if (p != null) "${dayRu(p)} · " + tr("${s.w.day(p).minutes} мин", "${s.w.day(p).minutes} min") else tr("Нажми на день", "Tap a day"),
                style = T.small, modifier = Modifier.weight(1f),
            ) else Spacer(Modifier.weight(1f))
            Text(tr("меньше", "less"), style = T.tiny)
            (listOf(C.paper3) + Ramp.steps).forEach { Box(Modifier.padding(horizontal = 2.dp).size(11.dp).clip(RoundedCornerShape(3.dp)).background(it)) }
            Text(tr("больше", "more"), style = T.tiny)
        }
    }
}

/** Columns for one series (minutes a week): rounded tops on a shared baseline, the picked one named. */
@Composable
fun Columns(values: List<Int>, labels: List<String>, modifier: Modifier = Modifier, color: Color = C.moss, unit: String = "", height: Dp = 140.dp, interactive: Boolean = true) {
    var picked by remember(values) { mutableStateOf(values.lastIndex) }
    val max = (values.maxOrNull() ?: 0).coerceAtLeast(1)
    val grid = C.edge
    val faded = color.copy(alpha = 0.45f)
    Column(modifier) {
        Text("${values.getOrNull(picked) ?: 0} $unit · ${labels.getOrNull(picked).orEmpty()}", style = T.uiM)
        Spacer(Modifier.height(8.dp))
        Canvas(
            Modifier.fillMaxWidth().height(height).then(
                if (interactive) Modifier.pointerInput(values) {
                    detectTapGestures { p -> picked = (p.x / (size.width / values.size.toFloat())).toInt().coerceIn(0, values.lastIndex) }
                } else Modifier,
            ),
        ) {
            val n = values.size
            val slot = size.width / n
            val bw = slot * 0.62f
            // recessive guides at the top value and half of it
            listOf(1f, 0.5f).forEach { f ->
                val y = size.height * (1 - f)
                drawLine(grid, Offset(0f, y), Offset(size.width, y), 1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
            }
            drawLine(grid, Offset(0f, size.height), Offset(size.width, size.height), 1.dp.toPx())
            values.forEachIndexed { i, v ->
                val h = (v / max.toFloat()) * (size.height - 4.dp.toPx())
                if (h <= 0f) return@forEachIndexed
                val x = i * slot + (slot - bw) / 2
                val r = minOf(4.dp.toPx(), bw / 2, h)
                val path = Path().apply {
                    // rounded at the data end, square on the baseline
                    moveTo(x, size.height)
                    lineTo(x, size.height - h + r)
                    quadraticTo(x, size.height - h, x + r, size.height - h)
                    lineTo(x + bw - r, size.height - h)
                    quadraticTo(x + bw, size.height - h, x + bw, size.height - h + r)
                    lineTo(x + bw, size.height)
                    close()
                }
                drawPath(path, if (i == picked) color else faded)
            }
        }
        // the first, middle and last labels: enough to place the bars in time
        Row(Modifier.fillMaxWidth().padding(top = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            listOfNotNull(labels.firstOrNull(), labels.getOrNull(labels.size / 2), labels.lastOrNull()).forEach { Text(it, style = T.tiny, maxLines = 1) }
        }
    }
}

/** A line for one growing number (words held): a 2 px line, a soft fill under it, its last value at the end. */
@Composable
fun Curve(values: List<Int>, modifier: Modifier = Modifier, color: Color = C.moss, height: Dp = 130.dp) {
    val max = (values.maxOrNull() ?: 0).coerceAtLeast(1)
    val min = (values.minOrNull() ?: 0)
    val lo = (min - (max - min) * 0.15f).coerceAtLeast(0f)
    val grid = C.edge
    val surface = C.card
    Canvas(modifier.fillMaxWidth().height(height)) {
        val pad = 8.dp.toPx()
        fun pt(i: Int) = Offset(pad + (size.width - 2 * pad) * i / (values.size - 1).coerceAtLeast(1),
            size.height - pad - (size.height - 2 * pad) * ((values[i] - lo) / (max - lo).coerceAtLeast(1f)))
        drawLine(grid, Offset(0f, size.height - pad), Offset(size.width, size.height - pad), 1.dp.toPx())
        if (values.size < 2) return@Canvas
        val line = Path().apply { moveTo(pt(0).x, pt(0).y); for (i in 1 until values.size) lineTo(pt(i).x, pt(i).y) }
        val fill = Path().apply { addPath(line); lineTo(pt(values.lastIndex).x, size.height - pad); lineTo(pt(0).x, size.height - pad); close() }
        drawPath(fill, Brush.verticalGradient(listOf(color.copy(alpha = 0.22f), color.copy(alpha = 0f))))
        drawPath(line, color, style = Stroke(2.dp.toPx(), cap = StrokeCap.Round))
        val e = pt(values.lastIndex)
        drawCircle(surface, 6.dp.toPx(), e)
        drawCircle(color, 4.dp.toPx(), e)
    }
}

/** A row per skill: its name, a bar against the largest, the number. One hue: the label carries identity. */
@Composable
fun SkillBars(items: List<Pair<String, Int>>, modifier: Modifier = Modifier, color: Color = C.moss) {
    val max = (items.maxOfOrNull { it.second } ?: 0).coerceAtLeast(1)
    Column(modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        for ((name, v) in items) Row(verticalAlignment = Alignment.CenterVertically) {
            Text(name, style = T.small.copy(color = C.ink), modifier = Modifier.width(110.dp), maxLines = 1)
            Box(Modifier.weight(1f).height(12.dp).clip(RoundedCornerShape(6.dp)).background(C.paper3)) {
                Box(Modifier.fillMaxWidth(v / max.toFloat()).height(12.dp).clip(RoundedCornerShape(6.dp)).background(color))
            }
            Text("$v", style = T.uiM, textAlign = TextAlign.End, modifier = Modifier.width(56.dp))
        }
    }
}

/** Parts of a whole on one bar, 2 px of surface between them, with a legend that names and counts each. */
@Composable
fun PartsBar(parts: List<Triple<String, Int, Color>>, modifier: Modifier = Modifier) {
    val total = parts.sumOf { it.second }.coerceAtLeast(1)
    val surface = C.card
    Column(modifier) {
        Canvas(Modifier.fillMaxWidth().height(18.dp)) {
            val gap = 2.dp.toPx()
            var x = 0f
            val shown = parts.filter { it.second > 0 }
            if (shown.isEmpty()) drawRoundRect(C.paper3, size = size, cornerRadius = CornerRadius(size.height / 2))
            shown.forEachIndexed { i, (_, v, c) ->
                val wdt = size.width * v / total
                drawRoundRect(c, Offset(x, 0f), Size(wdt, size.height), CornerRadius(size.height / 2))
                x += wdt
                if (i < shown.lastIndex) drawRect(surface, Offset(x - gap / 2, 0f), Size(gap, size.height))
            }
        }
        Row(Modifier.fillMaxWidth().padding(top = 10.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            for ((name, v, c) in parts) Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(10.dp).clip(RoundedCornerShape(3.dp)).background(c))
                Spacer(Modifier.width(6.dp))
                Text("$name ", style = T.tiny)
                Text("$v", style = T.uiM)
            }
        }
    }
}

/** A ring for one share of a whole (badges, a level). */
@Composable
fun Ring(f: Float, modifier: Modifier, color: Color = C.moss, track: Color = C.paper3, width: Dp = 8.dp) {
    Canvas(modifier) {
        val sw = width.toPx()
        val o = Offset(sw / 2, sw / 2)
        val sz = Size(size.width - sw, size.height - sw)
        drawArc(track, 0f, 360f, false, o, sz, style = Stroke(sw))
        if (f > 0f) drawArc(color, -90f, 360f * f.coerceIn(0f, 1f), false, o, sz, style = Stroke(sw, cap = StrokeCap.Round))
    }
}
