package app.echoling.ui.stats

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import android.provider.MediaStore
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import app.echoling.data.Store
import app.echoling.domain.Badge
import app.echoling.domain.Catalog
import app.echoling.domain.Levels
import app.echoling.domain.Postcards
import app.echoling.domain.Scenes
import app.echoling.domain.Scripts
import app.echoling.domain.Stats
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.base
import app.echoling.domain.tr
import app.echoling.ui.Ui
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Display
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Sans
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.frameOf
import app.echoling.ui.kit.tinted
import app.echoling.ui.shore.petName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** The kinds of card one can share. */
enum class CardKind(val ru: String, val en: String) {
    PROGRESS("Мой путь", "My journey"), YEAR("Календарь", "Calendar"), WEEK("Неделя", "Week"), PET("Питомец", "Pet"),
    TEAM("Команда", "Team"), BADGES("Значки", "Badges"), WRITING("Прописи", "Writing"), POSTCARD("Открытка", "Postcard");
    val title get() = tr(ru, en)
}

/** What to share: a kind, and for some of them which pet or postcard. */
data class ShareReq(val kind: CardKind, val pet: Long? = null, val postcard: String? = null)

/** A share card always wears the light palette: it leaves the app and must read the same everywhere. */
private object K {
    val paper = Color(0xFFFAF7F2)
    val panel = Color(0xFFFFFFFF)
    val ink = Color(0xFF3A3530)
    val ink2 = Color(0xFF6E665C)
    val faint = Color(0xFFE9E2D6)
    val moss = Color(0xFF34998A)
    val sage = Color(0xFFDDF1EC)
    val gold = Color(0xFFE5A43A)
    val ramp = listOf(Color(0xFFE9E2D6), Color(0xFFBFE3DB), Color(0xFF7FC8BA), Color(0xFF34998A), Color(0xFF1F6E62))
    fun d(size: TextUnit, w: FontWeight = FontWeight.Bold, c: Color = ink) = TextStyle(fontFamily = Display, fontSize = size, fontWeight = w, color = c, lineHeight = size * 1.15f)
    fun s(size: TextUnit, c: Color = ink2) = TextStyle(fontFamily = Sans, fontSize = size, color = c, lineHeight = size * 1.3f)
}

/** Cards are laid out 360 dp wide, 4:5; the bitmap is taken at 3 px a dp: 1080 × 1350. */
private val CARD_W = 360.dp
private val CARD_H = 450.dp

@Composable
private fun CardFrame(bg: String, header: String, pets: List<Pair<String, Int>>, content: @Composable () -> Unit) {
    Box(Modifier.requiredSize(CARD_W, CARD_H).background(K.paper)) {
        // the town at the top, fading into the paper
        Pic(bg, Modifier.fillMaxWidth().height(260.dp), scale = ContentScale.Crop, align = androidx.compose.ui.BiasAlignment(0f, 0.1f))
        Box(Modifier.fillMaxWidth().height(260.dp).background(Brush.verticalGradient(0.55f to Color.Transparent, 1f to K.paper)))
        Text(header, style = K.s(11.sp, K.ink), modifier = Modifier.padding(14.dp).clip(RoundedCornerShape(10.dp)).background(Color(0xE6FFFFFF)).padding(horizontal = 10.dp, vertical = 4.dp))
        // the pets standing on the panel's top edge
        if (pets.isNotEmpty()) Row(Modifier.align(Alignment.TopCenter).offset(y = 118.dp), horizontalArrangement = Arrangement.spacedBy((-14).dp), verticalAlignment = Alignment.Bottom) {
            pets.forEachIndexed { i, (sp, stage) -> Critter(sp, frameOf(stage, if (i == 0) Mood.CHEER else Mood.IDLE), if (i == 0) 120.dp else 92.dp, breathe = false, flip = i == 2) }
        }
        Column(
            Modifier.align(Alignment.BottomCenter).padding(14.dp).fillMaxWidth().heightIn(min = 200.dp).clip(RoundedCornerShape(24.dp)).background(K.panel)
                .border(2.dp, Color(0xFFE3DACC), RoundedCornerShape(24.dp)).padding(16.dp),
        ) { content() }
        Text(tr("Словечки", "Echoling"), style = K.d(10.sp, c = K.ink2), modifier = Modifier.align(Alignment.BottomEnd).padding(end = 26.dp, bottom = 20.dp))
    }
}

