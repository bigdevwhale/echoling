package app.echoling.ui.kit

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp

// ——— surfaces ———

/** A white card with a light border and a thicker edge under it, as if it stood a little above the page. */
fun Modifier.card(corner: Dp = 16.dp, fill: Color = Color.Unspecified): Modifier {
    val r = minOf(corner, 18.dp)
    val shape = RoundedCornerShape(r)
    return this
        .drawBehind { drawRoundRect(C.frame, Offset(0f, 3.dp.toPx()), size, CornerRadius(r.toPx())) }
        .clip(shape)
        .background(if (fill == Color.Unspecified) C.card else fill)
        .border(2.dp, C.frame, shape)
}

/** A card washed with a colour, its border and edge in a deeper shade of it. */
fun Modifier.tinted(tint: Color, corner: Dp = 18.dp): Modifier {
    val r = minOf(corner, 18.dp)
    val shape = RoundedCornerShape(r)
    val line = androidx.compose.ui.graphics.lerp(C.frame, tint, .45f)
    return this
        .drawBehind { drawRoundRect(line, Offset(0f, 3.dp.toPx()), size, CornerRadius(r.toPx())) }
        .clip(shape)
        .background(C.card)
        .background(tint.copy(alpha = if (C.dark) 0.20f else 0.13f))
        .border(2.dp, line, shape)
}

/** A choice to tap: a card standing on an edge of its own border colour. [line] colours both the border and the edge. */
fun Modifier.choice(fill: Color, line: Color, corner: Dp = 14.dp): Modifier {
    val shape = RoundedCornerShape(corner)
    return this
        .drawBehind { drawRoundRect(line, Offset(0f, 3.dp.toPx()), size, CornerRadius(corner.toPx())) }
        .clip(shape)
        .background(fill)
        .border(2.dp, line, shape)
}

/** A flat well: for lists and fields inside cards. */
fun Modifier.paper(corner: Dp = 12.dp) = this
    .clip(RoundedCornerShape(minOf(corner, 14.dp)))
    .background(C.paper2)

// ——— buttons ———

/** A button that stands on its own darker edge; pressing pushes it down onto the edge. */
@Composable
private fun Chunky(modifier: Modifier, face: Color, lipColor: Color, line: Color?, enabled: Boolean, minH: Dp, onClick: () -> Unit, content: @Composable () -> Unit) {
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val lip = 4.dp
    val down = if (pressed && enabled) lip - 1.dp else 0.dp
    val shape = RoundedCornerShape(14.dp)
    Box(
        modifier
            .alpha(if (enabled) 1f else 0.45f)
            .clip(shape)
            .background(lipColor)
            .clickable(src, null, enabled = enabled, onClick = onClick)
            .padding(top = down, bottom = lip - down),
        contentAlignment = Alignment.Center,
    ) {
        Box(Modifier.matchParentSize().clip(shape).background(face).then(if (line != null) Modifier.border(2.dp, line, shape) else Modifier))
        Box(Modifier.heightIn(min = minH).padding(horizontal = 18.dp, vertical = 10.dp), contentAlignment = Alignment.Center) { content() }
    }
}

@Composable
fun Btn(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, color: Color = C.moss, onClick: () -> Unit) {
    Chunky(modifier, color, androidx.compose.ui.graphics.lerp(color, Color.Black, .22f), null, enabled, 46.dp, { Sfx.play("button", 0.5f); onClick() }) {
        Text(text, style = T.btn.copy(color = if (color.luminance() > 0.5f) Color(0xFF2E2922) else C.white), textAlign = TextAlign.Center)
    }
}

@Composable
fun Ghost(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, color: Color = C.ink, onClick: () -> Unit) {
    Chunky(modifier, C.card, C.frame, C.frame, enabled, 42.dp, { Sfx.play("button", 0.5f); onClick() }) {
        Text(text, style = T.btn.copy(color = if (color == C.ink) C.ink2 else color), textAlign = TextAlign.Center)
    }
}

