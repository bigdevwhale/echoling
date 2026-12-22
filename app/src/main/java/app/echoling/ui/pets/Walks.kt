package app.echoling.ui.pets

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Pet
import app.echoling.domain.Tongue
import app.echoling.domain.WalkFind
import app.echoling.domain.Walks
import app.echoling.domain.World
import app.echoling.domain.base
import app.echoling.domain.tr
import app.echoling.ui.Screen
import app.echoling.ui.Ui
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Section
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.card
import app.echoling.ui.kit.tinted
import app.echoling.ui.kit.Chip
import app.echoling.ui.kit.Wrap
import app.echoling.ui.lesson.NoVoice
import app.echoling.ui.lesson.SayButton
import androidx.compose.runtime.mutableStateOf
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.frameOf
import app.echoling.ui.shore.petName
import kotlinx.coroutines.delay

/** The clock, ticking every half minute: enough for «back in 2 h 10 min». */
@Composable
fun clock(): Long {
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) { while (true) { delay(30_000); now = System.currentTimeMillis() } }
    return now
}

fun left(ms: Long): String {
    val min = ((ms + 59_999) / 60_000).coerceAtLeast(1)
    return when {
        min < 60 -> tr("$min мин", "$min min")
        min % 60 == 0L -> tr("${min / 60} ч", "${min / 60} h")
        else -> tr("${min / 60} ч ${min % 60} мин", "${min / 60} h ${min % 60} min")
    }
}

/** Opens the find: its sheet over whatever is on screen. */
fun showFind(lang: String, f: WalkFind) { Ui.find = "$lang/${f.id}" }

/** On the pets page: who is out, who is back, the way to the finds. */
@Composable
fun WalksBlock(w: World, store: Store) {
    val now = clock()
    val home = w.pets.filter { it.team == 0 }
    val brought = w.finds.count { it.key.isNotEmpty() }
    Column(Modifier.fillMaxWidth().tinted(C.moss, 16.dp).padding(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(tr("Прогулки", "Walks"), style = T.uiM)
                Text(tr("Питомцы, которые сидят дома, раз в день могут погулять по городку и принести оттуда выражение, рецепт или слух.",
                    "Pets at home can walk the language's town once a day and bring back a saying, a recipe or some gossip."), style = T.tiny)
            }
            if (brought > 0) Spacer(Modifier.width(10.dp))
            if (brought > 0) Ghost(tr("Находки · $brought", "Finds · $brought")) { Ui.go(Screen.Finds) }
        }
        for (walk in w.walks) {
            val p = w.pets.firstOrNull { it.id == walk.pet } ?: continue
            Row(Modifier.fillMaxWidth().padding(top = 8.dp).card(14.dp).padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Critter(p.species, frameOf(p.stage, if (now >= walk.until) Mood.CHEER else Mood.IDLE), 44.dp, breathe = false)
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    Text(petName(p), style = T.ui)
                    Text(if (now >= walk.until) tr("Вернулся с прогулки!", "Back from the walk!")
                        else if (walk.lang != w.settings.course) tr("Гуляет: ${Tongue.of(walk.lang).title} · вернётся через ${left(walk.until - now)}", "Out in ${Tongue.of(walk.lang).title} · back in ${left(walk.until - now)}")
                        else tr("Гуляет по городку · вернётся через ${left(walk.until - now)}", "Out in ${Tongue.of(walk.lang).title} · back in ${left(walk.until - now)}"), style = T.tiny)
                }
                if (now >= walk.until) Btn(tr("Встретить", "Welcome")) {
                    val f = store.welcome(p.id)
                    if (f != null) showFind(walk.lang, f) else Ui.toast = tr("Всё в городе уже найдено – зато пёрышки: +${Walks.SHELLS}", "Everything in town is found – feathers though: +${Walks.SHELLS}")
                }
            }
        }
        val ctx = LocalContext.current
        val all = remember(w.settings.course) { Walks.of(ctx, w.settings.course) }
        if (all.isNotEmpty() && Walks.left(w, w.settings.course, all) == 0) Text(allFound(w.settings.course, all.size) + " " +
            tr("Нажми на питомца, который сидит дома, – его можно отправить в город другого языка.", "Tap a pet at home: it can go to another language's town."),
            style = T.tiny.copy(color = C.ink2), modifier = Modifier.padding(top = 6.dp))
        else if (w.walks.isEmpty() && home.isEmpty()) Text(tr("Сейчас все питомцы в команде. Отправь кого-нибудь домой – и он сможет гулять.", "Every pet is in the team now. Send one home and it can go for walks."),
            style = T.tiny.copy(color = C.ink2), modifier = Modifier.padding(top = 6.dp))
        else if (w.walks.isEmpty()) Text(tr("Нажми на питомца, который сидит дома, и отправь его гулять.", "Tap a pet at home and send it for a walk."), style = T.tiny.copy(color = C.ink2), modifier = Modifier.padding(top = 6.dp))
    }
}

