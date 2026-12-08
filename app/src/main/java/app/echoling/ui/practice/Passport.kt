package app.echoling.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Outing
import app.echoling.domain.Tips
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.date
import app.echoling.domain.tr
import app.echoling.ui.Screen
import app.echoling.ui.Ui
import app.echoling.ui.kit.Art
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Section
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.card
import app.echoling.ui.kit.paper
import app.echoling.ui.kit.tinted

/** The learner's level in the course they study now; A1 while there is no course. */
@Composable
private fun levelNow(w: World): String {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    return remember(course, w.progress) { course?.let { Tips.level(it, w.progress) } ?: "A1" }
}

/** An outing's stamp; while its own picture is not drawn yet, one of the first sixteen stands in. */
@Composable
fun Stamp(n: Int, modifier: Modifier, alpha: Float = 1f, filter: ColorFilter? = null) {
    val ctx = LocalContext.current
    val name = remember(n) { if (Art.id(ctx, "stamp_$n") != 0) "stamp_$n" else "stamp_${n % 16}" }
    Pic(name, modifier, alpha = alpha, filter = filter)
}

private val Grey = ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })

/** A stamp is pressed a little askew, each the same way every time. */
private fun tilt(key: String) = (Math.floorMod(key.hashCode(), 17) - 8).toFloat()

/** On the practice page: the outings of the learner's level, the next one not yet done, a way to the passport. */
@Composable
fun OutingsCard(w: World) {
    val level = levelNow(w)
    val mine = Outing.ALL.filter { it.level == level }
    val done = mine.count { o -> w.stamps.any { it.outing == o.key } }
    val next = mine.firstOrNull { o -> w.stamps.none { it.outing == o.key } } ?: mine.firstOrNull()
    Column(Modifier.fillMaxWidth().card(16.dp).clickable { Ui.go(Screen.Outings) }.padding(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (next != null) Stamp(next.stamp, Modifier.size(48.dp).rotate(tilt(next.key)))
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(tr("Задания в реальной жизни", "Real things done in the language"), style = T.uiM)
                Text(tr("Уровень $level: сделано $done из ${mine.size}. За каждое – марка в паспорт и пёрышки.",
                    "Level $level: $done of ${mine.size} done. Each brings a stamp in the passport and feathers."), style = T.tiny)
            }
            Icon(Ic.RIGHT, C.faint, 18.dp)
        }
        if (next != null) {
            Spacer(Modifier.height(8.dp))
            Text(tr("Например: ", "For one: ") + next.title.replaceFirstChar { it.lowercase() }, style = T.small)
        }
    }
}

/** The outings, by level: the learner's own level first, the ones below it, then those still ahead. */
@Composable
fun OutingsScreen(store: Store, w: World) {
    val level = levelNow(w)
    val open = Outing.open(level)
    val ahead = Tips.LEVELS - open.toSet()
    var peek by rememberSaveable { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize().statusBarsPadding().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
        TopBar(tr("Вылазки", "Outings"), tr("Твой уровень: $level · марок: ${w.stamps.size}", "Your level: $level · stamps: ${w.stamps.size}"), right = {
            Ghost(tr("Паспорт", "Passport")) { Ui.go(Screen.Passport) }
        }) { Ui.back() }
        Text(tr("Выполни задание в реальной жизни на изучаемом языке и честно отметь его. Питомцы получат угощение, а в паспорте появится марка. Каждую вылазку можно отмечать раз в день.",
            "Do it for real, in the language, and mark it – honestly. The pets get a treat and the passport a stamp. Each outing can be marked once a day."), style = T.small)
        for (lv in open.reversed()) {
            val list = Outing.ALL.filter { it.level == lv }
            val done = list.count { o -> w.stamps.any { it.outing == o.key } }
            Section(if (lv == level) tr("$lv · твой уровень · $done из ${list.size}", "$lv · your level · $done of ${list.size}") else "$lv · $done / ${list.size}")
            for (o in list) OutingRow(store, w, o, true)
        }
        for (lv in ahead) {
            val list = Outing.ALL.filter { it.level == lv }
            Section(lv)
            Row(Modifier.fillMaxWidth().card(12.dp).clickable { peek = if (peek == lv) null else lv }.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Stamp(list.first().stamp, Modifier.size(36.dp), alpha = 0.3f, filter = Grey)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(tr("Вылазок: ${list.size}", "${list.size} outings"), style = T.uiM)
                    Text(tr("Откроются на уровне $lv", "Open at level $lv"), style = T.tiny)
                }
                Text(if (peek == lv) tr("скрыть", "hide") else tr("заглянуть", "peek"), style = T.small.copy(color = C.moss))
            }
            if (peek == lv) for (o in list) OutingRow(store, w, o, false)
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun OutingRow(store: Store, w: World, o: Outing, open: Boolean) {
    val times = w.stamps.count { it.outing == o.key }
    val today = w.stamps.any { it.outing == o.key && it.day == store.today() }
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp).alpha(if (open) 1f else 0.55f).paper(12.dp).padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
        Stamp(o.stamp, Modifier.size(48.dp), alpha = if (times > 0) 1f else 0.3f)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(o.title, style = T.ui)
            if (times > 0) Text(tr("сделано: $times", "done: $times"), style = T.tiny)
        }
        when {
            !open -> {}
            today -> Icon(Ic.CHECK, C.right, 22.dp)
            else -> Ghost(tr("Отметить", "Mark")) {
                val out = store.outing(o.key)
                Ui.toast = tr("Марка в паспорте! Пёрышки: +${out.shells}", "Stamped! +${out.shells} feathers") + (out.egg?.let { tr(" И яйцо!", " And an egg!") } ?: "")
            }
        }
    }
}

