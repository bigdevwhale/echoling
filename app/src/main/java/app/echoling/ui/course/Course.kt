package app.echoling.ui.course

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.drawBehind
import app.echoling.ui.kit.lerp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.LessonKind
import app.echoling.domain.LessonPlan
import app.echoling.domain.Chapter
import app.echoling.domain.Section
import app.echoling.domain.Maker
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.inBase
import app.echoling.domain.tr
import app.echoling.ui.Screen
import app.echoling.ui.Ui
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.card
import app.echoling.ui.kit.paper
import app.echoling.ui.shore.nextPlan
import kotlin.random.Random

private val GREY = ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.1f) })

/** The course as a path: each chapter's emblem, then its sections as stops along a winding trail, open ones in colour. */
@Composable
fun CourseScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) } ?: return
    val p = w.progress
    val next = nextPlan(course, p)
    val state = rememberLazyListState()
    val offerPlacement = course.chapters.count { it.id in p.tested || p.lessonsDone(it.id) > 0 } < 10
    val rows = remember(course) { mapRows(course) }
    LaunchedEffect(lang) {
        val at = rows.indexOfFirst { it is MapRow.Stop && it.c.id == next?.chapter && it.sec.key == next.section }
        state.scrollToItem((at - 1 + if (offerPlacement) 1 else 0).coerceAtLeast(0))
    }
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(Tongue.of(lang).title, style = T.title)
                val chapters = course.chapters.count { c -> c.id in p.tested || c.id in p.gold || p.lessonsDone(c.id) >= course.lessons(c).size }
                Text(tr("Глав пройдено: $chapters из ${course.chapters.size}", "Chapters done: $chapters of ${course.chapters.size}"), style = T.small)
            }
            Ghost(tr("Слова", "Words")) { Ui.go(Screen.Words) }
            Spacer(Modifier.width(6.dp))
            Ghost(tr("Правила", "Rules")) { Ui.go(Screen.Grammar) }
        }
        LazyColumn(Modifier.fillMaxSize(), state = state, contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 24.dp)) {
            // early on, those who know some of the language can skip ahead
            if (offerPlacement) item { PlacementCard(course, w) }
            itemsIndexed(rows) { _, row ->
                when (row) {
                    is MapRow.Level -> LevelHeader(row.level)
                    is MapRow.Chap -> ChapterRow(course, row.c, p, next)
                    is MapRow.Stop -> SectionStop(course, row.c, row.sec, row.k, p, next)
                }
            }
        }
    }
}

/** A row of the course path. */
sealed interface MapRow {
    class Level(val level: String) : MapRow
    class Chap(val c: Chapter) : MapRow
    class Stop(val c: Chapter, val sec: Section, val k: Int) : MapRow
}

private fun mapRows(course: app.echoling.domain.Course): List<MapRow> {
    val out = mutableListOf<MapRow>()
    var k = 0
    course.chapters.forEachIndexed { i, c ->
        if (i == 0 || course.chapters[i - 1].level != c.level) out += MapRow.Level(c.level)
        out += MapRow.Chap(c)
        course.sections(c).forEach { out += MapRow.Stop(c, it, k++) }
    }
    return out
}

/** How far a learner is in a chapter: lessons done (all of them once its test is passed). */
fun doneIn(course: app.echoling.domain.Course, c: Chapter, p: app.echoling.domain.Progress) = if (c.id in p.tested) course.lessons(c).size else p.lessonsDone(c.id)

/** Lessons of a section done, and whether the next lesson of the course is in it. */
private fun secState(sec: Section, done: Int, next: LessonPlan?, c: Chapter): Pair<Int, Boolean> =
    sec.plans.count { it.n < done } to (next?.chapter == c.id && next.section == sec.key)

