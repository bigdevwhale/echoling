package app.echoling.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Advice
import app.echoling.domain.Article
import app.echoling.domain.Coach
import app.echoling.domain.Diary
import app.echoling.domain.Guide
import app.echoling.domain.Maker
import app.echoling.domain.Studied
import app.echoling.domain.Tips
import app.echoling.domain.World
import app.echoling.domain.base
import app.echoling.domain.tr
import app.echoling.ui.Screen
import app.echoling.ui.Tab
import app.echoling.ui.Ui
import app.echoling.ui.kit.Bar
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Chip
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Section
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.Wrap
import app.echoling.ui.kit.card
import app.echoling.ui.kit.tinted
import app.echoling.ui.kit.paper
import java.time.LocalDate
import kotlin.random.Random

private val TOPIC_TINT = mapOf(
    "memory" to C.moss, "input" to C.dew, "output" to C.rose, "habit" to C.gold, "level" to C.ink2,
    "script" to C.moss2, "sound" to C.dew, "trap" to C.wrong, "practice" to C.right, "culture" to C.butter,
)

private fun tint(topic: String) = TOPIC_TINT[topic] ?: C.moss

private fun topicIcon(topic: String) = when (topic) {
    "memory" -> Ic.HOURGLASS; "input", "sound" -> Ic.EAR; "output" -> Ic.MICP; "habit" -> Ic.FLAME; "level" -> Ic.COMPASS
    "script" -> Ic.PEN; "trap" -> Ic.LENS; "practice" -> Ic.STAR; "culture" -> Ic.CITY; else -> Ic.BOOK
}

/** A coloured spine on the left of an article's card: its topic at a glance. */
@Composable
fun ArticleCard(a: Article, read: Boolean, modifier: Modifier = Modifier, big: Boolean = false) {
    val b = base()
    Row(modifier.fillMaxWidth().then(if (big) Modifier.tinted(tint(a.topic)) else Modifier.card(16.dp)).clickable { Ui.article = a.id; Ui.go(Screen.Article) }
        .padding(start = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(if (big) 54.dp else 44.dp).clip(CircleShape).background(tint(a.topic).copy(alpha = 0.16f)), contentAlignment = Alignment.Center) {
            Icon(topicIcon(a.topic), tint(a.topic), if (big) 26.dp else 22.dp)
        }
        Column(Modifier.weight(1f).padding(horizontal = 12.dp, vertical = 12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(Guide.topicTitle(a.topic).uppercase(), style = T.tiny.copy(color = tint(a.topic), letterSpacing = T.tiny.fontSize * 0.1f))
                Spacer(Modifier.weight(1f))
                Text(if (read) tr("прочитано", "read") else tr("${a.min} мин", "${a.min} min"), style = T.tiny.copy(color = if (read) C.right else C.faint))
            }
            Text(a.title[b].orEmpty(), style = if (big) T.h3 else T.uiM, maxLines = 2)
            if (big) Text(a.lead[b].orEmpty(), style = T.small, maxLines = 3, modifier = Modifier.padding(top = 2.dp))
        }
    }
}

/** The library: articles on this language first, then on learning in general, by topic. */
@Composable
fun LibraryScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val all = remember(lang) { Courses.articles(ctx, lang) }
    var topic by remember { mutableStateOf<String?>(null) }
    val topics = all.map { it.topic }.distinct()
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
        TopBar(tr("Читальня", "Library"), tr("Прочитано ${all.count { it.id in w.read }} из ${all.size}", "Read ${all.count { it.id in w.read }} of ${all.size}")) { Ui.back() }
        Wrap(Modifier.padding(bottom = 8.dp), gap = 6.dp) {
            Chip(tr("Все", "All"), topic == null) { topic = null }
            for (t in topics) Chip(Guide.topicTitle(t), topic == t, tint = tint(t)) { topic = t }
        }
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            for (a in all.filter { topic == null || it.topic == topic }) ArticleCard(a, a.id in w.read)
            if (all.isEmpty()) Text(tr("Статьи скоро появятся.", "Articles are coming soon."), style = T.small)
            Spacer(Modifier.height(24.dp))
        }
    }
}