/** The passport: every outing's stamp, pressed in ink once it is done, a blank ring till then. */
@Composable
fun PassportScreen(store: Store, w: World) {
    val level = levelNow(w)
    val open = Outing.open(level)
    val kinds = Outing.ALL.count { o -> w.stamps.any { it.outing == o.key } }
    var shown by rememberSaveable { mutableStateOf<String?>(null) }
    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
            TopBar(tr("Паспорт", "Passport"), tr("Марок: ${w.stamps.size} · разных: $kinds из ${Outing.ALL.size}", "Stamps: ${w.stamps.size} · different: $kinds of ${Outing.ALL.size}")) { Ui.back() }
            LazyVerticalGrid(GridCells.Fixed(4), Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                item(span = { GridItemSpan(maxLineSpan) }) { Cover(w, kinds) }
                for (lv in Tips.LEVELS) {
                    val list = Outing.ALL.filter { it.level == lv }
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        val done = list.count { o -> w.stamps.any { it.outing == o.key } }
                        Section(if (lv in open) "$lv · $done / ${list.size}" else tr("$lv · ещё впереди", "$lv · still ahead"))
                    }
                    items(list, key = { it.key }) { o -> StampCell(w, o) { shown = o.key } }
                }
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Column(Modifier.padding(top = 12.dp, bottom = 24.dp)) {
                        Btn(tr("К вылазкам", "To the outings"), Modifier.fillMaxWidth()) { Ui.go(Screen.Outings) }
                    }
                }
            }
        }
        val o = Outing.ALL.firstOrNull { it.key == shown }
        Sheet(o != null, { shown = null }) {
            if (o != null) StampPage(store, w, o, o.level in open) { shown = null }
        }
    }
}

/** The passport's first page: whose it is and how far it has gone. */
@Composable
private fun Cover(w: World, kinds: Int) {
    val langs = w.stamps.map { it.lang }.distinct()
    Row(Modifier.fillMaxWidth().padding(top = 4.dp).tinted(C.moss, 16.dp).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
        Stamp(0, Modifier.size(56.dp).rotate(-8f))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(tr("Паспорт путешественника", "Traveller's passport"), style = T.uiM)
            Text(
                if (w.stamps.isEmpty()) tr("Пока ни одной марки. Сделай первую вылазку – и паспорт откроется.", "No stamps yet. Go on your first outing to open the passport.")
                else tr("Вылазок сделано: ${w.stamps.size}, разных – $kinds. ", "Outings done: ${w.stamps.size}, different ones: $kinds. ") +
                    tr("Языки: ", "Languages: ") + langs.joinToString { Tongue.of(it).title },
                style = T.tiny,
            )
        }
    }
}

@Composable
private fun StampCell(w: World, o: Outing, onClick: () -> Unit) {
    val times = w.stamps.count { it.outing == o.key }
    Box(Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(10.dp)).clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        if (times > 0) Stamp(o.stamp, Modifier.fillMaxSize().padding(4.dp).rotate(tilt(o.key)))
        else {
            // a blank ring where the stamp will go, its picture only a pale grey ghost
            Box(Modifier.fillMaxSize().padding(6.dp).border(1.dp, C.edge, CircleShape))
            Stamp(o.stamp, Modifier.fillMaxSize().padding(10.dp), alpha = 0.14f, filter = Grey)
        }
        if (times > 1) Count(times, Modifier.align(Alignment.TopEnd))
    }
}

@Composable
private fun Count(n: Int, modifier: Modifier, size: Dp = 20.dp) {
    Box(modifier.size(size).clip(CircleShape).background(C.moss), contentAlignment = Alignment.Center) {
        Text("$n", style = T.tiny.copy(color = C.paper), textAlign = TextAlign.Center)
    }
}

/** One stamp up close: what it was for, when it was pressed, in which languages. */
@Composable
private fun StampPage(store: Store, w: World, o: Outing, open: Boolean, close: () -> Unit) {
    val mine = w.stamps.filter { it.outing == o.key }.sortedBy { it.day }
    val today = store.today()
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        if (mine.isNotEmpty()) Stamp(o.stamp, Modifier.size(140.dp).rotate(tilt(o.key)))
        else Stamp(o.stamp, Modifier.size(140.dp), alpha = 0.2f, filter = Grey)
        Spacer(Modifier.height(10.dp))
        Text(o.title, style = T.title, textAlign = TextAlign.Center)
        Text(tr("Уровень ${o.level}", "Level ${o.level}"), style = T.small)
        Spacer(Modifier.height(10.dp))
        if (mine.isEmpty()) {
            Text(if (open) tr("Этой марки в паспорте ещё нет.", "This stamp is not in the passport yet.")
                else tr("Эта вылазка откроется на уровне ${o.level}.", "This outing opens at level ${o.level}."), style = T.body, textAlign = TextAlign.Center)
        } else {
            Text(tr("Сделано раз: ${mine.size}", "Times done: ${mine.size}"), style = T.body)
            Text(if (mine.size == 1) tr("Марка от ${date(mine.first().day, today)}", "Stamped on ${date(mine.first().day, today)}")
                else tr("Первая – ${date(mine.first().day, today)}, последняя – ${date(mine.last().day, today)}", "First on ${date(mine.first().day, today)}, last on ${date(mine.last().day, today)}"), style = T.small)
            val langs = mine.map { it.lang }.distinct()
            if (langs.isNotEmpty()) Text(tr("На языках: ", "In: ") + langs.joinToString { Tongue.of(it).title }, style = T.small)
        }
        Spacer(Modifier.height(14.dp))
        if (open) Ghost(tr("К вылазкам", "To the outings"), Modifier.fillMaxWidth()) { close(); Ui.go(Screen.Outings) }
    }
}