@Composable
private fun Big(v: String, label: String, modifier: Modifier, color: Color = K.ink) {
    Column(modifier) {
        Text(v, style = K.d(26.sp, c = color), maxLines = 1)
        Text(label, style = K.s(11.sp), maxLines = 1)
    }
}

/** The card itself, for [req]. */
@Composable
fun ShareCard(w: World, req: ShareReq, bg: String, today: Long) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val tongue = Tongue.of(lang).title
    val s = remember(w, lang) { Stats(w, lang, today, System.currentTimeMillis()) }
    val team = w.team.map { it.species to it.stage }
    val header = "${tr("Учу", "Learning")} ${tongue.lowercase()}"
    when (req.kind) {
        CardKind.PROGRESS -> CardFrame(bg, header, team.take(1)) {
            Text(tr("${s.daysWith} ${dayWord(s.daysWith)} с языком", "${s.daysWith} days with the language"), style = K.d(20.sp))
            Spacer(Modifier.height(12.dp))
            Row {
                Big("${s.words}", tr("слов", "words"), Modifier.weight(1f), K.moss)
                Big("${s.streak}", tr("дней подряд", "day streak"), Modifier.weight(1f))
                Big("${s.minutes}", tr("минут", "minutes"), Modifier.weight(1f))
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Chip("🔥 ${s.flames}", tr("огоньков", "flames"))
                Chip("${s.lessons}", tr("уроков", "lessons"))
                if (s.glyphs > 0) Chip("${s.glyphs}", tr("знаков", "characters"))
            }
        }
        CardKind.YEAR -> CardFrame(bg, header, emptyList()) {
            Text(tr("Мои полгода", "My half-year"), style = K.d(18.sp))
            Spacer(Modifier.height(8.dp))
            MiniHeat(s, 26, w.settings.goal, Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            Row {
                Big("${s.studyDays}", tr("дней с занятиями", "days studied"), Modifier.weight(1f), K.moss)
                Big("${s.bestStreak}", tr("лучшая серия", "best streak"), Modifier.weight(1f))
            }
        }
        CardKind.WEEK -> CardFrame(bg, header, team.take(1)) {
            val mins = (6 downTo 0).map { w.day(today - it).minutes }
            Text(tr("Моя неделя: ${mins.sum()} мин", "My week: ${mins.sum()} min"), style = K.d(18.sp))
            Spacer(Modifier.height(10.dp))
            MiniBars(mins, (6 downTo 0).map { dayLetter(today - it) }, w.settings.goal, Modifier.fillMaxWidth().height(110.dp))
        }
        CardKind.PET -> {
            val p = w.pets.firstOrNull { it.id == req.pet } ?: w.leader ?: w.pets.firstOrNull()
            val sp = p?.let { Catalog.of(it.species) }
            CardFrame(bg, header, listOfNotNull(p?.let { it.species to it.stage })) {
                if (p == null || sp == null) return@CardFrame
                Text(petName(p), style = K.d(22.sp))
                Text(listOfNotNull(sp.word.takeIf { p.name.isNotBlank() }, sp.roman.ifEmpty { null }, Tongue.of(sp.lang).title.lowercase().takeIf { sp.lang.isNotEmpty() }).joinToString(" · "), style = K.s(12.sp))
                Text("«${sp.meaning}»", style = K.s(14.sp, K.ink), modifier = Modifier.padding(vertical = 8.dp), maxLines = 3, overflow = TextOverflow.Ellipsis)
                Chip(tr("ур. ${p.level}", "lv ${p.level}"), Levels.bond(p.level))
            }
        }
        CardKind.TEAM -> CardFrame(bg, header, team) {
            Text(tr("Моя команда", "My team"), style = K.d(20.sp))
            Spacer(Modifier.height(8.dp))
            for (p in w.team) Row(Modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(petName(p), style = K.d(14.sp), modifier = Modifier.weight(1f), maxLines = 1)
                Text(tr("ур. ${p.level} · ", "lv ${p.level} · ") + Levels.bond(p.level), style = K.s(12.sp))
            }
        }
        CardKind.BADGES -> CardFrame(bg, header, team.take(1)) {
            Text(tr("Значки: ${s.badgesEarned} из ${s.badgesMax}", "Badges: ${s.badgesEarned} of ${s.badgesMax}"), style = K.d(18.sp))
            Spacer(Modifier.height(10.dp))
            val metals = listOf(Color(0xFFC98A4B), Color(0xFFA9B4BC), Color(0xFFE5A43A))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Badge.ALL.chunked(7).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        row.forEach { b ->
                            val t = b.tier(w)
                            Box(Modifier.size(38.dp).clip(CircleShape).background(if (t > 0) metals[t - 1].copy(alpha = 0.25f) else K.faint).border(3.dp, if (t > 0) metals[t - 1] else K.faint, CircleShape), contentAlignment = Alignment.Center) {
                                Text(if (t > 0) "★".repeat(t) else "", style = K.s(9.sp, K.ink))
                            }
                        }
                    }
                }
            }
        }
        CardKind.WRITING -> CardFrame(bg, header, emptyList()) {
            val known = remember(w, lang) { Scripts.cached(lang)?.all?.filter { Scripts.met(w, lang, it) }.orEmpty() }
            Text(tr("Выучено знаков: ${known.size}", "Characters learned: ${known.size}"), style = K.d(18.sp))
            Spacer(Modifier.height(8.dp))
            Text(known.take(40).joinToString(" "), style = K.d(22.sp, FontWeight.Medium), maxLines = 4, overflow = TextOverflow.Clip)
        }
        CardKind.POSTCARD -> {
            val pc = remember(lang) { Postcards.of(ctx, lang) }.firstOrNull { it.id == req.postcard }
            CardFrame(if (pc != null) "card_${lang}_${pc.id}" else bg, header, emptyList()) {
                if (pc == null) return@CardFrame
                Text(pc.s, style = K.d(20.sp), maxLines = 2)
                if (pc.r.isNotEmpty()) Text(pc.r, style = K.s(12.sp))
                Text(pc.mean(base()), style = K.s(13.sp, K.moss), modifier = Modifier.padding(vertical = 4.dp))
                Text(pc.fact[base()].orEmpty(), style = K.s(11.sp), maxLines = 4, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun Chip(v: String, label: String) {
    Row(Modifier.clip(RoundedCornerShape(12.dp)).background(K.sage).padding(horizontal = 10.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(v, style = K.d(13.sp))
        Spacer(Modifier.width(4.dp))
        Text(label, style = K.s(11.sp, K.ink))
    }
}

private fun dayWord(n: Int) = app.echoling.domain.count(n, "день", "дня", "дней", "day", "days").substringAfter(' ')
private fun dayLetter(d: Long) = Stats.date(d).dayOfWeek.value.let { tr(listOf("пн", "вт", "ср", "чт", "пт", "сб", "вс")[it - 1], listOf("M", "T", "W", "T", "F", "S", "S")[it - 1]) }

@Composable
private fun MiniHeat(s: Stats, weeks: Int, goal: Int, modifier: Modifier) {
    val data = remember(s) { s.heat(weeks) }
    Canvas(modifier.height((CARD_W - 60.dp) / weeks * 7)) {
        val c = size.width / weeks
        val gap = c * 0.18f
        data.forEachIndexed { k, col -> col.forEachIndexed { i, m ->
            if (m == null) return@forEachIndexed
            val color = when { m <= 0 -> K.ramp[0]; m * 2 < goal -> K.ramp[1]; m < goal -> K.ramp[2]; m < goal * 2 -> K.ramp[3]; else -> K.ramp[4] }
            drawRoundRect(color, Offset(k * c + gap / 2, i * c + gap / 2), Size(c - gap, c - gap), CornerRadius((c - gap) * 0.24f))
        } }
    }
}

@Composable
private fun MiniBars(values: List<Int>, labels: List<String>, goal: Int, modifier: Modifier) {
    val max = (values.maxOrNull() ?: 0).coerceAtLeast(goal).coerceAtLeast(1)
    Column(modifier) {
        Canvas(Modifier.fillMaxWidth().weight(1f)) {
            val slot = size.width / values.size
            val bw = slot * 0.56f
            val gy = size.height * (1 - goal / max.toFloat())
            drawLine(K.faint, Offset(0f, gy), Offset(size.width, gy), 2f, pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(8f, 8f)))
            values.forEachIndexed { i, v ->
                val h = size.height * v / max
                if (h > 0) drawRoundRect(if (v >= goal) K.moss else K.ramp[2], Offset(i * slot + (slot - bw) / 2, size.height - h), Size(bw, h), CornerRadius(4.dp.toPx()))
            }
        }
        Row(Modifier.fillMaxWidth().padding(top = 4.dp)) { labels.forEach { Text(it, style = K.s(10.sp), textAlign = TextAlign.Center, modifier = Modifier.weight(1f)) } }
    }
}

/** Writing the card out and handing it to the system: the share sheet, or the gallery. */
object Sharing {
    private fun file(ctx: Context, bmp: Bitmap): File {
        val dir = File(ctx.cacheDir, "share").apply { mkdirs() }
        dir.listFiles()?.forEach { it.delete() }
        return File(dir, "echoling_${System.currentTimeMillis()}.png").also { f -> f.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) } }
    }

    fun send(ctx: Context, bmp: Bitmap, text: String) {
        val uri = FileProvider.getUriForFile(ctx, "${ctx.packageName}.share", file(ctx, bmp))
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_TEXT, text)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        ctx.startActivity(Intent.createChooser(send, null).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }

    /** Into Pictures/Echoling; on Android 9 and older this needs a permission the app does not ask for, so it is not offered there. */
    fun save(ctx: Context, bmp: Bitmap): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return false
        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "echoling_${System.currentTimeMillis()}.png")
            put(MediaStore.Images.Media.MIME_TYPE, "image/png")
            put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Echoling")
        }
        val uri = ctx.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: return false
        return ctx.contentResolver.openOutputStream(uri)?.use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) } ?: false
    }
}