/** A round icon button on a paper disc, for over pictures. */
@Composable
fun Round(ic: Ic, modifier: Modifier = Modifier, size: Dp = 46.dp, badge: Boolean = false, onClick: () -> Unit) {
    Box(modifier.size(size)) {
        Box(Modifier.size(size).card(size / 2).clickable(onClick = onClick), contentAlignment = Alignment.Center) {
            Icon(ic, C.ink, size * (if (ic.painted != null) 0.46f else 0.48f))
        }
        if (badge) Dot(Modifier.align(Alignment.TopEnd))
    }
}

@Composable
fun Dot(modifier: Modifier = Modifier) {
    Box(modifier.size(12.dp).clip(CircleShape).background(C.rose).border(1.5.dp, C.white, CircleShape))
}

/** An icon over a word, for the garden's bottom row. */
@Composable
fun Tool(ic: Ic, text: String, modifier: Modifier = Modifier, badge: Boolean = false, onClick: () -> Unit) {
    Column(
        modifier.clip(RoundedCornerShape(14.dp)).clickable(onClick = onClick).padding(vertical = 4.dp, horizontal = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box {
            Box(Modifier.size(50.dp).card(25.dp), contentAlignment = Alignment.Center) { Icon(ic, C.ink, 24.dp) }
            if (badge) Dot(Modifier.align(Alignment.TopEnd))
        }
        Spacer(Modifier.height(3.dp))
        Text(text, style = T.tiny.copy(color = C.ink), textAlign = TextAlign.Center, maxLines = 1,
            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(C.paper.copy(alpha = 0.8f)).padding(horizontal = 5.dp, vertical = 1.dp))
    }
}

@Composable
fun Link(text: String, modifier: Modifier = Modifier, color: Color = C.moss, onClick: () -> Unit) {
    Text(text, style = T.small.copy(color = color), modifier = modifier.clip(RoundedCornerShape(8.dp)).clickable(onClick = onClick).padding(horizontal = 10.dp, vertical = 10.dp))
}

/** A word to pick, lit when chosen. */
@Composable
fun Chip(text: String, on: Boolean, modifier: Modifier = Modifier, tint: Color = C.moss, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 36.dp).clip(RoundedCornerShape(18.dp)).background(if (on) tint.copy(alpha = 0.22f) else C.paper2)
            .border(if (on) 1.5.dp else 1.dp, if (on) tint else C.edge, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick).padding(horizontal = 13.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = T.small.copy(color = C.ink), maxLines = 1) }
}

