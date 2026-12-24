package app.echoling.ui.shore

import app.echoling.ui.kit.tinted

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Abilities
import app.echoling.domain.Catalog
import app.echoling.domain.Course
import app.echoling.domain.Engine
import app.echoling.domain.LessonPlan
import app.echoling.domain.Maker
import app.echoling.domain.Progress
import app.echoling.domain.Studied
import app.echoling.domain.Talk
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.inBase
import app.echoling.domain.tr
import app.echoling.speech.Voice
import app.echoling.ui.Screen
import app.echoling.ui.Ui
import app.echoling.ui.kit.Bar
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Round
import app.echoling.ui.kit.Scene
import app.echoling.ui.kit.Shells
import app.echoling.ui.kit.Still
import app.echoling.ui.kit.T
import app.echoling.ui.kit.card
import app.echoling.ui.kit.frameOf
import kotlin.random.Random

/** Where the next lesson is: the first chapter not finished, at its first lesson not done. */
fun nextPlan(course: Course, p: Progress): LessonPlan? {
    for (c in course.chapters) {
        if (c.id in p.tested) continue
        val plans = course.lessons(c)
        val done = p.lessonsDone(c.id)
        if (done < plans.size) return plans[done]
    }
    return null
}

/** Is it night at the landing (pets asleep, the scene darker)? */
/** Where the team stands: just above the buttons. */
private const val LEADER_Y = 0.655f

fun night(): Boolean { val h = Abilities.hour(System.currentTimeMillis()); return h >= 22 || h < 6 }

@Composable
fun ShoreScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    val p = w.progress
    val st = remember(course, p) { course?.let { Studied(it, p) } }
    val dark = night() && !Still.on
    val today = store.today()
    var said by remember(st?.words?.size) { mutableStateOf(st?.let { Talk.line(it, Random(System.currentTimeMillis())) }) }
    var showMeaning by remember(said) { mutableStateOf(false) }
    val team = w.team
    Box(Modifier.fillMaxSize()) {
        Scene(w.sceneArt(lang)) {
            // the team: leader in the middle, companions either side, a little apart;
            // the leader drawn last, so a long-armed companion never covers it (#25)
            val places = listOf(0.5f to LEADER_Y, 0.23f to LEADER_Y + 0.005f, 0.77f to LEADER_Y + 0.005f)
            team.withIndex().sortedByDescending { it.index }.forEach { (j, pet) ->
                val (fx, fy) = places.getOrElse(j) { return@forEach }
                val size = w(if (j == 0) 0.32f else 0.24f)
                At(fx, fy, size) {
                    Box(Modifier.clickable { app.echoling.ui.kit.Sfx.play("chirp", 0.8f); Ui.pet = pet.id }) {
                        Critter(pet.species, frameOf(pet.stage, if (dark) Mood.SLEEP else if (j == 0) Mood.IDLE else Mood.SIG), size, flip = j == 2)
                    }
                }
            }
            // the leader's words
            val s = said
            if (s != null && team.isNotEmpty() && !dark) {
                Box(Modifier.offset(x(0.5f) - w(0.32f), y(LEADER_Y) - w(0.32f) - 56.dp)) {
                    Column(
                        Modifier.widthIn(max = w(0.64f)).card(16.dp, C.bubble).clickable {
                            showMeaning = !showMeaning; course?.let { Voice.say(s.text, it.head.tts) }
                        }.padding(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        Text(s.text, style = T.uiM, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        if (showMeaning) Text(s.meaning, style = T.tiny)
                    }
                }
            }
        }
        if (dark) Box(Modifier.fillMaxSize().background(Color(0x66101C33)))
        // top: language, flame, shells, help, settings
        Row(Modifier.fillMaxWidth().statusBarsPadding().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Row(
                Modifier.card(18.dp).clickable { Ui.langOpen = true }.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(Tongue.of(lang).title, style = T.uiM)
                Spacer(Modifier.width(4.dp))
                Icon(Ic.SWAP, C.ink2, 16.dp)
            }
            Spacer(Modifier.width(8.dp))
            Flame(w, today)
            Spacer(Modifier.weight(1f))
            Box(Modifier.clickable { Ui.shopOpen = true }) { Shells(w.shells) }
            Spacer(Modifier.width(8.dp))
            Round(Ic.GEAR, size = 40.dp) { Ui.go(Screen.Settings) }
        }
        // bottom: the note, the errands and the big button
        Column(Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(14.dp)) {
            FestBanner(w, lang, today)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip(Ic.LETTER, tr("Записка", "Note"), Modifier.weight(1f)) { Ui.noteOpen = true }
                Chip(Ic.STAR, tr("Задания", "Errands"), Modifier.weight(1f), badge = app.echoling.domain.Quest.ALL.any { q ->
                    q.key in w.quests.keys && q.key !in w.quests.claimed && q.progress(w, today) >= q.need
                }) { Ui.questsOpen = true }
                Chip(Ic.CHEST, tr("Лавка", "Shop"), Modifier.weight(1f)) { Ui.shopOpen = true }
            }
            Spacer(Modifier.height(10.dp))
            Continue(store, w, course, st)
        }
    }
}

/** While a festival of the language's country is on and its lesson not yet done: a ribbon above the errands, opening its sheet.
 *  Once done it goes away, so it no longer covers the pets. */
