package app.echoling.ui.shore

import androidx.compose.foundation.layout.Box
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.clickable
import app.echoling.ui.kit.tinted
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Decks
import app.echoling.data.Store
import app.echoling.domain.Engine
import app.echoling.domain.Quest
import app.echoling.domain.Studied
import app.echoling.domain.Notes
import app.echoling.domain.World
import app.echoling.domain.base
import app.echoling.domain.tr
import app.echoling.speech.Voice
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.background
import app.echoling.ui.Ui
import kotlinx.coroutines.launch
import app.echoling.ui.Screen
import app.echoling.ui.kit.Bar
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Shells
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.card
import app.echoling.ui.kit.Section
import app.echoling.ui.kit.choice
import app.echoling.ui.kit.frameOf
import app.echoling.ui.kit.paper
import androidx.compose.ui.unit.sp

/**
 * The leader's note of the day (#22): a wish that fits the day, in the language, then a page of the country's history (#23),
 * the tip and one new word to take. On weekends, a longer letter: two pages of history.
 */
@Composable
fun BoxScope.NoteSheet(w: World, store: Store) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    val today = store.today()
    val weekend = Notes.tag(today) == "wkd"
    val book = remember(lang) { Notes.of(ctx, lang) }
    val wish = remember(today, lang) { Notes.wish(book, today, lang) }
    val facts = remember(today, lang) { listOfNotNull(Notes.fact(book, today, lang), if (weekend) Notes.fact(book, today + book.history.size / 2, lang) else null).distinct() }
    val newWord = remember(lang, w.progress) {
        course?.let { c -> val known = Studied(c, w.progress).words.map { it.id }.toSet(); c.chapters.flatMap { it.words }.firstOrNull { it.id !in known } }
    }
    var open by remember(today) { mutableStateOf(false) }
    Sheet(Ui.noteOpen, { Ui.noteOpen = false }, scroll = true) {
        val leader = w.leader
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (leader != null) Critter(leader.species, frameOf(leader.stage, Mood.SIG), 64.dp, breathe = false)
            Spacer(Modifier.width(10.dp))
            Text(if (weekend) tr("Письмо выходного дня", "A weekend letter") else tr("Записка дня", "Today's note"), style = T.title)
        }
        Spacer(Modifier.height(10.dp))
        if (wish != null) {
            // the wish in the language first: a tap reads it out and shows what it means
            Column(Modifier.fillMaxWidth().paper(14.dp).clickable { open = true; course?.let { Voice.say(wish.s, it.head.tts) } }.padding(16.dp)) {
                Text(wish.s, style = T.title.copy(fontSize = 22.sp))
                if (wish.r.isNotEmpty() && w.settings.showRoman) Text(wish.r, style = T.italic)
                if (open) Text(wish.mean(base()), style = T.body.copy(color = C.ink2), modifier = Modifier.padding(top = 4.dp))
                else Text(tr("Нажми – прочитаю вслух и переведу", "Tap – I'll read it out and translate"), style = T.tiny.copy(color = C.ink2), modifier = Modifier.padding(top = 4.dp))
            }
            // the phrase into «My words», to review like any card (#42)
            Text(tr("+ в «Мои слова»", "+ to «My words»"), style = T.small.copy(color = C.moss),
                modifier = Modifier.padding(top = 6.dp).clip(androidx.compose.foundation.shape.RoundedCornerShape(50)).background(C.moss.copy(alpha = .12f))
                    .clickable { Ui.noteOpen = false; Ui.addingBack = wish.mean(base()); Ui.adding = wish.s to "" }.padding(horizontal = 12.dp, vertical = 5.dp))
        }
        for (f in facts) {
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(tr("Знаешь ли ты?", "Did you know?"), style = T.h3, modifier = Modifier.weight(1f))
                if (f.year.isNotEmpty()) Text(f.year, style = T.tiny.copy(color = C.ink),
                    modifier = Modifier.clip(androidx.compose.foundation.shape.RoundedCornerShape(10.dp)).background(C.gold).padding(horizontal = 10.dp, vertical = 3.dp))
            }
            Column(Modifier.padding(top = 6.dp).fillMaxWidth().card(14.dp).padding(14.dp)) {
                Text(f.head(base()), style = T.uiM)
                Text(f.body(base()), style = T.body, modifier = Modifier.padding(top = 4.dp))
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(tr("Совет на сегодня", "Today's tip"), style = T.h3)
        Spacer(Modifier.height(6.dp))
        app.echoling.ui.practice.TodayTip(store, w)
        if (newWord != null) {
            Spacer(Modifier.height(12.dp))
            Text(tr("Новое словечко", "A new little word"), style = T.h3)
            Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                if (newWord.pic.isNotEmpty()) Pic("pic_${newWord.pic}", Modifier.size(44.dp))
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f).clickable { course?.let { Voice.say(newWord.w, it.head.tts) } }) {
                    Text(newWord.w, style = T.uiM)
                    Text(newWord.mean(base()).joinToString(", "), style = T.small)
                }
                Ghost(tr("Взять", "Take")) {
                    Decks.addMine(ctx, store, newWord.w, newWord.mean(base()).first(), "")
                    Ui.toast = tr("Слово в «Моих словах»", "Added to «My words»")
                }
            }
        }
    }
}

