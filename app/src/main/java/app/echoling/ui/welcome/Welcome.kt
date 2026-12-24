package app.echoling.ui.welcome

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Catalog
import app.echoling.domain.Maker
import app.echoling.domain.Species
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.tr
import app.echoling.speech.Voice
import app.echoling.ui.Tab
import app.echoling.ui.Ui
import app.echoling.ui.kit.Art
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Sfx
import app.echoling.ui.kit.Still
import app.echoling.ui.kit.T
import app.echoling.ui.kit.card
import app.echoling.ui.pets.abilityText
import app.echoling.ui.settings.courseChoices
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

private val TTS = mapOf(
    "de" to "de-DE", "en" to "en-US", "es" to "es-ES", "fr" to "fr-FR", "it" to "it-IT", "ja" to "ja-JP",
    "ko" to "ko-KR", "pt" to "pt-PT", "ru" to "ru-RU", "tr" to "tr-TR", "zh" to "zh-CN",
    "ar" to "ar-SA", "hi" to "hi-IN", "nl" to "nl-NL", "pl" to "pl-PL", "sv" to "sv-SE", "el" to "el-GR",
    "he" to "he-IL", "th" to "th-TH",
)
private const val STEPS = 4

/**
 * First run, in four steps over the river: the towns go by and their greetings float up; the pets are living words that grow
 * on what is learned; the language is chosen by ear (each greeting is spoken); and the first pet hatches from one of three eggs
 * of that town, saying its own word the way a baby does.
 */
@Composable
fun WelcomeScreen(store: Store, @Suppress("UNUSED_PARAMETER") w: World) {
    val ctx = LocalContext.current
    val langs = remember { courseChoices(ctx) }
    var step by rememberSaveable { mutableIntStateOf(0) }
    var lang by rememberSaveable { mutableStateOf<String?>(null) }
    var pick by rememberSaveable { mutableStateOf<String?>(null) }
    BackHandler(enabled = step > 0) { if (step == 3) pick = null; step-- }

    // the towns take turns behind the first steps; the next one is decoded before it is shown
    var shown by remember { mutableIntStateOf(0) }
    LaunchedEffect(lang) {
        if (lang != null || Still.on || langs.isEmpty()) return@LaunchedEffect
        while (true) {
            val next = (shown + 1) % langs.size
            withContext(Dispatchers.IO) { Art.get(ctx, "town_${langs[next].code}") }
            delay(3400)
            shown = next
        }
    }
    val town = lang ?: langs.getOrNull(shown)?.code ?: "es"

    Box(Modifier.fillMaxSize().background(Color(0xFF1E2A2A))) {
        Crossfade(town, animationSpec = tween(if (Still.on) 0 else 1100), label = "town") { code -> DriftingTown(code) }
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(
            0f to Color.Black.copy(alpha = 0.25f), 0.3f to Color.Transparent, 0.62f to Color.Transparent, 1f to Color.Black.copy(alpha = 0.6f))))
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 16.dp, vertical = 12.dp)) {
            Dots(step)
            AnimatedContent(
                step, modifier = Modifier.weight(1f).fillMaxWidth(), label = "step",
                transitionSpec = {
                    val dir = if (targetState > initialState) 1 else -1
                    (slideInHorizontally(tween(380)) { dir * it / 3 } + fadeIn(tween(380))) togetherWith
                        (slideOutHorizontally(tween(300)) { -dir * it / 3 } + fadeOut(tween(250)))
                },
            ) { s ->
                when (s) {
                    0 -> Intro(langs) { step = 1 }
                    1 -> Living { step = 2 }
                    2 -> Choose(langs, lang, { lang = it }) { pick = null; step = 3 }
                    else -> lang?.let { l -> Hatch(store, l, pick) { pick = it } } ?: run { step = 2 }
                }
            }
        }
    }
}

/** The town, a little larger than the screen, drifting slowly from side to side. */
@Composable
private fun DriftingTown(code: String) {
    val drift = if (Still.on) 0f else rememberInfiniteTransition(label = "drift")
        .animateFloat(-1f, 1f, infiniteRepeatable(tween(14000, easing = LinearEasing), RepeatMode.Reverse), label = "x").value
    Box(Modifier.fillMaxSize().graphicsLayer { scaleX = 1.12f; scaleY = 1.12f; translationX = drift * size.width * 0.045f }) {
        Pic("town_$code", Modifier.fillMaxSize(), scale = ContentScale.Crop)
    }
}