@Composable
private fun ChapterRow(course: app.echoling.domain.Course, c: Chapter, p: app.echoling.domain.Progress, next: LessonPlan?) {
    val plans = course.lessons(c)
    val done = doneIn(course, c, p)
    val secs = course.sections(c)
    val secDone = secs.count { s -> s.plans.all { it.n < done } }
    val current = next?.chapter == c.id
    val open = done > 0 || current
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).card(18.dp).clickable { Ui.chapter = c.id }.padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Medallion(c, done, plans.size, c.id in p.gold, open || done >= plans.size, current, 76.dp)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(tr("Глава ${c.id.drop(1)}", "Chapter ${c.id.drop(1)}") + " · ${c.level}", style = T.tiny)
            Text(c.title.inBase(), style = T.h3)
            Text(
                if (c.id in p.gold) tr("Пройдена на золото", "Passed with gold")
                else if (done >= plans.size) tr("Пройдена", "Done")
                else tr("Разделов: $secDone из ${secs.size}", "Sections: $secDone of ${secs.size}"),
                style = T.small,
            )
        }
        Icon(Ic.RIGHT, C.ink2, 18.dp)
    }
}

/** A section on the path: its emblem in a ring that fills lesson by lesson, set left or right of the trail in turn. */
@Composable
private fun SectionStop(course: app.echoling.domain.Course, c: Chapter, sec: Section, k: Int, p: app.echoling.domain.Progress, next: LessonPlan?) {
    val done = doneIn(course, c, p)
    val (secDone, current) = secState(sec, done, next, c)
    val total = sec.plans.size
    val finished = secDone >= total
    val open = finished || current || secDone > 0
    val tint = levelTint(c.level)
    val shift = listOf(40, 104, 150, 104, 40, 0)[k % 6].dp
    Row(
        Modifier.fillMaxWidth().padding(start = 16.dp + shift, end = 16.dp, top = 4.dp, bottom = 4.dp)
            .clickable { Ui.section = "${c.id}|${sec.key}" },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(84.dp), contentAlignment = Alignment.Center) {
            androidx.compose.foundation.Canvas(Modifier.size(84.dp)) {
                val sw = 5.dp.toPx()
                val inset = sw / 2
                val arc = androidx.compose.ui.geometry.Size(size.width - sw, size.height - sw)
                drawArc(C.paper3, 0f, 360f, false, androidx.compose.ui.geometry.Offset(inset, inset), arc, style = androidx.compose.ui.graphics.drawscope.Stroke(sw))
                if (secDone > 0) drawArc(if (finished) C.gold else tint, -90f, 360f * secDone / total, false, androidx.compose.ui.geometry.Offset(inset, inset), arc,
                    style = androidx.compose.ui.graphics.drawscope.Stroke(sw, cap = androidx.compose.ui.graphics.StrokeCap.Round))
            }
            val face = when { finished -> lerp(C.card, tint, .40f); open -> lerp(C.card, tint, .20f); else -> C.paper3 }
            val lip = androidx.compose.ui.graphics.lerp(face, androidx.compose.ui.graphics.Color.Black, .16f)
            Box(
                Modifier.size(66.dp).drawBehind { drawCircle(lip, size.minDimension / 2, center.copy(y = center.y + 5.dp.toPx())) }
                    .clip(CircleShape).background(face).border(if (current) 3.dp else 0.dp, if (current) tint else androidx.compose.ui.graphics.Color.Transparent, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Pic(sec.pic, Modifier.size(46.dp).alpha(if (open) 1f else 0.55f), filter = if (open) null else GREY)
            }
            if (finished) Box(Modifier.align(Alignment.TopEnd).size(22.dp).clip(CircleShape).background(C.gold).border(2.dp, C.card, CircleShape), contentAlignment = Alignment.Center) {
                Icon(Ic.CHECK, C.white, 12.dp)
            }
        }
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text(sec.title.inBase(), style = T.name.copy(color = if (open) C.ink else C.ink2), maxLines = 2)
            if (current && next != null) {
                Spacer(Modifier.height(3.dp))
                Box(Modifier.clip(RoundedCornerShape(10.dp)).background(tint).padding(horizontal = 8.dp, vertical = 2.dp)) {
                    Text(tr("Дальше: ", "Next: ") + kindName(next.kind), style = T.tiny.copy(color = C.white))
                }
            } else Text(if (finished) tr("Готово", "Done") else tr("Уроков: $secDone из $total", "Lessons: $secDone of $total"), style = T.tiny)
        }
    }
}