/** A festival: what it is, its words, and the festive lesson (the first each year brings feathers and the festive view). */
@Composable
fun BoxScope.FestSheet(w: World, store: Store) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val lang = w.settings.course
    val today = store.today()
    val f = androidx.compose.runtime.remember(lang, today) { app.echoling.domain.Festivals.on(app.echoling.domain.Festivals.of(ctx, lang), today) }
    Sheet(Ui.festOpen && f != null, { Ui.festOpen = false }, scroll = true) {
        f ?: return@Sheet
        val done = app.echoling.domain.Festivals.key(lang, f.id, today) in w.fests
        val course = androidx.compose.runtime.remember(lang) { app.echoling.data.Courses.get(ctx, lang) }
        // the town dressed for the festival, its name over it
        Box(Modifier.fillMaxWidth().height(190.dp).clip(androidx.compose.foundation.shape.RoundedCornerShape(20.dp)).background(C.sage)) {
            app.echoling.ui.kit.Pic(app.echoling.domain.Scenes.art(lang, "festival"), Modifier.fillMaxSize(), scale = androidx.compose.ui.layout.ContentScale.Crop)
            Box(Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Brush.verticalGradient(0.35f to androidx.compose.ui.graphics.Color.Transparent, 1f to androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.6f))))
            Text(f.dates, style = T.tiny.copy(color = C.ink), modifier = Modifier.align(Alignment.TopStart).padding(10.dp)
                .clip(androidx.compose.foundation.shape.RoundedCornerShape(10.dp)).background(C.gold).padding(horizontal = 10.dp, vertical = 4.dp))
            Column(Modifier.align(Alignment.BottomStart).padding(14.dp)) {
                if (f.own.isNotEmpty()) Text(f.own, style = T.title.copy(color = C.white))
                Text(f.title, style = T.uiM.copy(color = C.white))
            }
        }
        // the leader tells what the festival is
        Row(Modifier.padding(top = 12.dp).fillMaxWidth().card(16.dp, C.bubble).padding(start = 4.dp, end = 12.dp, top = 8.dp), verticalAlignment = Alignment.Bottom) {
            w.leader?.let { app.echoling.ui.kit.Critter(it.species, app.echoling.ui.kit.frameOf(it.stage, app.echoling.ui.kit.Mood.IDLE), 56.dp, breathe = false) }
            Text(f.text, style = T.small.copy(color = C.ink), modifier = Modifier.weight(1f).padding(start = 6.dp, bottom = 10.dp))
        }
        Spacer(Modifier.height(12.dp))
        Text(tr("Слова праздника", "The festival's words"), style = T.h3)
        Text(tr("Нажми на слово, чтобы услышать его.", "Tap a word to hear it."), style = T.tiny)
        val base = app.echoling.domain.base()
        for (pair in f.words.chunked(2)) Row(Modifier.fillMaxWidth().height(androidx.compose.foundation.layout.IntrinsicSize.Min).padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (wd in pair) Column(Modifier.weight(1f).fillMaxHeight().card(14.dp).clickable { course?.let { app.echoling.speech.Voice.say(wd.w, it.head.tts) } }.padding(10.dp)) {
                Text(wd.w, style = T.uiM.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), maxLines = 2)
                if (wd.r.isNotEmpty() && wd.r != wd.w) Text(wd.r, style = T.tiny, maxLines = 1)
                Text(wd.mean(base).firstOrNull().orEmpty(), style = T.small.copy(color = C.moss), maxLines = 2)
            }
            if (pair.size == 1) Spacer(Modifier.weight(1f))
        }
        Spacer(Modifier.height(14.dp))
        if (done) Text(tr("В этом году урок уже пройден – можно повторить просто так.", "Done this year – you can play it again just for fun."), style = T.small)
        else Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.weight(1f).tinted(C.gold, 14.dp).padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                app.echoling.ui.kit.Pic("ic_feather", Modifier.size(26.dp))
                Spacer(Modifier.width(6.dp))
                Text("+${app.echoling.domain.Festivals.FEATHERS}", style = T.uiM)
            }
            Row(Modifier.weight(1.6f).tinted(C.moss, 14.dp).padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                app.echoling.ui.kit.Pic(app.echoling.domain.Scenes.art(lang, "festival"), Modifier.size(30.dp).clip(androidx.compose.foundation.shape.RoundedCornerShape(8.dp)), scale = androidx.compose.ui.layout.ContentScale.Crop)
                Spacer(Modifier.width(8.dp))
                Text(tr("праздничный вид города", "festive town view"), style = T.small.copy(color = C.ink), maxLines = 2)
            }
        }
        Spacer(Modifier.height(10.dp))
        Btn(tr("Праздничный урок", "Festive lesson"), Modifier.fillMaxWidth()) {
            val course = app.echoling.data.Courses.get(ctx, lang) ?: return@Btn
            Ui.festOpen = false
            Ui.start(app.echoling.domain.Maker(course, w, kotlin.random.Random(System.nanoTime()), System.currentTimeMillis()).festival(f))
        }
    }
}