/** Said when the town has nothing new left (#58): not a limit, everything is home already. */
private fun allFound(lang: String, n: Int) = tr("${Tongue.of(lang).title}: все находки собраны, $n из $n.", "${Tongue.of(lang).title}: every find is home, $n of $n.")

/** In a pet's card: the walk, when the pet may go or is out. */
@Composable
fun WalkButton(w: World, store: Store, p: Pet) {
    val now = clock()
    val walk = Walks.of(w, p.id)
    val ctx = LocalContext.current
    val all = remember(w.settings.course) { Walks.of(ctx, w.settings.course) }
    val spent = all.isNotEmpty() && Walks.left(w, w.settings.course, all) == 0
    when {
        walk != null && now >= walk.until -> Btn(tr("Встретить с прогулки", "Welcome it home"), Modifier.fillMaxWidth()) {
            val f = store.welcome(p.id)
            Ui.pet = null
            if (f != null) showFind(walk.lang, f) else Ui.toast = tr("Пёрышки: +${Walks.SHELLS}", "Feathers: +${Walks.SHELLS}")
        }
        walk != null -> Text(tr("Гуляет, вернётся через ${left(walk.until - now)}", "Out for a walk, back in ${left(walk.until - now)}"), style = T.small, modifier = Modifier.padding(vertical = 6.dp))
        p.team != 0 -> Text(tr("Гулять ходят питомцы, которые дома.", "Pets at home go for walks."), style = T.tiny, modifier = Modifier.padding(vertical = 6.dp))
        Walks.walkedToday(w, p.id, store.today()) -> Text(tr("Сегодня уже гулял, снова можно будет завтра.", "Had its walk today – again tomorrow."), style = T.tiny, modifier = Modifier.padding(vertical = 6.dp))
        spent -> Column(Modifier.fillMaxWidth()) {
            val towns = remember(w.finds, w.walks) { Walks.towns(w) { Walks.of(ctx, it) }.take(6) }
            Text(allFound(w.settings.course, all.size) + if (towns.isEmpty()) "" else " " + tr("Куда отправим?", "Where to now?"), style = T.small)
            Wrap(Modifier.padding(vertical = 8.dp), gap = 6.dp) {
                for (t in towns) Chip(t.title, false) {
                    store.walk(p.id, t.code)
                    Ui.toast = tr("${petName(p)} отправляется в город за рекой: ${t.title}. Вернётся через ${Walks.HOURS} ч.", "${petName(p)} is off across the river: ${t.title}. Back in ${Walks.HOURS} h.")
                }
            }
            Ghost(tr("Гулять здесь – только за пёрышками", "Stay in town – for feathers only"), Modifier.fillMaxWidth()) {
                store.walk(p.id)
                Ui.toast = tr("${petName(p)} ушёл гулять по городку. Вернётся через ${Walks.HOURS} ч.", "${petName(p)} is off to town, back in ${Walks.HOURS} h.")
            }
        }
        else -> Btn(tr("Отправить гулять · ${Walks.HOURS} ч", "Send for a walk · ${Walks.HOURS} h"), Modifier.fillMaxWidth()) {
            store.walk(p.id)
            Ui.toast = tr("${petName(p)} ушёл гулять по городку. Вернётся через ${Walks.HOURS} ч.", "${petName(p)} is off to town, back in ${Walks.HOURS} h.")
        }
    }
}