/** A lesson's kind in a word or two. */
fun kindName(k: LessonKind) = when (k) {
    LessonKind.WORDS -> tr("новые слова", "new words")
    LessonKind.GRAMMAR -> tr("правило", "a rule")
    LessonKind.LISTEN -> tr("на слух", "by ear")
    LessonKind.SPEAK -> tr("вслух", "aloud")
    LessonKind.STORY -> tr("фразы раздела", "phrases")
    LessonKind.DIALOG -> tr("диалог", "dialog")
    LessonKind.READING -> tr("чтение", "reading")
    else -> tr("урок", "lesson")
}

fun kindIcon(k: LessonKind) = when (k) {
    LessonKind.WORDS -> Ic.CARDS
    LessonKind.GRAMMAR -> Ic.TILES
    LessonKind.LISTEN -> Ic.EAR
    LessonKind.SPEAK -> Ic.MICP
    LessonKind.STORY -> Ic.BOOK
    LessonKind.READING -> Ic.BOOK
    else -> Ic.LETTER
}

/** What a lesson is, in full: its words, its rule, its story. */
fun planLabel(course: app.echoling.domain.Course, c: Chapter, plan: LessonPlan): String = when (plan.kind) {
    LessonKind.WORDS -> plan.words.mapNotNull { course.word(it)?.w }.joinToString(", ")
    LessonKind.GRAMMAR -> course.grammar(plan.grammar!!)?.title?.inBase().orEmpty()
    LessonKind.LISTEN -> tr("Слушай и узнавай слова и фразы раздела", "Hear the section's words and phrases and pick them out")
    LessonKind.SPEAK -> tr("Скажи слова и фразы раздела вслух", "Say the section's words and phrases aloud")
    LessonKind.STORY -> tr("Фразы раздела ещё раз – и проверка", "The section's phrases once more, then a check")
    LessonKind.READING -> c.reading?.title?.inBase().orEmpty().ifEmpty { tr("Текст из слов главы – прочитай и послушай", "A text of the chapter's words to read and hear") }
    else -> c.dialog?.title?.inBase().orEmpty()
}

fun levelTint(level: String) = when (level) { "A1" -> C.moss; "A2" -> C.dew; "B1" -> C.rose; "B2" -> C.gold; else -> C.moss2 }

/** A chapter's emblem: a disc washed in its level's colour, the picture in the middle, a ring that fills as lessons are done. */
@Composable
fun Medallion(c: app.echoling.domain.Chapter, done: Int, total: Int, gold: Boolean, open: Boolean, current: Boolean, size: androidx.compose.ui.unit.Dp) {
    val tint = levelTint(c.level)
    val n = c.id.drop(1).toIntOrNull() ?: 1
    val ring = if (gold) C.gold else tint
    val track = C.paper3
    Box(Modifier.size(size), contentAlignment = Alignment.Center) {
        androidx.compose.foundation.Canvas(Modifier.size(size)) {
            val sw = size.toPx() * 0.055f
            val inset = sw / 2
            val arcSize = androidx.compose.ui.geometry.Size(this.size.width - sw, this.size.height - sw)
            if (done > 0) drawArc(track, 0f, 360f, false, androidx.compose.ui.geometry.Offset(inset, inset), arcSize, style = androidx.compose.ui.graphics.drawscope.Stroke(sw))
            if (total > 0 && done > 0) drawArc(ring, -90f, 360f * done.coerceAtMost(total) / total, false, androidx.compose.ui.geometry.Offset(inset, inset), arcSize,
                style = androidx.compose.ui.graphics.drawscope.Stroke(sw, cap = androidx.compose.ui.graphics.StrokeCap.Round))
        }
        // a round button standing on its own darker edge, like the lesson stops of a game path
        val face = when {
            gold -> lerp(C.card, C.gold, .45f)
            done >= total && total > 0 -> lerp(C.card, tint, .42f)
            open -> lerp(C.card, tint, .22f)
            else -> C.paper3
        }
        val lip = androidx.compose.ui.graphics.lerp(face, androidx.compose.ui.graphics.Color.Black, .16f)
        Box(
            Modifier.size(size * 0.8f)
                .drawBehind { drawCircle(lip, this.size.minDimension / 2, center.copy(y = center.y + 6.dp.toPx())) }
                .clip(CircleShape).background(face)
                .border(if (current) 3.dp else 0.dp, if (current) tint else androidx.compose.ui.graphics.Color.Transparent, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Pic("chap_$n", Modifier.size(size * 0.56f).alpha(if (open) 1f else 0.5f), filter = if (open) null else GREY)
        }
        if (gold) Box(Modifier.align(Alignment.TopEnd).size(size * 0.24f).clip(CircleShape).background(C.gold).border(2.dp, C.card, CircleShape), contentAlignment = Alignment.Center) {
            Icon(Ic.CHECK, C.white, size * 0.13f)
        }
    }
}

/** Where a new level of the course begins on the map. */
@Composable
private fun LevelHeader(level: String) {
    val (ru, en) = when (level) {
        "A1" -> "Первые шаги" to "First steps"
        "A2" -> "Повседневные дела" to "Everyday life"
        "B1" -> "Сам по себе" to "On your own"
        "B2" -> "Свободный разговор" to "Talking freely"
        else -> "Почти как свой" to "Almost a local"
    }
    Row(Modifier.fillMaxWidth().clickable { Ui.level = level }.padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.clip(RoundedCornerShape(10.dp)).background(levelTint(level)).padding(horizontal = 10.dp, vertical = 4.dp)) {
            Text(level, style = T.uiM.copy(color = C.white))
        }
        Spacer(Modifier.width(10.dp))
        Text(tr(ru, en), style = T.h3)
        Spacer(Modifier.width(10.dp))
        Box(Modifier.weight(1f).height(1.dp).background(C.edge))
        Spacer(Modifier.width(8.dp))
        Icon(Ic.RIGHT, C.ink2, 16.dp)
    }
}

