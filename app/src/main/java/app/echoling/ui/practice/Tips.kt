package app.echoling.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Tip
import app.echoling.domain.Tips
import app.echoling.domain.World
import app.echoling.domain.inBase
import app.echoling.domain.tr
import app.echoling.ui.Ui
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Chip
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.Wrap
import app.echoling.ui.kit.card
import app.echoling.ui.kit.tinted
import app.echoling.ui.kit.Btn
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import app.echoling.ui.kit.paper

fun tipTint(kind: String) = when (kind) {
    "watch" -> C.rose; "listen" -> C.dew; "read" -> C.moss; "speak" -> C.gold; "write" -> C.moss2; else -> C.right
}

fun tipIcon(kind: String) = when (kind) {
    "watch" -> Ic.SCREEN; "listen" -> Ic.EAR; "read" -> Ic.BOOK; "speak" -> Ic.MICP; "write" -> Ic.PEN; else -> Ic.STAR
}

/** One tip: what to do outside the app, and a «done» that feeds the team. */
@Composable
fun TipCard(store: Store, w: World, tip: Tip, lang: String, modifier: Modifier = Modifier, onAnother: (() -> Unit)? = null) {
    val done = w.tips.containsKey("$lang|${tip.key}")
    val tint = tipTint(tip.kind)
    Column(modifier.fillMaxWidth().tinted(tint, 18.dp).padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).clip(CircleShape).background(C.paper.copy(alpha = 0.75f)), contentAlignment = Alignment.Center) { Icon(tipIcon(tip.kind), tint, 20.dp) }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(Tips.kindTitle(tip.kind), style = T.h3)
                Text(tr("уровень ", "level ") + tip.level, style = T.tiny)
            }
            if (done) Icon(Ic.CHECK, C.right, 22.dp)
        }
        Spacer(Modifier.height(6.dp))
        Text(tip.text.inBase(), style = T.body)
        if (tip.find.isNotBlank()) Row(Modifier.padding(top = 8.dp).clip(RoundedCornerShape(10.dp)).background(C.paper.copy(alpha = 0.7f)).padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Icon(Ic.SEARCH, tint, 16.dp)
            Spacer(Modifier.width(6.dp))
            Text(tip.find, style = T.small.copy(color = C.ink))
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (!done) Btn(tr("Сделано · +10", "Done · +10"), color = tint) {
                val out = store.tip(lang, tip.key)
                Ui.toast = tr("Молодец! Пёрышки: +${out.shells}, питомцы перекусили", "Well done! +${out.shells} feathers, the pets had a snack")
            }
            if (onAnother != null) Ghost(tr("Другой совет", "Another tip"), color = C.ink2, onClick = onAnother)
        }
    }
}

/** Today's tip for the learner's level, with «another». */
@Composable
fun TodayTip(store: Store, w: World, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) } ?: return
    val tips = remember(lang) { Courses.tips(ctx, lang) }
    var shift by remember(lang) { mutableIntStateOf(0) }
    val level = Tips.level(course, w.progress)
    val done = w.tips.keys.filter { it.startsWith("$lang|") }.map { it.substringAfter('|') }.toSet()
    val tip = Tips.today(tips, level, store.today(), done, shift) ?: return
    TipCard(store, w, tip, lang, modifier) { shift++ }
}

/** All tips of the course by level. */
@Composable
fun TipsScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    val tips = remember(lang) { Courses.tips(ctx, lang) }
    var level by remember(lang) { mutableStateOf(course?.let { Tips.level(it, w.progress) } ?: "A1") }
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
        TopBar(tr("Вне приложения", "Outside the app"), tr("Сделано: ${w.tips.keys.count { it.startsWith("$lang|") }}", "Done: ${w.tips.keys.count { it.startsWith("$lang|") }}")) { Ui.back() }
        Text(tr("Язык лучше запоминается, когда он есть и за пределами уроков: в фильмах, песнях, книгах и разговорах. Выбери то, что тебе по силам.",
            "A language sticks when it lives outside lessons too: films, songs, books, talk. Pick something you can do."), style = T.small)
        Wrap(Modifier.padding(vertical = 8.dp), gap = 6.dp) { for (l in Tips.LEVELS) Chip(l, l == level) { level = l } }
        LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tips.filter { it.level == level }, key = { it.key }) { t -> TipCard(store, w, t, lang) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