/** Everything walks brought, by kind; the language studied now first, others the pets have been to by their chips. */
@Composable
fun FindsScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val been = (listOf(w.settings.course) + w.finds.filter { it.key.isNotEmpty() }.map { it.key.substringBefore('/') }).distinct()
    var lang by remember { mutableStateOf(w.settings.course) }
    val all = remember(lang) { Walks.of(ctx, lang) }
    val have = w.finds.map { it.key }.toSet()
    val mine = all.filter { "$lang/${it.id}" in have }
    Column(Modifier.fillMaxSize().statusBarsPadding().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
        TopBar(tr("Находки", "Finds"), "${Tongue.of(lang).title} · ${mine.size} / ${all.size}") { Ui.back() }
        if (been.size > 1) Wrap(Modifier.padding(bottom = 8.dp), gap = 6.dp) { for (l in been) Chip(Tongue.of(l).title, l == lang) { lang = l } }
        if (mine.isEmpty()) Text(tr("Пока ничего нет. Отправь на прогулку питомца, который сидит дома.", "Nothing yet. Send a pet at home for a walk in town."), style = T.small)
        for (kind in Walks.KINDS) {
            val list = mine.filter { it.kind == kind }
            if (list.isEmpty()) continue
            Section(Walks.kindTitle(kind) + " · ${list.size} / ${all.count { it.kind == kind }}")
            for (f in list) Column(Modifier.fillMaxWidth().padding(vertical = 4.dp).card(14.dp).clickable { showFind(lang, f) }.padding(12.dp)) {
                Text(f.s, style = T.uiM)
                Text(f.sense(base()), style = T.tiny)
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** One find up close: said aloud, translated, explained; an idiom with its example. */
@Composable
fun BoxScope.FindSheet(w: World) {
    val ctx = LocalContext.current
    val key = Ui.find
    val lang = key?.substringBefore('/').orEmpty()
    val f = remember(key) { key?.let { k -> Walks.of(ctx, lang).firstOrNull { it.id == k.substringAfter('/') } } }
    val tts = remember(lang) { if (lang.isEmpty()) "en-US" else Courses.get(ctx, lang)?.head?.tts ?: "en-US" }
    Sheet(f != null, { Ui.find = null }, scroll = true) {
        f ?: return@Sheet
        Text(Walks.kindTitle(f.kind) + " · " + Tongue.of(lang).title, style = T.tiny.copy(color = C.moss))
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(f.s, style = T.title)
                if (f.r.isNotEmpty() && w.settings.showRoman) Text(f.r, style = T.italic)
            }
            SayButton(f.s, tts, 44.dp)
        }
        NoVoice(tts)
        if (f.m.isNotEmpty()) {
            Text(f.sense(base()), style = T.body, modifier = Modifier.padding(top = 4.dp))
            Text(tr("Дословно: ", "Word for word: ") + f.mean(base()), style = T.small.copy(color = C.ink2))
        } else Text(f.mean(base()), style = T.body.copy(color = C.ink2), modifier = Modifier.padding(top = 4.dp))
        Spacer(Modifier.height(10.dp))
        Text(f.about(base()), style = T.body)
        val ex = f.ex
        if (ex != null) {
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth().card(14.dp).padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.BULB, C.gold, 20.dp)
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    Text(ex.s, style = T.uiM)
                    if (ex.r.isNotEmpty() && w.settings.showRoman) Text(ex.r, style = T.italic)
                    Text(ex.t[base()] ?: ex.t.values.firstOrNull().orEmpty(), style = T.small)
                }
                SayButton(ex.s, tts, 36.dp)
            }
        }
        Spacer(Modifier.height(14.dp))
        // what the walk brought goes into the cards, with its example (#21); «My words» belong to the course studied now
        if (lang == w.settings.course) {
            Ghost(tr("В мои карточки", "To my cards"), Modifier.fillMaxWidth()) {
                Ui.find = null
                Ui.addingBack = f.sense(base())   // the sense, not the word-for-word (#38)
                Ui.adding = f.s to f.ex?.s.orEmpty()
            }
            Spacer(Modifier.height(8.dp))
        }
        Btn(tr("Спасибо!", "Thanks!"), Modifier.fillMaxWidth()) { Ui.find = null }
    }
}