/** The week: the flame and three errands. */
@Composable
fun BoxScope.QuestSheet(w: World, store: Store) {
    val today = store.today()
    Sheet(Ui.questsOpen, { Ui.questsOpen = false }, scroll = true) {
        Text(tr("Эта неделя", "This week"), style = T.title)
        val mon = Engine.monday(today)
        Row(Modifier.padding(vertical = 10.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (d in 0..6) {
                val on = (w.days[mon + d]?.lessons ?: 0) > 0
                Pic("ic_flame", Modifier.size(34.dp).alpha(if (on) 1f else 0.25f))
            }
        }
        Text(tr("Огонёк недели загорается за ${app.echoling.domain.Abilities.of(w).flameTarget} дней занятий из семи. Недель с огоньком: ${w.flames.size}.",
            "The week's flame lights after ${app.echoling.domain.Abilities.of(w).flameTarget} days of study out of seven. Weeks lit: ${w.flames.size}."), style = T.small)
        if (w.rests > 0) Text(tr("Отдых огонька в запасе: ${w.rests}", "Flame rests in store: ${w.rests}"), style = T.small.copy(color = C.moss))
        Spacer(Modifier.height(14.dp))
        Text(tr("Задания недели", "The week's errands"), style = T.h3)
        for (k in w.quests.keys) {
            val q = Quest.of(k) ?: continue
            val got = q.progress(w, today)
            Column(Modifier.fillMaxWidth().padding(vertical = 6.dp).paper(12.dp).padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(q.title, style = T.ui, modifier = Modifier.weight(1f))
                    when {
                        k in w.quests.claimed -> Icon(Ic.CHECK, C.right, 20.dp)
                        got >= q.need -> Ghost("+${Engine.QUEST_SHELLS}") { app.echoling.ui.kit.Sfx.play("quest"); store.claim(k) }
                        else -> Text("$got/${q.need}", style = T.small)
                    }
                }
                Bar(got / q.need.toFloat(), Modifier.fillMaxWidth().padding(top = 6.dp))
            }
        }
        Spacer(Modifier.height(14.dp))
        Text(tr("Значки", "Badges"), style = T.h3)
        Text(tr("Бронза, серебро и золото – за каждую ступень пёрышки. Нажми на значок, чтобы узнать, как его получить.", "Bronze, silver and gold – feathers for each step. Tap a badge to see how to earn it."), style = T.small)
        for (b in app.echoling.domain.Badge.ALL) BadgeRow(w, store, b)
    }
}