/** One article: big title, lead, paragraphs with subheadings, bullets and the key idea; «try today» at the end. */
@Composable
fun ArticleScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val b = base()
    val a = remember(Ui.article) { Courses.articles(ctx, w.settings.course).firstOrNull { it.id == Ui.article } } ?: run { Ui.back(); return }
    val col = tint(a.topic)
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        Box(Modifier.padding(horizontal = 16.dp)) { TopBar(Guide.topicTitle(a.topic), tr("${a.min} мин чтения", "${a.min} min read")) { Ui.back() } }
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
            Text(a.title[b].orEmpty(), style = T.big)
            Spacer(Modifier.height(8.dp))
            Text(a.lead[b].orEmpty(), style = T.italic.copy(fontSize = T.body.fontSize))
            Spacer(Modifier.height(14.dp))
            Box(Modifier.width(48.dp).height(3.dp).clip(CircleShape).background(col))
            Spacer(Modifier.height(10.dp))
            for (block in a.blocks(b)) when {
                block.startsWith("## ") -> Text(block.drop(3), style = T.h3, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
                block.startsWith("- ") -> Row(Modifier.padding(vertical = 3.dp)) {
                    Box(Modifier.padding(top = 9.dp, end = 10.dp).size(6.dp).clip(CircleShape).background(col))
                    Text(block.drop(2), style = T.body)
                }
                block.startsWith("> ") -> Row(Modifier.fillMaxWidth().padding(vertical = 10.dp).height(androidx.compose.foundation.layout.IntrinsicSize.Min).clip(RoundedCornerShape(12.dp)).background(col.copy(alpha = 0.12f))) {
                    Box(Modifier.width(4.dp).fillMaxHeight().background(col))
                    Text(block.drop(2), style = T.body.copy(fontFamily = app.echoling.ui.kit.Display, fontSize = T.h3.fontSize, lineHeight = T.h3.lineHeight),
                        modifier = Modifier.padding(14.dp))
                }
                else -> Text(block, style = T.body, modifier = Modifier.padding(vertical = 5.dp))
            }
            val tryIt = a.`try`[b].orEmpty()
            if (tryIt.isNotEmpty()) {
                Spacer(Modifier.height(16.dp))
                Column(Modifier.fillMaxWidth().card(16.dp, C.rightBg).padding(16.dp)) {
                    Text(tr("Попробуй сегодня", "Try today"), style = T.h3.copy(color = C.right))
                    Spacer(Modifier.height(4.dp))
                    Text(tryIt, style = T.body)
                }
            }
            Spacer(Modifier.height(16.dp))
            if (a.id in w.read) Text(tr("Прочитано", "Read"), style = T.uiM.copy(color = C.right), modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            else Btn(tr("Прочитано · +5 пёрышек", "Done reading · +5 feathers"), Modifier.fillMaxWidth()) {
                if (store.read(a.id)) Ui.toast = tr("+5 пёрышек", "+5 feathers")
                Ui.back()
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}

/** The coach: one piece of advice read from the diary, with the one button that follows it. */
@Composable
fun CoachCard(store: Store, w: World, d: Diary) {
    val ctx = LocalContext.current
    val course = remember(w.settings.course) { Courses.get(ctx, w.settings.course) } ?: return
    val a = Coach.advice(d)
    val col = when (a) { Advice.DEBT, Advice.SLOW -> C.wrong; Advice.SHAKY -> C.gold; Advice.SPEAK, Advice.LISTEN -> C.dew; else -> C.moss }
    fun maker() = Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis())
    val st = remember(course, w.progress) { Studied(course, w.progress) }
    Column(Modifier.fillMaxWidth().tinted(col).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Ic.BULB, col, 16.dp)
            Spacer(Modifier.width(6.dp))
            Text(tr("Совет дня", "Today's advice").uppercase(), style = T.tiny.copy(color = col, letterSpacing = T.tiny.fontSize * 0.12f))
        }
        Spacer(Modifier.height(4.dp))
        Text(Coach.title(a), style = T.h3)
        Text(Coach.text(a, d), style = T.small.copy(color = C.ink), modifier = Modifier.padding(top = 2.dp, bottom = 10.dp))
        when (a) {
            Advice.START, Advice.KEEP -> Btn(tr("К курсу", "To the course"), Modifier.fillMaxWidth(), color = col) { Ui.home(Tab.COURSE) }
            Advice.DEBT -> Btn(tr("Повторить 15", "Review 15"), Modifier.fillMaxWidth(), color = col) { Ui.start(maker().review(15)) }
            Advice.SLOW -> Btn(tr("Разобрать ошибки", "Fix mistakes"), Modifier.fillMaxWidth(), color = col) { Ui.start(maker().mistakes(12)) }
            Advice.SHAKY -> Btn(tr("К трудным словам", "To hard words"), Modifier.fillMaxWidth(), color = col) { Ui.wordsHard = true; Ui.go(Screen.Words) }
            Advice.SPEAK -> Btn(tr("Тень · 8 фраз", "Shadowing · 8 lines"), Modifier.fillMaxWidth(), color = col) { Ui.start(maker().shadowing(st, 8)) }
            Advice.LISTEN -> Btn(tr("На слух · 10", "Listening · 10"), Modifier.fillMaxWidth(), color = col) { Ui.start(maker().listening(st, 10)) }
            Advice.OUTSIDE -> {}
        }
    }
}

