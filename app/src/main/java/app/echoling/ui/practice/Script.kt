package app.echoling.ui.practice

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.BoxScope
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Maker
import app.echoling.domain.ScriptData
import app.echoling.domain.Scripts
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.tr
import app.echoling.ui.Ui
import app.echoling.ui.kit.Bar
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.card
import app.echoling.ui.kit.tinted
import app.echoling.ui.lesson.GlyphDemo
import app.echoling.ui.lesson.SayButton
import kotlin.random.Random

/** How many new letters one lesson brings. */
private const val FRESH = 5

/** «Прописи»: the writing system of the course, group by group – kana, hangul letters, then the characters of the course's chapters. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScriptScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val d = remember(lang) { Scripts.of(ctx, lang) }
    val course = remember(lang) { Courses.get(ctx, lang) }
    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
            if (d == null || course == null) {
                TopBar(tr("Прописи", "Writing"), Tongue.of(lang).title) { Ui.back() }
                return@Column
            }
            val met = Scripts.count(w, lang)
            TopBar(tr("Прописи", "Writing"), "${Tongue.of(lang).title} · $met / ${d.all.size}") { Ui.back() }
            fun maker() = Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis())
            val next = Scripts.next(w, lang, d)
            LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    Column(Modifier.fillMaxWidth().tinted(C.moss, 20.dp).padding(14.dp)) {
                        if (next != null) {
                            val fresh = next.c.filter { !Scripts.met(w, lang, it) }.take(FRESH)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(fresh.joinToString(" "), style = T.big.copy(fontSize = 30.sp), modifier = Modifier.weight(1f), maxLines = 1)
                            }
                            Text(next.name, style = T.small.copy(color = C.ink))
                            Spacer(Modifier.height(10.dp))
                            Btn(tr("Учить новые знаки", "Learn new characters"), Modifier.fillMaxWidth()) { Ui.start(maker().script(d, fresh, next.name)) }
                        } else Text(tr("Все знаки курса пройдены!", "Every character of the course is done!"), style = T.h3)
                        if (met >= 4) {
                            Spacer(Modifier.height(8.dp))
                            Ghost(tr("Повторить знаки", "Review characters"), Modifier.fillMaxWidth()) { Ui.start(maker().scriptReview(d, 15)) }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(tr("Знак выучен, когда ты дважды его вспомнишь. Тогда в уроках исчезает транскрипция у слов, где все знаки знакомы.",
                            "A character is learned once you recall it twice. Then lessons drop the transcription from words whose characters you all know."), style = T.tiny)
                    }
                }
                items(d.groups, key = { it.id }) { g ->
                    Column(Modifier.fillMaxWidth().card(16.dp).padding(12.dp)) {
                        val known = g.c.count { Scripts.known(w, lang, it) }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(g.name, style = T.uiM, modifier = Modifier.weight(1f), maxLines = 1)
                            Text("$known/${g.c.size}", style = T.tiny)
                        }
                        Bar(known / g.c.size.toFloat(), Modifier.fillMaxWidth().padding(vertical = 6.dp))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            for (c in g.c) {
                                val k = Scripts.known(w, lang, c)
                                val m = Scripts.met(w, lang, c)
                                Box(
                                    Modifier.size(44.dp).then(if (k) Modifier.card(10.dp) else if (m) Modifier.tinted(C.moss, 10.dp) else Modifier.tinted(C.ink2, 10.dp))
                                        .clickable { Ui.glyph = c },
                                    contentAlignment = Alignment.Center,
                                ) { Text(c, style = T.h3.copy(color = if (m) C.ink else C.ink2, fontSize = 22.sp)) }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(24.dp)) }
            }
        }
        GlyphSheet(w, d, course?.head?.tts ?: "")
    }
}

/** One character: its stroke order playing, sound, meaning, words with it; write it. */
@Composable
private fun BoxScope.GlyphSheet(w: World, d: ScriptData?, tts: String) {
    val ctx = LocalContext.current
    val c = Ui.glyph
    val g = c?.let { d?.glyphs?.get(it) }
    Sheet(g != null, { Ui.glyph = null }, scroll = true) {
        g ?: return@Sheet
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            GlyphDemo(g, Modifier.size(200.dp).card(20.dp).padding(10.dp))
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(g.reading, style = T.big.copy(fontSize = 26.sp))
                Spacer(Modifier.width(10.dp))
                SayButton(c!!, tts, 40.dp)
            }
            app.echoling.ui.lesson.NoVoice(tts)
            if (g.meaning.isNotEmpty()) Text(g.meaning, style = T.body, textAlign = TextAlign.Center)
            if (g.on.isNotEmpty() || g.kun.isNotEmpty()) Text(listOfNotNull(g.on.takeIf { it.isNotEmpty() }?.let { tr("он: ", "on: ") + it }, g.kun.takeIf { it.isNotEmpty() }?.let { tr("кун: ", "kun: ") + it }).joinToString("   "), style = T.small)
            Text(tr("Черт: ${g.s.size}", "Strokes: ${g.s.size}"), style = T.tiny)
        }
        for (e in g.ex) Row(Modifier.fillMaxWidth().padding(top = 8.dp).tinted(C.moss, 12.dp).clickable { app.echoling.speech.Voice.say(e.w, tts) }.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(e.w, style = T.uiM)
            Spacer(Modifier.width(8.dp))
            Text(listOf(e.r, e.t[app.echoling.domain.base()].orEmpty()).filter { it.isNotEmpty() }.joinToString(" · "), style = T.small)
        }
        Spacer(Modifier.height(12.dp))
        Btn(tr("Написать", "Write it"), Modifier.fillMaxWidth()) {
            val course = Courses.get(ctx, w.settings.course) ?: return@Btn
            Ui.glyph = null
            Ui.start(Maker(course, w, Random(System.nanoTime()), System.currentTimeMillis()).glyph(d!!, c!!))
        }
    }
}