@Composable
private fun Dots(step: Int) {
    Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.Center) {
        repeat(STEPS) { i ->
            Box(Modifier.padding(horizontal = 3.dp).height(6.dp).width(if (i == step) 22.dp else 6.dp).clip(CircleShape)
                .background(if (i <= step) Color.White else Color.White.copy(alpha = 0.4f)))
        }
    }
}

/** A white card on the town, for the words of each step. */
@Composable
private fun Say(title: String, text: String) {
    Column(Modifier.fillMaxWidth().card(20.dp).padding(18.dp)) {
        Text(title, style = T.title)
        Spacer(Modifier.height(6.dp))
        Text(text, style = T.small.copy(color = C.ink))
    }
}

// ——— 1. across the river ———

@Composable
private fun Intro(langs: List<Tongue>, next: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Spacer(Modifier.height(8.dp))
        Text(tr("Словечки", "Echoling"), style = T.big.copy(color = Color.White, fontSize = 40.sp, lineHeight = 46.sp),
            modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        Rising(langs, Modifier.weight(1f).fillMaxWidth())
        Say(tr("За рекой – город", "Across the river, a town"),
            tr("Там говорят на другом языке. Каждый урок – шаг по его улицам: слова, правила, разговоры. А здороваются там вот так.",
                "It speaks another language. Each lesson is a step down its streets: words, rules, talk. And this is how they say hello."))
        Spacer(Modifier.height(12.dp))
        Btn(tr("Перейти реку", "Cross the river"), Modifier.fillMaxWidth(), onClick = next)
    }
}

/** The greetings of all the towns, floating up like lanterns, each at its own pace and place. */
@Composable
private fun Rising(langs: List<Tongue>, modifier: Modifier) {
    val all = langs.ifEmpty { Tongue.entries.toList() }
    val t = if (Still.on) 0.35f else rememberInfiniteTransition(label = "rise")
        .animateFloat(0f, 1f, infiniteRepeatable(tween(16000, easing = LinearEasing)), label = "t").value
    BoxWithConstraints(modifier) {
        val h = maxHeight
        val wd = maxWidth
        all.forEachIndexed { i, g ->
            val p = (t * (1f + (i % 3) * 0.18f) + i.toFloat() / all.size) % 1f
            val x = ((i * 37) % 70) / 100f + 0.04f
            val fade = when { p < 0.15f -> p / 0.15f; p > 0.8f -> (1f - p) / 0.2f; else -> 1f }
            Text(g.hello, style = T.h3.copy(color = C.ink, fontSize = (16 + (i % 3) * 3).sp),
                modifier = Modifier.offset(x = wd * x, y = h * (1f - p) - 30.dp).alpha(fade.coerceIn(0f, 1f) * 0.95f)
                    .clip(RoundedCornerShape(16.dp)).background(C.bubble).padding(horizontal = 12.dp, vertical = 6.dp))
        }
    }
}

// ——— 2. living words ———