/** A level: its exam, which opens all its chapters, and starting over from it when a test opened too much. */
@Composable
fun BoxScope.LevelSheet(w: World, store: Store) {
    val ctx = LocalContext.current
    val lv = Ui.level
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    var ask by remember(lv) { mutableStateOf(false) }
    Sheet(lv != null && course != null, { Ui.level = null }, scroll = true) {
        if (lv == null || course == null) return@Sheet
        val p = w.progress
        val chs = course.chapters.filter { it.level == lv }
        val done = chs.count { doneIn(course, it, p) >= course.lessons(it).size }
        val back = app.echoling.domain.Engine.openedByTest(course, p, lv)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.clip(RoundedCornerShape(10.dp)).background(levelTint(lv)).padding(horizontal = 12.dp, vertical = 6.dp)) {
                Text(lv, style = T.h3.copy(color = C.white))
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(tr("Уровень $lv", "Level $lv"), style = T.title)
                Text(tr("Глав пройдено: $done из ${chs.size}", "Chapters done: $done of ${chs.size}"), style = T.small)
            }
        }
        Spacer(Modifier.height(14.dp))
        Text(
            if (done >= chs.size) tr("Уровень пройден. Экзамен – чтобы проверить себя.", "The level is done. Take the test to check yourself.")
            else tr("Знаешь этот уровень? Сдай экзамен – и откроются все его главы.", "Know this level already? Pass the test and all its chapters open."),
            style = T.small,
        )
        Spacer(Modifier.height(8.dp))
        Btn(tr("Экзамен уровня $lv", "Level $lv test"), Modifier.fillMaxWidth(), color = levelTint(lv)) {
            Ui.level = null
            Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).levelTest(lv))
        }
        // a placement test or chapter tests opened more than the learner wants to skip
        if (back > 0) {
            Spacer(Modifier.height(18.dp))
            Text(tr("Тест открыл слишком много?", "Did a test open too much?"), style = T.h3)
            Spacer(Modifier.height(4.dp))
            Text(
                if (!ask) tr("Глав, открытых тестом с уровня $lv и дальше: $back. Их можно закрыть и пройти урок за уроком. Слова и питомцы останутся.",
                    "Chapters a test opened from $lv on: $back. Close them and take them lesson by lesson. Your words and pets stay.")
                else tr("Закрыть главы с уровня $lv ($back)? Пройденное уроками останется пройденным.", "Close $back chapters from $lv on? Chapters done lesson by lesson stay done."),
                style = T.small,
            )
            Spacer(Modifier.height(8.dp))
            if (!ask) Ghost(tr("Начать с уровня $lv", "Start from $lv"), Modifier.fillMaxWidth()) { ask = true }
            else Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Ghost(tr("Отмена", "Cancel"), Modifier.weight(1f)) { ask = false }
                Btn(tr("Закрыть главы", "Close them"), Modifier.weight(1f), color = C.wrong) {
                    store.update { cur -> cur.copy(courses = cur.courses + (lang to app.echoling.domain.Engine.startFrom(course, cur.progress, lv))) }
                    ask = false; Ui.level = null
                    Ui.toast = tr("Главы закрыты – начинаем с уровня $lv", "Chapters closed: starting from $lv")
                }
            }
        }
    }
}