/** The share sheet: the card as it will look, which card, which view of the town behind it, then share or save. */
@Composable
fun BoxScope.ShareSheet(w: World, store: Store) {
    val req = Ui.share
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val layer = rememberGraphicsLayer()
    val lang = w.settings.course
    var bgKey by remember(lang) { mutableStateOf(w.scene[lang].orEmpty()) }
    Sheet(req != null, { Ui.share = null }, scroll = true) {
        req ?: return@Sheet
        val today = store.today()
        // the card drawn at 3 px a dp (1080 × 1350 whatever the phone), recorded into a layer, shown scaled to fit
        val density = LocalDensity.current
        androidx.compose.foundation.layout.BoxWithConstraints(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            val full = with(density) { 1080.toDp() }
            val shown = maxWidth * 0.86f
            val k = shown / full
            Box(Modifier.size(shown, shown * 1.25f).clip(RoundedCornerShape(18.dp)), contentAlignment = Alignment.Center) {
                Box(
                    Modifier.requiredSize(full, full * 1.25f).graphicsLayer { scaleX = k; scaleY = k }
                        .drawWithContent { layer.record { this@drawWithContent.drawContent() }; drawLayer(layer) },
                ) {
                    androidx.compose.runtime.CompositionLocalProvider(LocalDensity provides androidx.compose.ui.unit.Density(3f, 1f)) {
                        ShareCard(w, req, Scenes.art(lang, bgKey), today)
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        // which card
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (kind in CardKind.entries) {
                if (kind == CardKind.WRITING && lang !in Scripts.LANGS) continue
                if (kind == CardKind.POSTCARD && w.postcards.none { it.startsWith("$lang/") }) continue
                val on = kind == req.kind
                Text(kind.title, style = T.small.copy(color = if (on) C.white else C.ink), modifier = Modifier.clip(RoundedCornerShape(14.dp))
                    .background(if (on) C.moss else C.paper3).clickable {
                        Ui.share = ShareReq(kind, req.pet ?: w.leader?.id, req.postcard ?: w.postcards.firstOrNull { it.startsWith("$lang/") }?.substringAfter('/'))
                    }.padding(horizontal = 12.dp, vertical = 7.dp))
            }
        }
        // which pet / which postcard
        if (req.kind == CardKind.PET) Row(Modifier.padding(top = 8.dp).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (p in w.pets) Box(Modifier.size(52.dp).then(if (p.id == (req.pet ?: w.leader?.id)) Modifier.tinted(C.moss, 12.dp) else Modifier.background(C.paper2, RoundedCornerShape(12.dp)))
                .clickable { Ui.share = req.copy(pet = p.id) }, contentAlignment = Alignment.Center) { Critter(p.species, frameOf(p.stage, Mood.IDLE), 44.dp, breathe = false) }
        }
        if (req.kind == CardKind.POSTCARD) Row(Modifier.padding(top = 8.dp).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (id in w.postcards.filter { it.startsWith("$lang/") }.map { it.substringAfter('/') }) Pic("card_${lang}_$id",
                Modifier.size(52.dp).clip(RoundedCornerShape(10.dp)).then(if (id == req.postcard) Modifier.border(3.dp, C.moss, RoundedCornerShape(10.dp)) else Modifier).clickable { Ui.share = req.copy(postcard = id) },
                scale = ContentScale.Crop)
        }
        // which view of the town
        if (req.kind != CardKind.POSTCARD) Row(Modifier.padding(top = 8.dp).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            val keys = listOf("") + w.scenes.filter { it.startsWith("$lang/") }.map { it.substringAfter('/') }
            for (key in keys) Pic(Scenes.art(lang, key), Modifier.size(52.dp).clip(RoundedCornerShape(10.dp)).then(if (key == bgKey) Modifier.border(3.dp, C.moss, RoundedCornerShape(10.dp)) else Modifier)
                .clickable { bgKey = key }, scale = ContentScale.Crop)
        }
        Spacer(Modifier.height(12.dp))
        val text = tr("Учу ${Tongue.of(lang).title.lowercase()} в «Словечках»", "Learning ${Tongue.of(lang).title} with Echoling")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) Ghost(tr("В галерею", "Save"), Modifier.weight(1f)) {
                scope.launch {
                    val bmp = layer.toImageBitmap().asAndroidBitmap()
                    val ok = withContext(Dispatchers.IO) { Sharing.save(ctx, bmp) }
                    Ui.toast = if (ok) tr("Открытка в галерее, в папке Echoling", "Saved to the gallery, Echoling folder") else tr("Не получилось сохранить", "Couldn't save")
                }
            }
            Btn(tr("Поделиться", "Share"), Modifier.weight(1f)) {
                scope.launch {
                    val bmp = layer.toImageBitmap().asAndroidBitmap()
                    withContext(Dispatchers.IO) { Sharing.send(ctx, bmp, text) }
                }
            }
        }
    }
}