private val BADGE_ICONS = mapOf(
    "words" to app.echoling.ui.kit.Ic.BOOK, "days" to app.echoling.ui.kit.Ic.HOURGLASS, "lessons" to app.echoling.ui.kit.Ic.PEN, "chapters" to app.echoling.ui.kit.Ic.COMPASS, "flames" to app.echoling.ui.kit.Ic.FLAME, "voice" to app.echoling.ui.kit.Ic.MICP, "ear" to app.echoling.ui.kit.Ic.EAR, "pets" to app.echoling.ui.kit.Ic.PAW, "stamps" to app.echoling.ui.kit.Ic.LETTER, "blitz" to app.echoling.ui.kit.Ic.BOLT, "cards" to app.echoling.ui.kit.Ic.CARDS, "fests" to app.echoling.ui.kit.Ic.STAR,
)

private val TIER_COLORS = listOf(androidx.compose.ui.graphics.Color(0xFFC98A4B), androidx.compose.ui.graphics.Color(0xFFA9B4BC), androidx.compose.ui.graphics.Color(0xFFE5A43A))

@Composable
private fun BadgeRow(w: World, store: Store, b: app.echoling.domain.Badge) {
    val tier = b.tier(w)
    val claimed = w.badges[b.key] ?: 0
    val v = b.value(w)
    val next = b.next(w)
    // a tap tells what the badge is for (#17)
    var open by androidx.compose.runtime.saveable.rememberSaveable(b.key) { androidx.compose.runtime.mutableStateOf(false) }
    Column(Modifier.fillMaxWidth().padding(vertical = 5.dp).card(14.dp).clickable { open = !open }.padding(10.dp)) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        // a medal in the tier's metal with the badge's picture; three little stars for the steps under it
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                Modifier.size(48.dp).clip(androidx.compose.foundation.shape.CircleShape)
                    .background(if (tier > 0) TIER_COLORS[tier - 1].copy(alpha = 0.28f) else C.paper3)
                    .border(3.dp, if (tier > 0) TIER_COLORS[tier - 1] else C.frame, androidx.compose.foundation.shape.CircleShape),
                contentAlignment = Alignment.Center,
            ) { app.echoling.ui.kit.Icon(BADGE_ICONS[b.key] ?: app.echoling.ui.kit.Ic.STAR, C.ink, 22.dp, Modifier.alpha(if (tier > 0) 1f else 0.35f)) }
            Row(Modifier.padding(top = 2.dp)) {
                for (k in 0..2) Text("★", style = T.tiny.copy(color = if (k < tier) TIER_COLORS[k] else C.frame))
            }
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(b.title, style = T.uiM)
            if (next != null) {
                Text("$v / $next", style = T.tiny)
                Bar(v / next.toFloat(), Modifier.fillMaxWidth().padding(top = 4.dp), if (tier > 0) TIER_COLORS[tier - 1] else C.moss)
            } else Text(tr("Все ступени пройдены", "Every step done"), style = T.tiny.copy(color = C.moss))
        }
        if (tier > claimed) {
            Spacer(Modifier.width(8.dp))
            Btn("+${(claimed until tier).sumOf { app.echoling.domain.Badge.REWARD[it] }}") { app.echoling.ui.kit.Sfx.play("badge"); store.claimBadge(b) }
        }
    }
    if (open) {
        Text(b.how, style = T.small, modifier = Modifier.padding(top = 8.dp))
        Text(tr("Ступени: ", "Steps: ") + b.tiers.joinToString(" · ") + tr(" · за ступень ", " · per step ") + app.echoling.domain.Badge.REWARD.joinToString(" / ") + tr(" пёрышек", " feathers"),
            style = T.tiny, modifier = Modifier.padding(top = 4.dp))
    }
    }
}

