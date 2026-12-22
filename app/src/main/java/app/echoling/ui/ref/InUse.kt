package app.echoling.ui.ref

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.echoling.data.Courses
import app.echoling.domain.Cutter
import app.echoling.domain.InUse
import app.echoling.domain.Keys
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
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.Wrap
import app.echoling.ui.lesson.NoVoice
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** The studied words in sentences of the course, the newest first, the word marked in each: a tap reads a sentence aloud and shows what it means (#61). */
@Composable
fun InUseScreen(w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) } ?: return
    // a big course has thousands of sentences to look through: off the main thread
    val all by produceState<List<InUse>?>(null, course, w.progress) {
        value = withContext(Dispatchers.Default) { Cutter.uses(course, Studied(course, w.progress)).reversed() }
    }
    // some words of the course stand in no sentence of it: the count says so instead of hiding it
    val known = remember(course, w.progress) { Studied(course, w.progress).words.distinctBy { it.id }.size }
    LaunchedEffect(Unit) { Voice.init(ctx) }
    var q by remember { mutableStateOf("") }
    var weak by remember { mutableStateOf(false) }
    val open = remember(lang) { mutableStateMapOf<String, Boolean>() }
    val now = System.currentTimeMillis()
    val list = all.orEmpty().filter { u ->
        val wd = u.word
        (q.isBlank() || wd.w.contains(q, true) || wd.r.contains(q, true) || wd.k.contains(q, true) || wd.mean(base()).any { it.contains(q, true) }) &&
            (!weak || (strength(w, Keys.word(lang, wd.id), now) ?: 0f) < 0.8f)
    }
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
        TopBar(tr("Слова в предложениях", "Words in sentences"), all?.let { tr("Слов: ${it.size} из $known", "Words: ${it.size} of $known") }.orEmpty()) { Ui.back() }
        Field(q, { q = it }, tr("Поиск на обоих языках", "Search in both languages"), Modifier.fillMaxWidth())
        Wrap(Modifier.padding(vertical = 8.dp), gap = 6.dp) {
            Chip(tr("Все", "All"), !weak) { weak = false }
            Chip(tr("Шаткие", "Shaky"), weak) { weak = true }
        }
        Text(tr("Нажми на предложение – услышишь его и увидишь перевод", "Tap a sentence to hear it and see what it means"), style = T.tiny)
        NoVoice(course.head.tts)
        if (all != null && list.isEmpty()) Text(if (all!!.isEmpty()) tr("Предложения появятся здесь после первых уроков.", "Sentences appear here after the first lessons.")
            else tr("Ничего не нашлось.", "Nothing found."), style = T.small, modifier = Modifier.padding(top = 12.dp))
        LazyColumn(Modifier.fillMaxSize().padding(top = 6.dp)) {
            items(list, key = { it.word.id }) { u ->
                val wd = u.word
                Column(Modifier.fillMaxWidth().padding(bottom = 18.dp)) {
                    Row(Modifier.fillMaxWidth().clickable { Ui.word = wd.id }.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Hold(strength(w, Keys.word(lang, wd.id), now))
                        Spacer(Modifier.width(10.dp))
                        Text(wd.w, style = T.h3)
                        Spacer(Modifier.width(10.dp))
                        Text(wd.mean(base()).take(2).joinToString(", "), style = T.small, maxLines = 1, modifier = Modifier.weight(1f))
                    }
                    // a rule in the margin, as in a notebook: these lines belong to the word above
                    Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                        Box(Modifier.padding(start = 4.dp).width(2.dp).fillMaxHeight().clip(CircleShape).background(C.edge))
                        Column(Modifier.weight(1f).padding(start = 14.dp)) {
                            for ((l, form) in u.lines) {
                                val key = wd.id + "|" + l.s
                                Column(Modifier.fillMaxWidth().clickable { open[key] = !(open[key] ?: false); Voice.say(l.s, course.head.tts) }.padding(vertical = 5.dp)) {
                                    val at = remember(key) { Cutter.spot(l.s, form) }
                                    Text(buildAnnotatedString {
                                        append(l.s)
                                        if (at != null) addStyle(SpanStyle(color = C.moss, fontWeight = FontWeight.Bold), at.first, at.last + 1)
                                    }, style = T.ui.copy(fontSize = 17.sp, lineHeight = 23.sp))
                                    if (l.r.isNotEmpty() && w.settings.showRoman) Text(l.r, style = T.tiny)
                                    if (open[key] == true) Text(l.t.inBase(), style = T.small.copy(color = C.ink2))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