@Composable
private fun FestBanner(w: World, lang: String, today: Long) {
    val ctx = LocalContext.current
    val f = remember(lang, today) { app.echoling.domain.Festivals.on(app.echoling.domain.Festivals.of(ctx, lang), today) } ?: return
    if (app.echoling.domain.Festivals.key(lang, f.id, today) in w.fests) return
    Row(
        Modifier.fillMaxWidth().padding(bottom = 8.dp).tinted(C.gold, 16.dp).clickable { Ui.festOpen = true }.padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Ic.STAR, C.gold, 20.dp)
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text(f.title, style = T.uiM, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(tr("Праздник в городе · ", "Festival in town · ") + tr("урок на ${f.words.size} слов", "a ${f.words.size}-word lesson"), style = T.tiny, maxLines = 1)
        }
        Box(Modifier.size(8.dp).clip(CircleShape).background(C.wrong))
    }
}

@Composable
private fun Chip(ic: Ic, label: String, modifier: Modifier, badge: Boolean = false, onClick: () -> Unit) {
    Row(modifier.card(16.dp).clickable(onClick = onClick).padding(horizontal = 10.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(ic, C.ink, 18.dp)
        Spacer(Modifier.width(6.dp))
        Text(label, style = T.small.copy(color = C.ink), maxLines = 1)
        if (badge) { Spacer(Modifier.width(4.dp)); Box(Modifier.size(7.dp).clip(CircleShape).background(C.wrong)) }
    }
}

/** Seven small marks for the week: lit days, and the flame once enough are lit. */
@Composable
private fun Flame(w: World, today: Long) {
    val mon = Engine.monday(today)
    val target = Abilities.of(w).flameTarget
    val lit = mon in w.flames
    val days = (0..6).count { (w.days[mon + it]?.lessons ?: 0) > 0 }
    Row(Modifier.card(18.dp).clickable { Ui.questsOpen = true }.padding(start = 4.dp, end = 10.dp, top = 2.dp, bottom = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        Pic("ic_flame", Modifier.size(28.dp).alpha(if (lit) 1f else 0.4f))
        Text("$days/$target", style = T.uiM)
    }
}

@Composable
private fun Continue(store: Store, w: World, course: Course?, st: Studied?) {
    val ctx = LocalContext.current
    if (course == null) {
        Text(tr("Курс этого языка ещё готовится", "This language's course is still on its way"), style = T.small, modifier = Modifier.fillMaxWidth().card().padding(14.dp), textAlign = TextAlign.Center)
        return
    }
    val plan = nextPlan(course, w.progress)
    val today = w.day(store.today())
    val goal = w.settings.goal
    Column(Modifier.fillMaxWidth().card(20.dp)) {
      Column(Modifier.padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(tr("Сегодня ${today.minutes} из $goal мин", "Today ${today.minutes} of $goal min"), style = T.small, modifier = Modifier.weight(1f))
            val due = Engine.dueCount(w, course.lang, System.currentTimeMillis())
            // a tap starts the review right here (#54)
            if (due > 0) Text(tr("повторить $due →", "$due to review →"), style = T.small.copy(color = C.moss),
                modifier = Modifier.clip(androidx.compose.foundation.shape.RoundedCornerShape(50)).background(C.moss.copy(alpha = .12f))
                    .clickable { Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).review(15)) }.padding(horizontal = 10.dp, vertical = 4.dp))
        }
        Bar(today.minutes / goal.coerceAtLeast(1).toFloat(), Modifier.fillMaxWidth().padding(vertical = 8.dp))
        if (plan != null) {
            val c = course.chapter(plan.chapter)!!
            val sec = course.section(c, plan.section)
            val label = listOfNotNull(c.title.inBase(), sec?.title?.inBase(), app.echoling.ui.course.kindName(plan.kind)).joinToString(" · ")
            Text(label, style = T.tiny, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(6.dp))
            Btn(tr("Продолжить", "Continue"), Modifier.fillMaxWidth()) {
                Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).lesson(plan))
            }
        } else {
            Text(tr("Все главы пройдены! Повторяй и жди новых глав.", "All chapters done! Keep reviewing – more chapters are coming."), style = T.small)
            Spacer(Modifier.height(6.dp))
            Btn(tr("Повторение", "Review"), Modifier.fillMaxWidth()) {
                Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).review(15))
            }
        }
      }
    }
}

/** A pet's display name: its own name, else its word. */
fun petName(p: app.echoling.domain.Pet) = p.name.ifBlank { Catalog.of(p.species)?.word.orEmpty() }

/** How a name in other letters (木漏れ日, μεράκι) is said, or "" for one in Latin letters (#66). */
fun petSaid(s: app.echoling.domain.Species?) = s?.roman?.takeIf { it.isNotEmpty() && s.word.any { c -> c.code > 0x24F } }.orEmpty()

/** The same for a pet: only while it goes by its species' word. */
fun petSaid(p: app.echoling.domain.Pet) = if (p.name.isBlank()) petSaid(Catalog.of(p.species)) else ""

@Composable
fun Mark(text: String, on: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.clip(RoundedCornerShape(12.dp)).background(if (on) C.sage else C.paper2).border(1.dp, C.edge, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick).padding(horizontal = 12.dp, vertical = 6.dp),
    ) { Text(text, style = T.small.copy(color = C.ink)) }
}
