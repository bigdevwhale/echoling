package app.echoling.ui.ref

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Keys
import app.echoling.domain.Maker
import app.echoling.domain.Studied
import app.echoling.domain.World
import app.echoling.domain.base
import app.echoling.domain.inBase
import app.echoling.domain.tr
import app.echoling.speech.Voice
import app.echoling.ui.Ui
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Chip
import app.echoling.ui.kit.Field
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.Wrap
import app.echoling.ui.kit.paper
import kotlin.random.Random

/** How well a card is held now: 0..1, or null if never studied. */
internal fun strength(w: World, key: String, now: Long): Float? = w.cards[key]?.recall(now)?.toFloat()

/** A small dot from pale to deep: how firmly the word sits. */
@Composable
internal fun Hold(f: Float?) {
    val c = when {
        f == null -> C.paper3
        f > 0.9f -> C.moss
        f > 0.7f -> C.gold
        else -> C.wrong
    }
    Spacer(Modifier.size(10.dp).clip(CircleShape).background(c))
}

/** Every word met so far, searchable both ways, with how firmly it is held. */
@Composable
fun WordsScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) } ?: return
    val st = remember(course, w.progress) { Studied(course, w.progress) }
    var q by remember { mutableStateOf("") }
    var weak by remember { mutableStateOf(false) }
    var hard by remember { mutableStateOf(Ui.wordsHard) }
    val now = System.currentTimeMillis()
    val list = st.words.distinctBy { it.id }.filter { wd ->
        val hit = q.isBlank() || wd.w.contains(q, true) || wd.r.contains(q, true) || wd.k.contains(q, true) || wd.mean(base()).any { it.contains(q, true) }
        val key = Keys.word(lang, wd.id)
        hit && (!weak || (strength(w, key, now) ?: 0f) < 0.8f) && (!hard || (w.cards[key]?.lapses ?: 0) >= 2 || (w.mistakes[key] ?: 0) >= 2)
    }
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
        TopBar(tr("Словарь", "Words"), tr("Выучено: ${st.words.size}", "Learned: ${st.words.size}")) { Ui.back() }
        Field(q, { q = it }, tr("Поиск на обоих языках", "Search in both languages"), Modifier.fillMaxWidth())
        Wrap(Modifier.padding(vertical = 8.dp), gap = 6.dp) {
            Chip(tr("Все", "All"), !weak && !hard) { weak = false; hard = false }
            Chip(tr("Шаткие", "Shaky"), weak) { weak = true; hard = false }
            Chip(tr("Трудные", "Hard"), hard, tint = C.wrong) { hard = true; weak = false }
        }
        if (hard) Text(tr("Слова, которые уже не раз забывались. Открой слово и придумай зацепку: картинку, созвучие, историю – что угодно своё.",
            "Words that slipped away more than once. Open one and make up a hook: an image, a sound-alike, a story – anything of your own."),
            style = T.small, modifier = Modifier.padding(bottom = 6.dp))
        if (st.words.isEmpty()) Text(tr("Слова появятся здесь после первого урока.", "Words appear here after the first lesson."), style = T.small)
        LazyColumn(Modifier.fillMaxSize()) {
            items(list, key = { it.id }) { wd ->
                Row(
                    Modifier.fillMaxWidth().clickable { Ui.word = wd.id }.padding(vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Hold(strength(w, Keys.word(lang, wd.id), now))
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(wd.w, style = T.uiM)
                        val sub = listOf(wd.k.takeIf { it != wd.w }.orEmpty(), wd.r).filter { it.isNotBlank() }.joinToString(" · ")
                        if (sub.isNotEmpty() && w.settings.showRoman) Text(sub, style = T.tiny)
                        w.hooks[Keys.word(lang, wd.id)]?.let { Row(verticalAlignment = Alignment.CenterVertically) { Icon(Ic.HOOK, C.gold, 11.dp); Spacer(Modifier.width(4.dp)); Text(it, style = T.tiny.copy(color = C.gold), maxLines = 1) } }
                    }
                    Text(wd.mean(base()).take(2).joinToString(", "), style = T.small, maxLines = 1, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

/** One word: spelling, reading, meanings, sentences it appears in, how firmly it is held. */
@Composable
fun BoxScope.WordSheet(w: World, store: Store) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    val id = Ui.word
    Sheet(id != null && course != null, { Ui.word = null }, scroll = true) {
        val c = course ?: return@Sheet
        val wd = c.word(id ?: "") ?: return@Sheet
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (wd.pic.isNotEmpty()) { Pic("pic_${wd.pic}", Modifier.size(64.dp)); Spacer(Modifier.width(12.dp)) }
            Column(Modifier.weight(1f)) {
                Text(wd.w, style = T.title)
                val sub = listOf(wd.k.takeIf { it != wd.w }.orEmpty(), wd.r, wd.g).filter { it.isNotBlank() }.joinToString(" · ")
                if (sub.isNotEmpty()) Text(sub, style = T.small)
            }
            Box(Modifier.size(48.dp).clip(CircleShape).background(C.moss).clickable { Voice.say(wd.w, c.head.tts) }, contentAlignment = Alignment.Center) {
                Icon(Ic.SPEAKER, C.white, 22.dp)
            }
        }
        Text(wd.mean(base()).joinToString(", "), style = T.body, modifier = Modifier.padding(top = 8.dp))
        val chapter = c.chapterOfWord(wd.id)
        val uses = chapter?.sentences.orEmpty().filter { s -> s.s.contains(wd.w, true) || (wd.k.isNotEmpty() && s.s.contains(wd.k)) }.take(3)
        if (uses.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            for (s in uses) Column(Modifier.fillMaxWidth().padding(vertical = 3.dp).paper(10.dp).clickable { Voice.say(s.s, c.head.tts) }.padding(10.dp)) {
                Text(s.s, style = T.ui)
                Text(s.mean(base()).firstOrNull().orEmpty(), style = T.tiny)
            }
        }
        val key = Keys.word(lang, wd.id)
        val card = w.cards[key]
        Spacer(Modifier.height(12.dp))
        var hook by remember(key) { mutableStateOf(w.hooks[key].orEmpty()) }
        Column(Modifier.fillMaxWidth().paper(12.dp).padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.HOOK, C.gold, 18.dp)
                Spacer(Modifier.width(6.dp))
                Text(tr("Моя зацепка", "My hook"), style = T.uiM)
            }
            Text(tr("Своя картинка или созвучие, чтобы слово не ускользало. Например: «perro» – пёс, который всех перерычит.",
                "Your own image or sound-alike so the word stays. E.g. «perro» – a dog that loves pears."), style = T.tiny, modifier = Modifier.padding(vertical = 4.dp))
            Field(hook, { hook = it }, tr("Придумай свою…", "Make up your own…"), Modifier.fillMaxWidth())
            if (hook.trim() != w.hooks[key].orEmpty()) Ghost(tr("Сохранить", "Save"), Modifier.fillMaxWidth().padding(top = 6.dp)) {
                store.hook(key, hook); Ui.toast = tr("Зацепка сохранена – покажу её, когда слово вернётся", "Hook saved – it'll show when the word comes back")
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(
            if (card == null) tr("Ещё не повторялось", "Not reviewed yet")
            else tr("Повторений: ${card.n}, срывов: ${card.lapses}. Помнится на ${(card.recall(System.currentTimeMillis()) * 100).toInt()}%",
                "Reviews: ${card.n}, lapses: ${card.lapses}. Recall now ${(card.recall(System.currentTimeMillis()) * 100).toInt()}%"),
            style = T.tiny,
        )
    }
}

/** All rules of the course so far: the note, the table, examples to hear; a drill on any rule. */
@Composable
fun GrammarScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) } ?: return
    val st = remember(course, w.progress) { Studied(course, w.progress) }
    var open by remember { mutableStateOf<String?>(null) }
    val known = st.grammar.map { it.id }.toSet()
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
        TopBar(tr("Правила", "Rules"), tr("Пройдено: ${known.size} из ${course.grammars.size}", "Done: ${known.size} of ${course.grammars.size}")) { Ui.back() }
        LazyColumn(Modifier.fillMaxSize()) {
            items(course.grammars, key = { it.second.id }) { (ch, g) ->
                val has = g.id in known
                Column(Modifier.fillMaxWidth().padding(vertical = 4.dp).paper(12.dp).clickable {
                    if (has) open = if (open == g.id) null else g.id
                    else Ui.toast = tr("Это правило откроется в главе «${ch.title.inBase()}»", "This rule opens in the chapter «${ch.title.inBase()}»")
                }.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Ic.TILES, if (has) C.ink else C.faint, 20.dp)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(g.title.inBase(), style = T.uiM.copy(color = if (has) C.ink else C.faint))
                            Text(ch.title.inBase() + " · " + ch.level, style = T.tiny)
                        }
                    }
                    if (open == g.id) {
                        Spacer(Modifier.height(8.dp))
                        Text(g.note.inBase(), style = T.body)
                        if (g.table.isNotEmpty()) Column(Modifier.padding(top = 8.dp)) {
                            g.table.forEachIndexed { i, row ->
                                Row(Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                                    row.forEach { cell -> Text(cell, style = if (i == 0) T.uiM else T.ui, modifier = Modifier.weight(1f)) }
                                }
                            }
                        }
                        for (e in g.examples) Column(Modifier.fillMaxWidth().padding(top = 6.dp).clickable { Voice.say(e.s, course.head.tts) }) {
                            Text(e.s, style = T.ui)
                            if (e.r.isNotEmpty() && w.settings.showRoman) Text(e.r, style = T.tiny)
                            Text(e.t.inBase(), style = T.tiny)
                        }
                        Spacer(Modifier.height(8.dp))
                        Ghost(tr("Потренировать", "Practise")) {
                            Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).grammarDrill(st, 8, only = g.id))
                        }
                    }
                }
            }
        }
    }
}