@Composable
private fun Living(next: () -> Unit) {
    val three = remember { listOf("ja", "de", "pt").mapNotNull { Catalog.ofLang(it).firstOrNull() } }
    var seen by remember { mutableIntStateOf(if (Still.on) 3 else 0) }
    LaunchedEffect(Unit) { while (seen < 3) { delay(550); seen++ } }
    Column(Modifier.fillMaxSize()) {
        Spacer(Modifier.weight(1f))
        Row(Modifier.fillMaxWidth().height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            three.forEachIndexed { i, sp ->
                Box(Modifier.weight(1f).fillMaxHeight()) {
                    androidx.compose.animation.AnimatedVisibility(i < seen, enter = fadeIn() + slideInVertically { it / 2 } + scaleIn(initialScale = 0.8f)) {
                        Column(Modifier.fillMaxSize().card(16.dp).padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Critter(sp.key, 2, 72.dp)
                            Text(sp.word, style = T.name, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            app.echoling.ui.shore.petSaid(sp).takeIf { it.isNotEmpty() }?.let { Text(it, style = T.tiny.copy(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic), maxLines = 1, overflow = TextOverflow.Ellipsis) }
                            Text(sp.meaning, style = T.tiny, textAlign = TextAlign.Center, minLines = 3, maxLines = 3, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Growing()
        Spacer(Modifier.height(10.dp))
        Say(tr("Слова здесь живые", "Words are alive here"),
            tr("Каждый питомец – это слово, которое трудно перевести на другие языки. Питомцы питаются выученными словами, растут и понемногу начинают говорить.",
                "The pets are words that other languages lack. They eat what you learn, grow, and learn to talk along with you."))
        Spacer(Modifier.height(12.dp))
        Btn(tr("Дальше", "Next"), Modifier.fillMaxWidth(), onClick = next)
    }
}

/** A baby that eats a learned word, again and again, and grows each time. */
@Composable
private fun Growing() {
    val sp = remember { Catalog.ofLang("es").firstOrNull() ?: Catalog.ALL.first() }
    val words = remember { listOf("agua", "pan", "gato", "sol", "casa", "amigo") }
    var stage by remember { mutableIntStateOf(if (Still.on) 2 else 0) }
    val fall = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        if (Still.on) return@LaunchedEffect
        var n = 0
        while (true) {
            fall.snapTo(0f)
            fall.animateTo(1f, tween(900))
            n++
            stage = (stage + 1) % 4
            delay(700)
        }
    }
    val pose = listOf(0, 1, 2, 4)[stage]
    Row(Modifier.fillMaxWidth().card(16.dp).padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(96.dp, 84.dp)) {
            Text(words[(stage + 1) % words.size], style = T.uiM.copy(color = C.moss),
                modifier = Modifier.align(Alignment.TopCenter).offset(y = (fall.value * 44).dp).alpha(1f - fall.value * fall.value)
                    .clip(RoundedCornerShape(10.dp)).background(C.sage).padding(horizontal = 8.dp, vertical = 2.dp))
            Box(Modifier.align(Alignment.BottomCenter)) { Critter(sp.key, pose, (48 + stage * 8).dp) }
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(tr("Ест выученное – и растёт", "Eats what you learn, and grows"), style = T.uiM)
            Text(tr("Малыш, подросток, взрослый: у каждого свой характер и своё умение.", "Baby, young, grown up: each with its own nature and knack."), style = T.tiny)
        }
    }
}

// ——— 3. the language, by ear ———

/** Postcards from the towns, pinned a little askew: the greeting in a bubble over the view; tapped, it is spoken and laid straight. */
@Composable
private fun Choose(langs: List<Tongue>, lang: String?, onPick: (String) -> Unit, next: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxWidth().card(20.dp).padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text(tr("Открытки из-за реки", "Postcards from across the river"), style = T.h3)
            Text(tr("Нажми на открытку – услышишь, как там здороваются.", "Tap a postcard to hear how they say hello."), style = T.small)
        }
        Spacer(Modifier.height(10.dp))
        Column(
            Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 4.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            langs.chunked(2).forEachIndexed { r, row ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    row.forEachIndexed { k, t ->
                        Postcard(t, t.code == lang, if ((r + k) % 2 == 0) -2.5f else 2f, Modifier.weight(1f)) {
                            onPick(t.code)
                            TTS[t.code]?.let { Voice.say(t.hello, it) }
                        }
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        val t = lang?.let { Tongue.of(it) }
        Btn(if (t == null) tr("Выбери открытку", "Choose a postcard") else tr("Учим: ${t.ru.lowercase()}", "Learn ${t.en}"),
            Modifier.fillMaxWidth(), enabled = t != null, onClick = next)
    }
}

@Composable
private fun Postcard(t: Tongue, on: Boolean, tilt: Float, modifier: Modifier, onClick: () -> Unit) {
    val lift by androidx.compose.animation.core.animateFloatAsState(if (on) 1f else 0f, spring(dampingRatio = 0.55f, stiffness = 320f), label = "lift")
    Column(
        modifier
            .graphicsLayer { rotationZ = tilt * (1f - lift); scaleX = 1f + lift * 0.05f; scaleY = 1f + lift * 0.05f }
            .clip(RoundedCornerShape(6.dp)).background(if (on) C.moss else Color(0xFFFFFCF6))
            .clickable(onClick = onClick).padding(5.dp),
    ) {
        Box(Modifier.fillMaxWidth().height(86.dp).clip(RoundedCornerShape(3.dp))) {
            app.echoling.ui.settings.TownStrip(t.code, Modifier.fillMaxSize())
            Text(t.hello, style = T.uiM.copy(color = C.ink), maxLines = 1, overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.TopStart).padding(6.dp).clip(RoundedCornerShape(12.dp)).background(C.bubble).padding(horizontal = 8.dp, vertical = 2.dp))
            if (on) Box(Modifier.align(Alignment.BottomEnd).padding(6.dp).size(26.dp).clip(CircleShape).background(C.moss), contentAlignment = Alignment.Center) {
                app.echoling.ui.kit.Icon(app.echoling.ui.kit.Ic.CHECK, C.white, 16.dp)
            }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(t.native, style = T.name.copy(color = if (on) C.white else C.ink), maxLines = 1, modifier = Modifier.weight(1f))
            Text(t.title, style = T.tiny.copy(color = if (on) C.white.copy(alpha = 0.85f) else C.ink2), maxLines = 1)
        }
    }
}

// ——— 4. the first pet ———

@Composable
private fun Hatch(store: Store, lang: String, pick: String?, onPick: (String) -> Unit) {
    val ctx = LocalContext.current
    val eggs = remember(lang) { Catalog.ofLang(lang).take(3) }
    val chosen = eggs.firstOrNull { it.key == pick }
    Column(Modifier.fillMaxSize()) {
        Spacer(Modifier.weight(1f))
        Say(tr("Три яйца из этого города", "Three eggs from this town"),
            if (chosen == null) tr("Выбери одно – из него выйдет твой первый питомец. Остальные придут сами, когда будешь учиться.",
                "Choose one: your first pet will hatch from it. The others will come by themselves as you learn.")
            else tr("Это слово – «${chosen.word}»: ${chosen.meaning}.", "Its word is «${chosen.word}»: ${chosen.en}."))
        Spacer(Modifier.height(10.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (sp in eggs) Egg(sp, sp.key == pick, Modifier.weight(1f)) {
                if (pick != sp.key) {
                    onPick(sp.key)
                    Sfx.play("hatch")
                    TTS[lang]?.let { Voice.say(babble(sp, lang), it) }
                }
            }
        }
        chosen?.let {
            Text(abilityText(it.ability), style = T.italic.copy(color = C.ink), textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp).card(14.dp).padding(10.dp))
        }
        Spacer(Modifier.height(12.dp))
        Btn(tr("Начать", "Begin"), Modifier.fillMaxWidth(), enabled = pick != null) {
            store.start(lang, pick!!)
            Ui.home(Tab.SHORE)
        }
        // someone who already knows some of the language starts with the placement test
        Text(tr("Уже немного знаю – пройти тест на уровень", "I know some already: take the placement test"),
            style = T.uiM.copy(color = if (pick != null) C.white else C.white.copy(alpha = 0.5f)), textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp).clip(RoundedCornerShape(12.dp)).clickable(enabled = pick != null) {
                store.start(lang, pick!!)
                Ui.home(Tab.COURSE)
                Courses.get(ctx, lang)?.let { c -> Ui.start(Maker(c, store.world.value, kotlin.random.Random(System.nanoTime()), System.currentTimeMillis()).placement()) }
            }.padding(10.dp))
    }
}

/** A baby's first word: the start twice, then the whole word – «ko… ko… komorebi!». */
private fun babble(sp: Species, lang: String): String {
    val cut = if (lang in setOf("ja", "zh", "ko")) sp.word.take(1) else sp.word.take(2)
    return "$cut… $cut… ${sp.word}!"
}

/** An egg that rocks a little while it waits; chosen, it pops and the baby sits there saying its word. */
@Composable
private fun Egg(sp: Species, open: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val rock = if (Still.on || open) 0f else rememberInfiniteTransition(label = "rock")
        .animateFloat(-5f, 5f, infiniteRepeatable(tween(700 + (sp.key.hashCode() and 0xff), easing = LinearEasing), RepeatMode.Reverse), label = "r").value
    val pop = remember { Animatable(if (open) 1f else 0f) }
    LaunchedEffect(open) {
        if (open && pop.value < 1f) { pop.snapTo(0.3f); pop.animateTo(1f, spring(dampingRatio = 0.4f, stiffness = 260f)) }
        if (!open) pop.snapTo(0f)
    }
    Column(
        modifier.card(16.dp, if (open) C.sage else C.paper).clickable(onClick = onClick).padding(vertical = 10.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.size(96.dp), contentAlignment = Alignment.BottomCenter) {
            if (open) {
                Box(Modifier.graphicsLayer { scaleX = pop.value; scaleY = pop.value; transformOrigin = TransformOrigin(0.5f, 1f) }) { Critter(sp.key, 0, 88.dp) }
            } else {
                Pic("egg_${sp.key}", Modifier.size(80.dp).graphicsLayer { rotationZ = rock; transformOrigin = TransformOrigin(0.5f, 0.9f) })
            }
        }
        Text(if (open) sp.word else "?", style = T.name, maxLines = 1, overflow = TextOverflow.Ellipsis)
        if (open) app.echoling.ui.shore.petSaid(sp).takeIf { it.isNotEmpty() }?.let { Text(it, style = T.tiny.copy(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic), maxLines = 1) }
    }
}