@Composable
private fun Label(title: String, level: String, done: Int, total: Int, gold: Boolean, current: Boolean, modifier: Modifier, align: TextAlign) {
    Column(modifier.padding(horizontal = 8.dp), horizontalAlignment = if (align == TextAlign.End) Alignment.End else Alignment.Start) {
        Box(
            Modifier.clip(RoundedCornerShape(12.dp)).background(if (gold) C.gold else if (current) C.moss else C.card)
                .border(2.dp, if (gold || current) androidx.compose.ui.graphics.Color.Transparent else C.frame, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 7.dp),
        ) { Text(title, style = T.name.copy(color = if (gold || current) C.white else C.ink), textAlign = align) }
        Spacer(Modifier.height(4.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            for (k in 0 until total) Box(Modifier.size(width = 12.dp, height = 6.dp).clip(CircleShape).background(if (k < done) C.moss else C.paper3))
        }
        Text(level, style = T.tiny)
    }
}

/** A chapter: its sections, and the test that passes it at once. */
@Composable
fun BoxScope.ChapterSheet(w: World, store: Store) {
    val ctx = LocalContext.current
    val id = Ui.chapter
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    Sheet(id != null && course != null, { Ui.chapter = null }, scroll = true) {
        val c = course?.chapter(id ?: "") ?: return@Sheet
        val plans = course.lessons(c)
        val p = w.progress
        val done = doneIn(course, c, p)
        val next = nextPlan(course, p)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Medallion(c, done, plans.size, c.id in p.gold, true, false, 76.dp)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(c.title.inBase(), style = T.title)
                Text("${c.level} · ${c.words.size} " + tr("слов", "words") + " · ${plans.size} " + tr("уроков", "lessons"), style = T.small)
            }
        }
        Spacer(Modifier.height(10.dp))
        course.sections(c).forEach { sec ->
            val (secDone, current) = secState(sec, done, next, c)
            Row(
                Modifier.fillMaxWidth().padding(vertical = 4.dp).paper(12.dp).clickable { Ui.chapter = null; Ui.section = "${c.id}|${sec.key}" }.padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Pic(sec.pic, Modifier.size(40.dp))
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(sec.title.inBase(), style = T.uiM)
                    Text("${sec.words.size} " + tr("слов", "words") + " · " + tr("уроков: $secDone из ${sec.plans.size}", "lessons: $secDone of ${sec.plans.size}"), style = T.tiny)
                }
                if (secDone >= sec.plans.size) Icon(Ic.CHECK, C.right, 18.dp) else if (current) Icon(Ic.RIGHT, C.moss, 18.dp)
            }
        }
        Spacer(Modifier.height(12.dp))
        val finished = done >= plans.size
        Text(
            if (finished) tr("Сдай экзамен без ошибок – и вывеска станет золотой.", "Pass the test with no mistakes and the sign turns gold.")
            else tr("Уже знаешь это? Сдай экзамен – и глава откроется целиком.", "Know this already? Pass the test and the whole chapter opens."),
            style = T.small,
        )
        Spacer(Modifier.height(8.dp))
        Btn(tr("Экзамен главы", "Chapter test"), Modifier.fillMaxWidth(), color = if (finished) C.gold else C.moss) {
            Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).test(c))
        }
        // a chapter passed by a test, or long ago, can be taken lesson by lesson again (#63)
        if (done > 0) {
            var ask by remember(c.id) { mutableStateOf(false) }
            Spacer(Modifier.height(10.dp))
            if (!ask) Ghost(tr("Пройти главу заново", "Take the chapter again"), Modifier.fillMaxWidth()) { ask = true }
            else {
                Text(tr("Уроки главы начнутся сначала, а она станет следующей в пути. Слова, питомцы и пёрышки останутся.",
                    "The chapter's lessons start over and it becomes the next on the way. Your words, pets and feathers stay."), style = T.small)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Ghost(tr("Отмена", "Cancel"), Modifier.weight(1f)) { ask = false }
                    Btn(tr("Заново", "Start over"), Modifier.weight(1f)) {
                        store.update { cur -> cur.copy(courses = cur.courses + (lang to app.echoling.domain.Engine.restart(cur.progress, c.id))) }
                        ask = false; Ui.chapter = null
                        Ui.toast = tr("Глава снова ждёт тебя", "The chapter is waiting for you again")
                    }
                }
            }
        }
    }
}