@Composable
fun TopBar(title: String = "", sub: String = "", right: @Composable () -> Unit = {}, plate: Boolean = false, onBack: () -> Unit) {
    Row(Modifier.fillMaxWidth().heightIn(min = 56.dp), verticalAlignment = Alignment.CenterVertically) {
        Round(Ic.BACK, size = 42.dp, onClick = onBack)
        Spacer(Modifier.width(12.dp))
        // over a painted scene the title sits on a paper plate, so it reads on any picture
        val box = if (plate) Modifier.clip(RoundedCornerShape(16.dp)).background(C.paper.copy(alpha = 0.92f)).border(1.dp, C.edge, RoundedCornerShape(16.dp)).padding(horizontal = 14.dp, vertical = 6.dp) else Modifier
        Column(if (plate) Modifier.weight(1f, fill = false).then(box) else Modifier.weight(1f)) {
            if (title.isNotEmpty()) Text(title, style = T.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (sub.isNotEmpty()) Text(sub, style = T.small, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        right()
    }
}

/** A page from below over a dim scrim. Back or a tap on the scrim closes it. */
@Composable
fun BoxScope.Sheet(
    open: Boolean, onClose: () -> Unit, scroll: Boolean = false,
    /** Kept under the scrolling content, always in sight: the sheet's main button. */
    footer: (@Composable ColumnScope.() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (open) BackHandler(onBack = onClose)
    AnimatedVisibility(open, enter = fadeIn(), exit = fadeOut()) {
        Box(Modifier.fillMaxSize().background(C.scrim).clickable(remember { MutableInteractionSource() }, null, onClick = onClose))
    }
    AnimatedVisibility(open, modifier = Modifier.align(Alignment.BottomCenter), enter = slideInVertically { it }, exit = slideOutVertically { it }) {
        Column(
            Modifier
                .fillMaxWidth()
                .imePadding()
                .clip(RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                .background(C.paper)
                .border(1.dp, C.edge, RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                .clickable(remember { MutableInteractionSource() }, null) {}
                .navigationBarsPadding(),
        ) {
            Column(
                Modifier
                    .then(if (footer != null) Modifier.weight(1f, fill = false) else Modifier)
                    .then(if (scroll) Modifier.verticalScroll(rememberScrollState()) else Modifier)
                    .padding(start = 20.dp, end = 20.dp, top = 10.dp, bottom = if (footer != null) 8.dp else 16.dp),
            ) {
                Box(Modifier.align(Alignment.CenterHorizontally).width(42.dp).height(4.dp).clip(CircleShape).background(C.edge))
                Spacer(Modifier.height(12.dp))
                content()
            }
            if (footer != null) Column(Modifier.padding(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 16.dp)) { footer() }
        }
    }
}

@Composable
fun Field(
    value: String, onChange: (String) -> Unit, hint: String, modifier: Modifier = Modifier, style: TextStyle = T.body,
    single: Boolean = true, lines: Int = 6, done: ImeAction = ImeAction.Done, autoFocus: Boolean = false,
    /** The language typed in («tr», «ja»…): the keyboard is asked for its layout, and does not «correct» the words. */
    lang: String? = null, onDone: () -> Unit = {},
) {
    val focus = remember { androidx.compose.ui.focus.FocusRequester() }
    if (autoFocus) androidx.compose.runtime.LaunchedEffect(Unit) { runCatching { focus.requestFocus() } }
    Box(
        modifier.clip(RoundedCornerShape(14.dp)).background(C.card).border(1.dp, C.edge, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
    ) {
        if (value.isEmpty()) Text(hint, style = style.copy(color = C.faint))
        var tfv by remember { mutableStateOf(TextFieldValue(value, TextRange(value.length))) }
        if (tfv.text != value) tfv = TextFieldValue(value, TextRange(value.length))
        BasicTextField(
            tfv, { tfv = it; if (it.text != value) onChange(it.text) },
            Modifier.fillMaxWidth().then(if (autoFocus) Modifier.focusRequester(focus) else Modifier), textStyle = style, singleLine = single, maxLines = if (single) 1 else lines,
            cursorBrush = SolidColor(C.moss),
            keyboardOptions = if (lang == null) KeyboardOptions(imeAction = done)
                else KeyboardOptions(imeAction = done, autoCorrectEnabled = false, hintLocales = androidx.compose.ui.text.intl.LocaleList(lang)),
            keyboardActions = KeyboardActions(onAny = { onDone() }),
        )
    }
}

@Composable
fun Hint(text: String, modifier: Modifier = Modifier, color: Color = C.ink2) {
    Text(text, style = T.italic.copy(color = color), modifier = modifier.widthIn(max = 420.dp), textAlign = TextAlign.Center)
}

@Composable
fun Section(title: String, modifier: Modifier = Modifier, color: Color = C.ink2) {
    Text(title, style = T.h3.copy(fontSize = T.h3.fontSize * 0.92f, color = if (color == C.ink2) C.ink else color),
        modifier = modifier.fillMaxWidth().padding(top = 18.dp, bottom = 8.dp))
}

@Composable
fun Wrap(modifier: Modifier = Modifier, gap: Dp = 8.dp, content: @Composable () -> Unit) {
    FlowRow(modifier, horizontalArrangement = Arrangement.spacedBy(gap), verticalArrangement = Arrangement.spacedBy(gap)) { content() }
}

/** A rounded bar of progress with a light streak along the fill. */
@Composable
fun Bar(f: Float, modifier: Modifier = Modifier, color: Color = C.moss) {
    Box(modifier.height(14.dp).clip(RoundedCornerShape(7.dp)).background(C.paper3)) {
        if (f > 0f) Box(
            Modifier.fillMaxWidth(f.coerceIn(0f, 1f)).height(14.dp).clip(RoundedCornerShape(7.dp)).background(color).drawWithContent {
                drawContent()
                val h = 3.dp.toPx()
                drawRoundRect(Color.White.copy(alpha = .3f), Offset(6.dp.toPx(), 3.dp.toPx()), Size((size.width - 12.dp.toPx()).coerceAtLeast(0f), h), CornerRadius(h / 2))
            },
        )
    }
}

/** Shells: the money of the landing, and how many. */
@Composable
fun Shells(n: Int, modifier: Modifier = Modifier) {
    Row(modifier.card(18.dp).padding(start = 6.dp, end = 12.dp, top = 3.dp, bottom = 3.dp), verticalAlignment = Alignment.CenterVertically) {
        Pic("ic_feather", Modifier.size(24.dp))
        Spacer(Modifier.width(4.dp))
        Text("$n", style = T.uiM)
    }
}

fun lerp(a: Color, b: Color, t: Float) = Color(a.red + (b.red - a.red) * t, a.green + (b.green - a.green) * t, a.blue + (b.blue - a.blue) * t, a.alpha + (b.alpha - a.alpha) * t)

// ——— icons ———

enum class Ic(val painted: String? = null) {
    BACK, LEFT, RIGHT, CLOSE, CHECK, PLUS, MINUS, SPEAKER, SLOW, MIC, SEARCH, SHARE, HELP, SWAP, SCREEN,
    HOME("home"), CITY("city"), BOOK("book"), PAW("paw"), FLAME("flame"), SHELL("feather"), MICP("mic"), EAR("ear"),
    PEN("pen"), TILES("tiles"), BOLT("bolt"), CARDS("cards"), STAR("star"), CHEST("chest"), GEAR("gear"), LETTER("letter"),
    CHART("diary"), SHADOW("parrot"), HOOK("anchor"), LIBRARY("library"), BULB("bulb"), HOURGLASS("hourglass"), COMPASS("compass"), LENS("lens"),
}

@Composable
fun Icon(ic: Ic, color: Color, size: Dp = 22.dp, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current
    val img = ic.painted?.let { remember(it) { Art.get(ctx, "ic_$it") } }
    if (img != null) {
        androidx.compose.foundation.Image(img, null, modifier.size(size * 1.45f), contentScale = ContentScale.Fit)
        return
    }
    Canvas(modifier.size(size)) { drawIcon(ic, color) }
}

private fun DrawScope.drawIcon(ic: Ic, color: Color) {
    val u = size.minDimension / 24f
    val st = Stroke(width = 1.9f * u, cap = StrokeCap.Round, join = StrokeJoin.Round)
    fun line(vararg pts: Float) {
        val p = Path().apply { moveTo(pts[0] * u, pts[1] * u); var i = 2; while (i < pts.size) { lineTo(pts[i] * u, pts[i + 1] * u); i += 2 } }
        drawPath(p, color, style = st)
    }
    when (ic) {
        Ic.BACK -> line(15f, 5f, 8f, 12f, 15f, 19f)
        Ic.LEFT -> line(14f, 6f, 8f, 12f, 14f, 18f)
        Ic.RIGHT -> line(10f, 6f, 16f, 12f, 10f, 18f)
        Ic.PLUS -> { line(12f, 5f, 12f, 19f); line(5f, 12f, 19f, 12f) }
        Ic.MINUS -> line(5f, 12f, 19f, 12f)
        Ic.CLOSE -> { line(6f, 6f, 18f, 18f); line(18f, 6f, 6f, 18f) }
        Ic.CHECK -> line(5f, 12.5f, 10f, 17f, 19f, 7f)
        Ic.SPEAKER, Ic.SLOW -> {
            val p = Path().apply { moveTo(4f * u, 9f * u); lineTo(8f * u, 9f * u); lineTo(13f * u, 5f * u); lineTo(13f * u, 19f * u); lineTo(8f * u, 15f * u); lineTo(4f * u, 15f * u); close() }
            drawPath(p, color, style = st)
            if (ic == Ic.SPEAKER) {
                drawArc(color, -45f, 90f, false, Offset(12f * u, 8f * u), androidx.compose.ui.geometry.Size(6f * u, 8f * u), style = st)
                drawArc(color, -50f, 100f, false, Offset(12f * u, 4.5f * u), androidx.compose.ui.geometry.Size(10f * u, 15f * u), style = st)
            } else { line(16f, 15f, 21f, 15f); drawCircle(color, 2.2f * u, Offset(18.5f * u, 11f * u), style = st) }
        }
        Ic.MIC -> {
            drawRoundRect(color, Offset(9f * u, 3f * u), androidx.compose.ui.geometry.Size(6f * u, 11f * u), androidx.compose.ui.geometry.CornerRadius(3f * u), style = st)
            drawArc(color, 0f, 180f, false, Offset(6f * u, 7f * u), androidx.compose.ui.geometry.Size(12f * u, 10f * u), style = st)
            line(12f, 17f, 12f, 21f); line(9f, 21f, 15f, 21f)
        }
        Ic.SEARCH -> { drawCircle(color, 6f * u, Offset(10.5f * u, 10.5f * u), style = st); line(15f, 15f, 20f, 20f) }
        Ic.SHARE -> { line(12f, 4f, 12f, 15f); line(8f, 8f, 12f, 4f, 16f, 8f); line(6f, 12f, 6f, 20f, 18f, 20f, 18f, 12f) }
        Ic.HELP -> { drawCircle(color, 9f * u, Offset(12f * u, 12f * u), style = st); line(9.5f, 9.5f, 10.5f, 7.5f, 13.5f, 7.5f, 14.5f, 9.5f, 12f, 12f, 12f, 14f); drawCircle(color, 0.9f * u, Offset(12f * u, 17f * u)) }
        Ic.SCREEN -> { drawRoundRect(color, Offset(3.5f * u, 5f * u), androidx.compose.ui.geometry.Size(17f * u, 11.5f * u), androidx.compose.ui.geometry.CornerRadius(2f * u), style = st); line(9f, 20f, 15f, 20f); line(12f, 16.5f, 12f, 20f) }
        Ic.SWAP -> { line(5f, 9f, 19f, 9f); line(15f, 5f, 19f, 9f, 15f, 13f); line(19f, 15f, 5f, 15f); line(9f, 11f, 5f, 15f, 9f, 19f) }
        else -> drawCircle(color, 8f * u, Offset(12f * u, 12f * u), style = st)
    }
}

/** Which screen tips were closed. Per phone, a convenience only. */
private object Tips {
    private var seen: MutableSet<String>? = null
    fun seen(ctx: android.content.Context): MutableSet<String> = seen ?: ctx.getSharedPreferences("tips", 0).getStringSet("seen", emptySet())!!.toMutableSet().also { seen = it }
    fun close(ctx: android.content.Context, key: String) {
        val s = seen(ctx); s += key
        ctx.getSharedPreferences("tips", 0).edit().putStringSet("seen", s.toSet()).apply()
    }
}

/** A small tip at the top of a screen: one or two lines, closed with a cross and never shown again. */
@Composable
fun Tip(key: String, text: String, modifier: Modifier = Modifier) {
    if (Still.on) return
    val ctx = LocalContext.current
    var open by remember(key) { mutableStateOf(key !in Tips.seen(ctx)) }
    if (!open) return
    Row(
        modifier.fillMaxWidth().padding(vertical = 4.dp).card(12.dp, C.bubble)
            .padding(start = 12.dp, top = 7.dp, bottom = 7.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text, style = T.tiny.copy(color = C.ink2), modifier = Modifier.weight(1f))
        Text("✕", style = T.small, modifier = Modifier.clip(RoundedCornerShape(12.dp))
            .clickable { Tips.close(ctx, key); open = false }.padding(horizontal = 10.dp, vertical = 4.dp))
    }
}

