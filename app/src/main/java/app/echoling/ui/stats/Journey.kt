package app.echoling.ui.stats

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Badge
import app.echoling.domain.Levels
import app.echoling.domain.Scripts
import app.echoling.domain.Stats
import app.echoling.domain.Tips
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.tr
import app.echoling.ui.Ui
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.card
import app.echoling.ui.kit.frameOf
import app.echoling.ui.shore.petName

/** «Мой путь», a tab of the pets screen: how far the learner has come, in pictures – each block can leave the app as a card. */
@Composable
fun Journey(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val today = store.today()
    val s = remember(w, lang, today) { Stats(w, lang, today, System.currentTimeMillis()) }
    val course = remember(lang) { Courses.get(ctx, lang) }
    run {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Hero(w, s)
            Block(tr("Календарь занятий", "Study calendar"), CardKind.YEAR) {
                Heatmap(s, 18, w.settings.goal, Modifier.fillMaxWidth())
                Row(Modifier.padding(top = 12.dp)) {
                    Num("${s.studyDays}", tr("дней с занятиями", "days studied"), Modifier.weight(1f))
                    Num("${s.streak}", tr("дней подряд", "day streak"), Modifier.weight(1f))
                    Num("${s.bestStreak}", tr("лучшая серия", "best streak"), Modifier.weight(1f))
                }
            }
            Block(tr("Минуты по неделям", "Minutes by week"), CardKind.WEEK) {
                val n = 12
                val labels = (n - 1 downTo 0).map { k -> app.echoling.domain.Engine.monday(today) - 7L * k }.map { d -> Stats.date(d).let { "${it.dayOfMonth} ${Stats.month(d)}" } }
                Columns(s.weeks(n), labels, Modifier.fillMaxWidth(), unit = tr("мин", "min"))
            }
            Block(tr("Слова в копилке", "Words collected"), CardKind.PROGRESS) {
                val curve = remember(s) { s.curve(60) }
                Row(verticalAlignment = Alignment.Bottom) {
                    Text("${curve.last()}", style = T.big.copy(color = C.ink))
                    Spacer(Modifier.width(8.dp))
                    val grew = curve.last() - curve.first()
                    if (grew > 0) Text(tr("+$grew за 60 дней", "+$grew in 60 days"), style = T.small.copy(color = C.moss), modifier = Modifier.padding(bottom = 6.dp))
                }
                Curve(curve, Modifier.padding(top = 6.dp))
                Row(Modifier.fillMaxWidth()) {
                    Text(Stats.date(today - 59).let { "${it.dayOfMonth} ${Stats.month(today - 59)}" }, style = T.tiny, modifier = Modifier.weight(1f))
                    Text(tr("сегодня", "today"), style = T.tiny)
                }
                Spacer(Modifier.height(14.dp))
                val (firm, mid, slip) = s.memory
                Text(tr("Как держатся слова курса", "How the course's words hold"), style = T.uiM)
                Spacer(Modifier.height(8.dp))
                PartsBar(listOf(
                    Triple(tr("крепко", "firm"), firm, Ramp.steps[3]),
                    Triple(tr("оседают", "settling"), mid, Ramp.steps[1]),
                    Triple(tr("ускользают", "slipping"), slip, C.paper3.let { if (C.dark) Color(0xFF6E665C) else Color(0xFFCFC6B8) }),
                ))
            }
            Block(tr("Навыки", "Skills"), null) {
                SkillBars(listOf(
                    tr("Уроков", "Lessons") to s.lessons,
                    tr("Повторений", "Reviews") to s.reviews,
                    tr("На слух", "By ear") to s.heard,
                    tr("Вслух", "Aloud") to s.spoke,
                    tr("Напечатано", "Typed") to s.typed,
                ).let { if (lang in Scripts.LANGS) it + (tr("Знаков", "Characters") to s.glyphs) else it })
                if (s.accuracy >= 0) Text(tr("Верных ответов: ${s.accuracy}%", "Right answers: ${s.accuracy}%"), style = T.small, modifier = Modifier.padding(top = 10.dp))
            }
            if (course != null) Block(tr("Лестница уровней", "The level ladder"), null) {
                val p = w.progress
                val here = Tips.level(course, p)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (lv in Tips.LEVELS) {
                        val chs = course.chapters.filter { it.level == lv }
                        val done = chs.count { c -> c.id in p.tested || p.lessonsDone(c.id) >= course.lessons(c).size }
                        val f = if (chs.isEmpty()) 0f else done.toFloat() / chs.size
                        Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(contentAlignment = Alignment.Center) {
                                Ring(f, Modifier.size(52.dp), if (f >= 1f) C.right else C.moss, width = 6.dp)
                                Text(lv, style = T.uiM.copy(color = if (lv == here) C.moss else C.ink, fontWeight = FontWeight.Bold))
                            }
                            Text(if (chs.isEmpty()) "–" else "$done/${chs.size}", style = T.tiny, modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                }
            }
            Block(tr("Питомцы", "Pets"), CardKind.TEAM) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (p in w.pets.sortedByDescending { it.food }.take(4)) Column(
                        Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).background(C.paper2).clickable { Ui.share = ShareReq(CardKind.PET, pet = p.id) }.padding(6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Critter(p.species, frameOf(p.stage, Mood.IDLE), 56.dp, breathe = false)
                        Text(petName(p), style = T.tiny.copy(color = C.ink), maxLines = 1)
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(top = 4.dp)) {
                            Ring(Levels.part(p.food), Modifier.size(34.dp), width = 4.dp)
                            Text("${p.level}", style = T.tiny.copy(color = C.ink, fontWeight = FontWeight.Bold))
                        }
                    }
                }
                Text(tr("Нажми на питомца – будет открытка с ним.", "Tap a pet for a card of it."), style = T.tiny, modifier = Modifier.padding(top = 8.dp))
            }
            Block(tr("Значки", "Badges"), CardKind.BADGES) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(contentAlignment = Alignment.Center) {
                        Ring(s.badgesEarned / s.badgesMax.toFloat(), Modifier.size(72.dp), C.gold)
                        Text("${s.badgesEarned}", style = T.h3)
                    }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(tr("ступеней из ${s.badgesMax}", "steps of ${s.badgesMax}"), style = T.uiM)
                        Text(Badge.ALL.filter { it.tier(w) > 0 }.joinToString(", ") { it.title }.ifEmpty { tr("Первые значки впереди", "The first badges are ahead") }, style = T.tiny, maxLines = 3)
                    }
                }
            }
            if (lang in Scripts.LANGS && s.glyphs > 0) Block(tr("Прописи", "Writing"), CardKind.WRITING) {
                val known = remember(w, lang) { Scripts.cached(lang)?.all?.filter { Scripts.met(w, lang, it) }.orEmpty() }
                Text(known.take(60).joinToString(" "), style = T.h3.copy(fontSize = 22.sp, lineHeight = 32.sp))
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

/** The top: the town, the team, the three numbers that matter, and «share». */
@Composable
private fun Hero(w: World, s: Stats) {
    val lang = w.settings.course
    Column(Modifier.fillMaxWidth().card(22.dp)) {
        Box(Modifier.fillMaxWidth().height(170.dp).clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))) {
            Pic(w.sceneArt(lang), Modifier.fillMaxSize(), scale = ContentScale.Crop, align = androidx.compose.ui.BiasAlignment(0f, 0.1f))
            Box(Modifier.fillMaxSize().background(Brush.verticalGradient(0.5f to Color.Transparent, 1f to C.card)))
            Row(Modifier.align(Alignment.BottomCenter), verticalAlignment = Alignment.Bottom) {
                w.team.forEachIndexed { i, p -> Critter(p.species, frameOf(p.stage, if (i == 0) Mood.CHEER else Mood.IDLE), if (i == 0) 100.dp else 74.dp, flip = i == 2) }
            }
        }
        Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
            Text(tr("${s.daysWith} ${app.echoling.domain.count(s.daysWith, "день", "дня", "дней", "day", "days").substringAfter(' ')} с языком", "${s.daysWith} days with the language"), style = T.title, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            Row {
                Num("${s.words}", tr("слов", "words"), Modifier.weight(1f), C.moss)
                Num("${s.minutes}", tr("минут", "minutes"), Modifier.weight(1f))
                Num("${s.flames}", tr("огоньков недели", "week flames"), Modifier.weight(1f), C.gold)
            }
            Spacer(Modifier.height(14.dp))
            app.echoling.ui.kit.Btn(tr("Поделиться открыткой", "Share a card"), Modifier.fillMaxWidth()) { Ui.share = ShareReq(CardKind.PROGRESS) }
        }
    }
}

@Composable
private fun Num(v: String, label: String, modifier: Modifier, color: Color = C.ink) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(v, style = T.title.copy(color = color), maxLines = 1)
        Text(label, style = T.tiny, textAlign = TextAlign.Center, maxLines = 2)
    }
}

/** A titled white card; with a share button when it has a card kind. */
@Composable
private fun Block(title: String, share: CardKind?, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxWidth().card(18.dp).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(title, style = T.h3, modifier = Modifier.weight(1f))
            if (share != null) Row(
                Modifier.clip(RoundedCornerShape(12.dp)).clickable { Ui.share = ShareReq(share) }.padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Ic.SHARE, C.moss, 18.dp)
                Spacer(Modifier.width(4.dp))
                Text(tr("Открытка", "Card"), style = T.small.copy(color = C.moss))
            }
        }
        Spacer(Modifier.height(12.dp))
        content()
    }
}