/** The shop: the town in other seasons and hours, and rests for the weekly flame. */
@Composable
fun BoxScope.ShopSheet(w: World, store: Store) {
    val lang = w.settings.course
    Sheet(Ui.shopOpen, { Ui.shopOpen = false }, scroll = true) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(tr("Лавка", "The shop"), style = T.title, modifier = Modifier.weight(1f))
            Shells(w.shells)
        }
        Section(tr("Виды города", "Views of the town"))
        Text(tr("Тот же город в другое время года. Купленный вид можно сменить в любой момент.", "The same town in another season. Switch between bought views any time."), style = T.small)
        if (w.coupon > 0) Text(tr("Купон от питомца: −${w.coupon}% на следующий вид", "A coupon from your pet: −${w.coupon}% off the next view"), style = T.small.copy(color = C.moss, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(Modifier.height(10.dp))
        val chosen = w.scene[lang].orEmpty()
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(bottom = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val kinds = listOf<app.echoling.domain.SceneKind?>(null) + app.echoling.domain.Scenes.ALL
            for (k in kinds) {
                val key = k?.key.orEmpty()
                val owned = k == null || "$lang/$key" in w.scenes
                val on = chosen == key || (k == null && app.echoling.domain.Scenes.of(chosen) == null)
                Column(
                    Modifier.width(92.dp).choice(if (on) C.sage else C.card, if (on) C.moss2 else C.frame).clickable {
                        when {
                            owned -> store.chooseScene(lang, key)
                            w.shells >= k!!.price * (100 - w.coupon) / 100 -> { app.echoling.ui.kit.Sfx.play("buy"); store.buyScene(lang, key) }
                            else -> Ui.toast = tr("Не хватает пёрышек", "Not enough feathers")
                        }
                    }.padding(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Pic(app.echoling.domain.Scenes.art(lang, key), Modifier.fillMaxWidth().height(118.dp).then(Modifier.paper(10.dp)),
                        scale = androidx.compose.ui.layout.ContentScale.Crop, align = androidx.compose.ui.BiasAlignment(0f, -0.4f))
                    Text(k?.title ?: tr("Лето", "Summer"), maxLines = 1, style = T.tiny.copy(color = C.ink, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), modifier = Modifier.padding(top = 4.dp))
                    Text(
                        when { on -> tr("сейчас", "on"); owned -> tr("есть", "yours"); else -> "${k!!.price * (100 - w.coupon) / 100}" },
                        style = T.tiny.copy(color = if (on || owned) C.moss else C.ink2),
                    )
                }
            }
        }
        Treats(w, store)
        WagerCard(w, store)
        PostcardsCard(w, store)
        Section(tr("Отдых огонька", "Flame rest"))
        Row(Modifier.fillMaxWidth().card(16.dp).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Pic("ic_flame", Modifier.size(40.dp))
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(tr("Если неделя не задастся, огонёк всё равно загорится.", "If a week falls short, its flame lights anyway."), style = T.small.copy(color = C.ink))
                Text(tr("Есть: ${w.rests} из ${app.echoling.domain.Scenes.REST_MAX}", "In store: ${w.rests} of ${app.echoling.domain.Scenes.REST_MAX}"), style = T.tiny)
            }
            Spacer(Modifier.width(8.dp))
            Btn("${app.echoling.domain.Scenes.REST_PRICE}", enabled = w.rests < app.echoling.domain.Scenes.REST_MAX) {
                if (w.shells >= app.echoling.domain.Scenes.REST_PRICE) { app.echoling.ui.kit.Sfx.play("buy"); store.buyRest() } else Ui.toast = tr("Не хватает пёрышек", "Not enough feathers")
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

/** Treats from the town's kitchen: the leader eats one at once. The name is the course's own word for it. */
@Composable
private fun Treats(w: World, store: Store) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val leader = w.leader ?: return
    val course = remember(lang) { app.echoling.data.Courses.get(ctx, lang) }
    val name = leader.name.ifBlank { app.echoling.domain.Catalog.of(leader.species)?.word.orEmpty() }
    Section(tr("Угощения", "Treats"))
    Text(tr("$name съест угощение сразу и подрастёт. Уровень $name: ${leader.level}", "$name eats a treat at once and grows. $name's level: ${leader.level}"), style = T.small)
    Spacer(Modifier.height(8.dp))
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(bottom = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        for (t in app.echoling.domain.Treats.ALL) {
            val word = course?.chapters?.asSequence()?.flatMap { it.words }?.firstOrNull { it.pic == t.pic }
            Column(
                Modifier.width(92.dp).choice(C.card, C.frame).clickable {
                    if (w.shells >= t.price) { app.echoling.ui.kit.Sfx.play("eat"); store.treat(t.pic); Ui.toast = tr("$name: +${t.food} к росту", "$name: +${t.food} growth") }
                    else Ui.toast = tr("Не хватает пёрышек", "Not enough feathers")
                }.padding(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Pic("pic_${t.pic}", Modifier.size(52.dp))
                Text(word?.w ?: t.pic, style = T.tiny.copy(color = C.ink, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), maxLines = 1, textAlign = TextAlign.Center)
                Text("${t.price}", style = T.tiny)
            }
        }
    }
}

/** Bet feathers on lighting this week's flame. */
@Composable
private fun WagerCard(w: World, store: Store) {
    val mon = app.echoling.domain.Engine.monday(store.today())
    Section(tr("Ставка на неделю", "The week's bet"))
    Row(Modifier.fillMaxWidth().card(16.dp).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Pic("ic_star", Modifier.size(40.dp))
        Spacer(Modifier.width(10.dp))
        Text(
            when {
                mon in w.flames -> tr("Огонёк этой недели уже горит. Ставку можно сделать в понедельник.", "This week's flame is already lit. Bet again on Monday.")
                w.wager == mon -> tr("Ставка сделана: зажги огонёк до воскресенья и получишь ${app.echoling.domain.Wager.WIN}.", "Bet placed: light the flame by Sunday to get ${app.echoling.domain.Wager.WIN}.")
                else -> tr("Поставь ${app.echoling.domain.Wager.STAKE} на то, что зажжёшь огонёк этой недели, – получишь ${app.echoling.domain.Wager.WIN}. Не выйдет – ставка сгорит.",
                    "Bet ${app.echoling.domain.Wager.STAKE} that you light this week's flame and get ${app.echoling.domain.Wager.WIN}. If not, the bet is lost.")
            }, style = T.small.copy(color = C.ink), modifier = Modifier.weight(1f),
        )
        if (w.wager != mon && mon !in w.flames) {
            Spacer(Modifier.width(8.dp))
            Btn("${app.echoling.domain.Wager.STAKE}") {
                if (w.shells >= app.echoling.domain.Wager.STAKE) store.bet() else Ui.toast = tr("Не хватает пёрышек", "Not enough feathers")
            }
        }
    }
}

/** Postcards from the town: one at random from those not yet in the album. */
@Composable
private fun PostcardsCard(w: World, store: Store) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val cards = remember(lang) { app.echoling.domain.Postcards.of(ctx, lang) }
    if (cards.isEmpty()) return
    val have = cards.count { "$lang/${it.id}" in w.postcards }
    Section(tr("Открытки", "Postcards"))
    Row(Modifier.fillMaxWidth().card(16.dp).clickable { Ui.shopOpen = false; Ui.go(Screen.Postcards) }.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Pic("ic_letter", Modifier.size(40.dp))
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(tr("Альбом: $have из ${cards.size}", "Album: $have of ${cards.size}"), style = T.uiM)
            Text(tr("Место, блюдо или обычай страны – с подписью на языке и фактом.", "A place, a dish or a custom – captioned in the language, with a fact."), style = T.tiny)
        }
        if (have < cards.size) {
            Spacer(Modifier.width(8.dp))
            Btn("${app.echoling.domain.Postcards.PRICE}") {
                if (w.shells < app.echoling.domain.Postcards.PRICE) Ui.toast = tr("Не хватает пёрышек", "Not enough feathers")
                else store.buyPostcard(lang, cards.map { it.id })?.let { app.echoling.ui.kit.Sfx.play("buy"); Ui.postcard = it; Ui.shopOpen = false; Ui.go(Screen.Postcards) }
            }
        }
    }
}

/**
 * Another language: its course read and its chapters cut off the main thread (up to the first one not finished),
 * then the switch; the rest of its chapters are cut in the background.
 */
private fun switchTo(ctx: android.content.Context, store: Store, code: String) {
    (ctx.applicationContext as app.echoling.App).scope.launch {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val p = store.now().courses[code]
            Courses.warm(ctx, code, { c, course -> p != null && (c.id in p.tested || p.lessonsDone(c.id) >= course.lessons(c).size) }, all = false)
        }
        store.switchCourse(code)
        Ui.home(app.echoling.ui.Tab.SHORE)
        launch(kotlinx.coroutines.Dispatchers.IO) { Courses.warm(ctx, code) }
    }
}

/** The languages: the ones begun (each with its own town, chapters and reviews; the pets are shared), and one more to begin. */
@Composable
fun BoxScope.LangSheet(w: World, store: Store) {
    val ctx = LocalContext.current
    Sheet(Ui.langOpen, { Ui.langOpen = false }, scroll = true) {
        val choices = app.echoling.ui.settings.courseChoices(ctx)
        val mine = choices.filter { it.code in w.courses.keys }
        val now = System.currentTimeMillis()
        Text(tr("Мои языки", "My languages"), style = T.title)
        Text(tr("У каждого языка свой город, свои главы и повторения. Питомцы у всех языков общие и едят всё выученное.",
            "Each language has its own town, chapters and reviews. The pets are shared and eat everything learned."), style = T.small)
        Spacer(Modifier.height(10.dp))
        for (t in mine) {
            val p = w.courses[t.code]!!
            // counted off the main thread: a course is a few megabytes of lessons, cut into sections on first use
            val counts by androidx.compose.runtime.produceState<Pair<Int, Int>?>(null, t.code, p) {
                value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                    Courses.get(ctx, t.code)?.let { course -> course.chapters.count { c -> c.id in p.tested || p.lessonsDone(c.id) >= course.lessons(c).size } to course.chapters.size }
                }
            }
            val chapters = counts?.first ?: 0
            val due = Engine.dueCount(w, t.code, now)
            val on = t.code == w.settings.course
            Row(
                Modifier.fillMaxWidth().padding(vertical = 4.dp).card(16.dp, if (on) C.sage else C.paper)
                    .clickable { Ui.langOpen = false; if (on) Ui.home(app.echoling.ui.Tab.SHORE) else switchTo(ctx, store, t.code) }.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                app.echoling.ui.settings.TownStrip(t.code, Modifier.size(84.dp, 56.dp).clip(RoundedCornerShape(12.dp)))
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(t.native, style = T.h3)
                    Text(t.hello, style = T.italic)
                    Text((if (counts == null) "" else tr("глав: $chapters из ${counts?.second}", "chapters: $chapters of ${counts?.second}")) +
                        if (due > 0) tr(" · повторить $due", " · $due to review") else "", style = T.tiny)
                }
                if (on) Icon(Ic.CHECK, C.moss, 22.dp)
            }
        }
        val others = choices.filter { it.code !in w.courses.keys }
        if (others.isNotEmpty()) {
            Spacer(Modifier.height(14.dp))
            Text(tr("Начать ещё один", "Begin another"), style = T.h3)
            Spacer(Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                for (pair in others.chunked(2)) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (t in pair) app.echoling.ui.settings.LangCard(t, Modifier.weight(1f)) {
                        Ui.langOpen = false; switchTo(ctx, store, t.code)
                        Ui.toast = tr("Новый город за рекой: ${t.title}", "A new town across the river: ${t.en}")
                    }
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}