/** A section: its lessons as a short trail – the done ones ticked, the next one lit, the rest waiting. */
@Composable
fun BoxScope.SectionSheet(w: World) {
    val ctx = LocalContext.current
    val ref = Ui.section
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    val c = ref?.let { course?.chapter(it.substringBefore('|')) }
    val sec = c?.let { course?.section(it, ref.substringAfter('|')) }
    // the buttons stay in sight under the list: a long section used to push them off the screen
    Sheet(ref != null && sec != null, { Ui.section = null; Ui.justDone = null }, scroll = true, footer = {
        if (course != null && c != null && sec != null) SectionButtons(w, course, c, sec)
    }) {
        if (course == null || c == null || sec == null) return@Sheet
        val p = w.progress
        val done = doneIn(course, c, p)
        val next = nextPlan(course, p)
        val reachable = done > 0 || next?.chapter == c.id || done >= course.lessons(c).size
        val tint = levelTint(c.level)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(72.dp).clip(CircleShape).background(lerp(C.card, tint, .22f)), contentAlignment = Alignment.Center) { Pic(sec.pic, Modifier.size(50.dp)) }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(c.title.inBase() + " · " + tr("раздел ${sec.n + 1} из ${course.sections(c).size}", "section ${sec.n + 1} of ${course.sections(c).size}"), style = T.tiny)
                Text(sec.title.inBase(), style = T.title)
                Text("${sec.words.size} " + tr("слов", "words") + " · ${sec.plans.size} " + tr("уроков", "lessons"), style = T.small)
                if ("${c.id}|${sec.key}" in p.passed) Text(tr("✓ Мини-экзамен сдан", "✓ Section test passed"), style = T.tiny.copy(color = C.right))
            }
        }
        Spacer(Modifier.height(12.dp))
        sec.plans.forEachIndexed { k, plan ->
            val isDone = plan.n < done
            val isNext = plan.n == done && reachable
            val can = plan.n <= done && reachable
            Row(
                Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(RoundedCornerShape(14.dp))
                    .background(if (isNext) lerp(C.card, tint, .16f) else androidx.compose.ui.graphics.Color.Transparent)
                    .alpha(if (can) 1f else 0.5f)
                    .clickable {
                        if (can) { Ui.section = null; Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).lesson(plan)) }
                        else Ui.toast = tr("Сначала пройди уроки выше – или сдай экзамен главы", "Finish the lessons above first, or take the chapter test")
                    }
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // a little trail: a stone per lesson with a line down to the next
                // the lesson just finished: its stone fills and the tick pops in a moment after the sheet opens
                val fresh = isDone && Ui.justDone == "${c.id}|${plan.n}"
                val pop = remember(fresh) { androidx.compose.animation.core.Animatable(if (fresh) 0f else 1f) }
                if (fresh) LaunchedEffect(Unit) {
                    kotlinx.coroutines.delay(450)
                    app.echoling.ui.kit.Sfx.play("pair")
                    pop.animateTo(1f, androidx.compose.animation.core.spring(dampingRatio = 0.45f, stiffness = 300f))
                }
                val v = pop.value
                Box(Modifier.size(46.dp).clip(CircleShape).background(if (isDone) lerp(C.paper3, lerp(C.card, tint, .45f), v.coerceIn(0f, 1f)) else if (isNext) tint else C.paper3), contentAlignment = Alignment.Center) {
                    if (isDone) Icon(Ic.CHECK, C.white, 20.dp, Modifier.graphicsLayer { scaleX = v; scaleY = v })
                    else Icon(kindIcon(plan.kind), if (isNext) C.white else C.ink2, 20.dp)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(kindName(plan.kind).replaceFirstChar { it.uppercase() }, style = T.uiM)
                    Text(planLabel(course, c, plan), style = T.small, maxLines = 2)
                }
            }
        }
    }
}