/** Bars of [values], the last one highlighted; [goal] draws a dotted line. */
@Composable
private fun Bars(values: List<Int>, labels: List<String>, color: Color, goal: Int = 0, modifier: Modifier = Modifier) {
    val top = maxOf(values.maxOrNull() ?: 0, goal, 1)
    Column(modifier) {
        Row(Modifier.fillMaxWidth().height(96.dp), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.Bottom) {
            values.forEachIndexed { i, v ->
                Column(Modifier.weight(1f).fillMaxHeight(), verticalArrangement = Arrangement.Bottom, horizontalAlignment = Alignment.CenterHorizontally) {
                    if (v > 0) Text("$v", style = T.tiny.copy(fontSize = T.tiny.fontSize * 0.85f))
                    Box(Modifier.fillMaxWidth().height((80f * v / top).dp.coerceAtLeast(if (v > 0) 4.dp else 2.dp))
                        .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                        .background(when { v == 0 -> C.paper3; goal > 0 && v >= goal -> color; else -> color.copy(alpha = 0.55f) }))
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            labels.forEach { Text(it, style = T.tiny.copy(fontSize = T.tiny.fontSize * 0.85f), textAlign = TextAlign.Center, modifier = Modifier.weight(1f)) }
        }
    }
}

@Composable
private fun Stat(value: String, label: String, modifier: Modifier, color: Color = C.ink) {
    Column(modifier.paper(14.dp).padding(horizontal = 12.dp, vertical = 10.dp)) {
        Text(value, style = T.title.copy(color = color))
        Text(label, style = T.tiny)
    }
}

private fun dayLetter(d: LocalDate) = if (app.echoling.domain.Lang.ru) listOf("пн", "вт", "ср", "чт", "пт", "сб", "вс")[d.dayOfWeek.value - 1]
else listOf("M", "T", "W", "T", "F", "S", "S")[d.dayOfWeek.value - 1]

/** The diary: the level ladder, two weeks of minutes, words held, the week's accuracy, what reviews are coming. */
@Composable
fun DiaryScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) } ?: run { Ui.back(); return }
    val today = store.today()
    val d = remember(w) { Diary(w, lang, today, System.currentTimeMillis()) }
    val p = w.progress
    val level = Tips.level(course, p)
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
        TopBar(tr("Дневник", "Diary"), tr("Как идёт учёба", "How the learning goes")) { Ui.back() }
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
            // the ladder A1 → C1
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                for (lv in Tips.LEVELS) {
                    val chs = course.chapters.filter { it.level == lv }
                    val done = chs.count { c -> c.id in p.tested || p.lessonsDone(c.id) >= course.lessons(c).size }
                    val f = if (chs.isEmpty()) 0f else done.toFloat() / chs.size
                    val here = lv == level
                    Column(Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(if (here) C.moss.copy(alpha = 0.12f) else Color.Transparent).padding(6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(lv, style = T.h3.copy(color = if (f >= 1f) C.right else if (here) C.moss else C.faint))
                        Bar(f, Modifier.fillMaxWidth().padding(top = 4.dp), color = if (f >= 1f) C.right else C.moss)
                        Text(if (chs.isEmpty()) "–" else "$done/${chs.size}", style = T.tiny)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            CoachCard(store, w, d)
            Section(tr("Минуты за две недели", "Minutes, last two weeks"))
            Column(Modifier.fillMaxWidth().card(16.dp).padding(14.dp)) {
                val days = (13 downTo 0).map { LocalDate.ofEpochDay(today - it) }
                Bars(d.minutes(14), days.map { dayLetter(it) }, C.moss, goal = w.settings.goal)
                Text(tr("Цель: ${w.settings.goal} мин в день · за неделю ${d.weekMinutes} мин, дней с занятиями: ${d.weekDays} из 7",
                    "Goal: ${w.settings.goal} min a day · this week ${d.weekMinutes} min, days studied: ${d.weekDays} of 7"), style = T.tiny, modifier = Modifier.padding(top = 8.dp))
            }
            Section(tr("Слова", "Words"))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Stat("${d.words}", tr("выучено", "learned"), Modifier.weight(1f))
                Stat("${d.firm}", tr("держатся крепко", "held firmly"), Modifier.weight(1f), C.right)
                Stat("${d.shaky.size}", tr("ускользают", "slipping"), Modifier.weight(1f).clickable { Ui.wordsHard = true; Ui.go(Screen.Words) }, C.wrong)
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Stat(if (d.accuracy < 0) "–" else "${d.accuracy}%", tr("верно за неделю", "right this week"), Modifier.weight(1f))
                Stat("${d.weekSpoke}", tr("фраз вслух", "said aloud"), Modifier.weight(1f))
                Stat("${d.weekHeard}", tr("на слух", "by ear"), Modifier.weight(1f))
            }
            Section(tr("Повторения на неделю вперёд", "Reviews, the week ahead"))
            Column(Modifier.fillMaxWidth().card(16.dp).padding(14.dp)) {
                val days = (0 until 7).map { LocalDate.ofEpochDay(today + it) }
                Bars(d.forecast(7), days.mapIndexed { i, x -> if (i == 0) tr("сег", "now") else dayLetter(x) }, C.dew)
                Text(tr("Карточки возвращаются, когда их пора вспомнить: чуть раньше, чем забудутся. Пропущенный день не страшен – они подождут.",
                    "Cards come back when it's time to recall them, just before they'd fade. A missed day is fine – they wait."), style = T.tiny, modifier = Modifier.padding(top = 8.dp))
            }
            Spacer(Modifier.height(28.dp))
        }
    }
}
