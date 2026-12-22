package app.echoling.ui.shore

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Postcards
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.base
import app.echoling.domain.tr
import app.echoling.ui.Ui
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.card
import app.echoling.ui.kit.paper
import app.echoling.ui.lesson.SayButton

/** The album of a language's postcards: the ones collected in colour, the rest as blank cards. */
@Composable
fun PostcardsScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val cards = remember(lang) { Postcards.of(ctx, lang) }
    val tts = remember(lang) { Courses.get(ctx, lang)?.head?.tts ?: "en-US" }
    val have = cards.count { "$lang/${it.id}" in w.postcards }
    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
            TopBar(tr("Открытки", "Postcards"), "${Tongue.of(lang).title} · $have / ${cards.size}") { Ui.back() }
            LazyVerticalGrid(GridCells.Fixed(3), Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(cards) { c ->
                    val owned = "$lang/${c.id}" in w.postcards
                    Column(Modifier.card(12.dp).clickable(enabled = owned) { Ui.postcard = c.id }.padding(6.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.fillMaxWidth().aspectRatio(0.8f).paper(8.dp), contentAlignment = Alignment.Center) {
                            if (owned) Pic("card_${lang}_${c.id}", Modifier.fillMaxSize(), scale = ContentScale.Crop)
                            else {
                                // a postcard on its way: its picture only as a pale grey ghost, an envelope over it
                                Pic("card_${lang}_${c.id}", Modifier.fillMaxSize(), scale = ContentScale.Crop, alpha = 0.16f,
                                    filter = androidx.compose.ui.graphics.ColorFilter.colorMatrix(androidx.compose.ui.graphics.ColorMatrix().apply { setToSaturation(0f) }))
                                app.echoling.ui.kit.Icon(app.echoling.ui.kit.Ic.LETTER, C.ink, 30.dp)
                            }
                        }
                        Text(if (owned) c.s else tr("ещё в пути", "on its way"), style = T.tiny.copy(color = if (owned) C.ink else C.faint), maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 4.dp))
                    }
                }
                item { Spacer(Modifier.height(24.dp)) }
            }
        }
        val open = cards.firstOrNull { it.id == Ui.postcard && "$lang/${it.id}" in w.postcards }
        Sheet(open != null, { Ui.postcard = null }, scroll = true) {
            if (open != null) {
                LaunchedEffect(open.id) { app.echoling.speech.Voice.init(ctx); app.echoling.speech.Voice.say(open.s, tts) }
                Pic("card_${lang}_${open.id}", Modifier.fillMaxWidth().aspectRatio(0.8f).paper(14.dp), scale = ContentScale.Crop)
                Spacer(Modifier.height(12.dp))
                Text(open.s, style = T.title)
                if (open.r.isNotEmpty() && w.settings.showRoman) Text(open.r, style = T.italic)
                Text(open.mean(base()), style = T.body.copy(color = C.ink2))
                Spacer(Modifier.height(8.dp))
                SayButton(open.s, tts, 44.dp, slow = true)
                app.echoling.ui.lesson.NoVoice(tts)
                Spacer(Modifier.height(10.dp))
                Text(open.fact[base()] ?: open.fact.values.firstOrNull().orEmpty(), style = T.body)
                Spacer(Modifier.height(12.dp))
                app.echoling.ui.kit.Btn(tr("Поделиться открыткой", "Share the postcard"), Modifier.fillMaxWidth()) {
                    Ui.postcard = null
                    Ui.share = app.echoling.ui.stats.ShareReq(app.echoling.ui.stats.CardKind.POSTCARD, postcard = open.id)
                }
            }
        }
    }
}