@Composable
private fun SectionButtons(w: World, course: app.echoling.domain.Course, c: app.echoling.domain.Chapter, sec: app.echoling.domain.Section) {
    val p = w.progress
    val done = doneIn(course, c, p)
    val next = nextPlan(course, p)
    val reachable = done > 0 || next?.chapter == c.id || done >= course.lessons(c).size
    val tint = levelTint(c.level)
    val first = sec.plans.firstOrNull { it.n == done }
    if (first != null && reachable) Btn(tr("Начать: ", "Start: ") + kindName(first.kind), Modifier.fillMaxWidth(), color = tint) {
        Ui.section = null
        Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).lesson(first))
    } else if (sec.plans.all { it.n < done }) {
        // the section is done: on to the next one (in this chapter or the next), the story can be replayed
        val secs = course.sections(c)
        val after = secs.getOrNull(sec.n + 1)?.let { c to it }
            ?: course.chapters.getOrNull(course.index(c.id) + 1)?.let { nc -> course.sections(nc).firstOrNull()?.let { nc to it } }
        if (after != null && nextPlan(course, p)?.let { it.chapter == after.first.id && it.section == after.second.key } == true)
            Btn(tr("Дальше: ", "Next: ") + after.second.title.inBase(), Modifier.fillMaxWidth(), color = tint) { Ui.justDone = null; Ui.section = "${after.first.id}|${after.second.key}" }
        Spacer(Modifier.height(8.dp))
        Ghost(tr("Повторить фразы раздела", "Go over the section's phrases"), Modifier.fillMaxWidth()) {
            Ui.section = null
            sec.plans.lastOrNull { it.kind == LessonKind.STORY }?.let { Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).lesson(it)) }
        }
    }
    SectionTest(w, course, c, sec, reachable && sec.plans.isNotEmpty() && done >= sec.plans.first().n)
}

/**
 * The section's mini test (#50): for the section in hand it counts its lessons done if passed; for one done, a check.
 * A section with too little in it for a test (a few words, no sentences) has none.
 */
@Composable
private fun SectionTest(w: World, course: app.echoling.domain.Course, c: app.echoling.domain.Chapter, sec: app.echoling.domain.Section, open: Boolean) {
    if (!open || sec.words.size + sec.plans.sumOf { it.sentences.size } < 6) return
    val inHand = doneIn(course, c, w.progress) <= sec.plans.last().n
    Spacer(Modifier.height(8.dp))
    Ghost(if (inHand) tr("Мини-экзамен: сдать раздел сразу", "Section test: pass it at once") else tr("Мини-экзамен раздела", "Section test"), Modifier.fillMaxWidth()) {
        Ui.section = null
        Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).sectionTest(c, sec))
    }
}

/** «Already know some?»: the placement test, offered while the course is young. */
@Composable
fun PlacementCard(course: app.echoling.domain.Course, w: World) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp).card(16.dp).clickable {
            Ui.start(app.echoling.domain.Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).placement())
        }.padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(app.echoling.ui.kit.Ic.COMPASS, C.moss, 28.dp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(tr("Уже знаешь язык?", "Know some already?"), style = T.h3)
            Text(tr("Тест на уровень, минут пять. Знакомые главы откроются сразу.", "A placement test, about five minutes. Chapters you know open at once."), style = T.small)
        }
        Icon(app.echoling.ui.kit.Ic.RIGHT, C.ink2, 20.dp)
    }
}
