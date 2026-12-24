package app.echoling.ui.lesson

import android.app.Activity
import android.speech.RecognizerIntent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layoutId
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.zIndex
import androidx.compose.runtime.key
import app.echoling.ui.kit.Sfx
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.data.WeatherFetch
import app.echoling.domain.Abilities
import app.echoling.domain.PLACE_STOP
import app.echoling.domain.Ability
import app.echoling.domain.Build
import app.echoling.domain.Check
import app.echoling.domain.Flash
import app.echoling.domain.Grade
import app.echoling.domain.LessonKind
import app.echoling.domain.LessonResult
import app.echoling.domain.NewWord
import app.echoling.domain.Pairs
import app.echoling.domain.Pick
import app.echoling.domain.PickKind
import app.echoling.domain.Rule
import app.echoling.domain.Speak
import app.echoling.domain.Story
import app.echoling.domain.Task
import app.echoling.domain.Type
import app.echoling.domain.Verdict
import app.echoling.domain.World
import app.echoling.domain.inBase
import app.echoling.domain.tr
import app.echoling.speech.Voice
import app.echoling.ui.Ui
import app.echoling.ui.kit.Bar
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Field
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Link
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.T
import app.echoling.ui.kit.Wrap
import app.echoling.ui.kit.card
import app.echoling.ui.kit.choice
import app.echoling.ui.kit.frameOf
import app.echoling.ui.kit.paper
import kotlinx.coroutines.launch

/** One step of a lesson: the task's view tells the footer whether it can be checked and how. */
class Step {
    var ready by mutableStateOf(false)
    var check: (() -> Pair<Verdict, String>)? = null
    /** What was typed or built, for saying why it is wrong. */
    var answer = ""
    /** Info steps (a new word, a rule, a story) have nothing to check. */
    var info by mutableStateOf(false)
    /** Set when the view decided by itself (pairs finished, speech heard). */
    var auto by mutableStateOf<Pair<Verdict, String>?>(null)
}

/** A line on what went wrong in a typed or built answer (empty for the rest, or when it can't tell). */
private fun whyWrong(t: Task, res: Pair<Verdict, String>, answer: String, lang: String): String {
    if (res.first != Verdict.WRONG) return ""
    return when (t) {
        is Build -> app.echoling.domain.Explain.why(answer, t.right, if (t.toTarget) lang else app.echoling.domain.base(), t.joinSpaces)
        is Type -> app.echoling.domain.Explain.why(answer, t.right, if (t.toTarget || t.dictation) lang else app.echoling.domain.base(), t.spaces)
        else -> ""
    }
}

private data class Feedback(val v: Verdict, val right: String, val why: String)

@Composable
fun LessonScreen(store: Store, w: World) {
    val lesson = Ui.lesson ?: run { if (Ui.screen == app.echoling.ui.Screen.Lesson) Ui.back(); return }
    val ctx = LocalContext.current
    val course = remember(lesson.lang) { if (lesson.deck == 0L) Courses.get(ctx, lesson.lang) else null }
    // a deck's cards are said in the deck's language: without a course here it used to fall back to American English
    val tts = remember(lesson.lang, lesson.deck) {
        val lang = if (lesson.deck == 0L) lesson.lang else app.echoling.data.Decks.load(ctx, lesson.deck)?.lang?.ifEmpty { null } ?: lesson.lang
        course?.head?.tts ?: Courses.get(ctx, lang.substringBefore('-'))?.head?.tts ?: lang.takeIf { '-' in it } ?: "en-US"
    }
    val ab = remember { Abilities.of(w) }
    val queue = remember(lesson) { mutableStateListOf<Task>().apply { addAll(lesson.tasks) } }
    var i by remember(lesson) { mutableIntStateOf(0) }
    val grades = remember(lesson) { mutableStateMapOf<String, Grade>() }
    val counts = remember(lesson) { mutableStateMapOf<String, Int>() }
    val retried = remember(lesson) { mutableSetOf<Int>() }
    val started = remember(lesson) { System.currentTimeMillis() }
    var feedback by remember(lesson) { mutableStateOf<Feedback?>(null) }
    // a built or typed answer gets one more go before it counts as a mistake
    val triedOnce = remember(lesson) { mutableSetOf<Int>() }
    // said over the Check button, not in a toast: a toast hides under the keyboard
    var retryNote by remember(lesson) { mutableStateOf("") }
    var secondTry by remember(lesson) { mutableStateOf(ab.has(Ability.SECOND_TRY) && lesson.place.isEmpty()) }
    // the placement test: mistakes and questions per level, and whether it has seen enough
    val placeWrong = remember(lesson) { mutableStateMapOf<String, Int>() }
    val placeAsked = remember(lesson) { mutableStateMapOf<String, Int>() }
    var placeStop by remember(lesson) { mutableStateOf(false) }
    var hint by remember(lesson) { mutableStateOf(ab.has(Ability.CHOICE_HINT)) }
    var askOpen by remember(lesson) { mutableStateOf(false) }
    var quit by remember { mutableStateOf(false) }
    var combo by remember(lesson) { mutableIntStateOf(0) }
    // wrong answers in a row: the second one brings the pet out to comfort
    var misses by remember(lesson) { mutableIntStateOf(0) }
    val scope = rememberCoroutineScope()
    fun add(k: String, n: Int = 1) { counts[k] = (counts[k] ?: 0) + n }

    BackHandler { quit = true }
    LaunchedEffect(Unit) { Voice.init(ctx) }

    var done by remember(lesson) { mutableStateOf(false) }
    var left by remember(lesson) { mutableIntStateOf(60) }
    fun finish() {
        if (done) return
        done = true
        val r = LessonResult(
            kind = lesson.kind, lang = lesson.lang, chapter = lesson.plan?.chapter, lessonN = lesson.plan?.n ?: -1, grades = grades.toMap(),
            right = counts["right"] ?: 0, wrong = counts["wrong"] ?: 0, seconds = ((System.currentTimeMillis() - started) / 1000).toInt().coerceAtMost(3600),
            newWords = queue.count { it is NewWord }, spoke = counts["spoke"] ?: 0, heard = counts["heard"] ?: 0, typed = counts["typed"] ?: 0,
            pairs = counts["pairs"] ?: 0, secondTries = counts["second"] ?: 0, asked = counts["asked"] ?: 0,
            mistakesPractice = lesson.title == tr("Работа над ошибками", "Fix mistakes"), deck = lesson.deck, blitz = lesson.blitz, fest = lesson.fest,
            placeWrong = placeWrong.toMap(), placeAsked = placeAsked.toMap(), level = lesson.level,
            section = if (lesson.kind == LessonKind.TEST) lesson.plan?.section.orEmpty() else "", grammar = lesson.grammarDrill,
        ).let { if (lesson.place.isNotEmpty()) it.copy(grades = emptyMap()) else it }
        scope.launch {
            val s = w.settings
            val weather = if (s.town.isNotEmpty()) WeatherFetch.now(s.lat, s.lon) else null
            Ui.finished(store.finish(r, course, weather))
        }
    }

    // a blitz runs against a minute
    LaunchedEffect(lesson) {
        if (!lesson.blitz) return@LaunchedEffect
        while (left > 0) { kotlinx.coroutines.delay(1000); left--; if (left in 1..5) Sfx.play("tick") }
        Sfx.play("time_up")
        finish()
    }

    if (queue.isEmpty()) {
        Column(Modifier.fillMaxSize().statusBarsPadding().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Text(tr("Здесь пока нечего повторять", "Nothing to practise here yet"), style = T.title, textAlign = TextAlign.Center)
            Spacer(Modifier.height(16.dp))
            Btn(tr("Назад", "Back")) { Ui.back() }
        }
        return
    }
    val task = queue[i.coerceAtMost(queue.size - 1)]
    val step = remember(lesson, i) { Step() }
    // whatever is still being read (a whole text, a long line) stops when the task changes or the lesson is left
    androidx.compose.runtime.DisposableEffect(lesson, i) { onDispose { app.echoling.speech.Voice.stop() } }

    fun grade(t: Task, v: Verdict) {
        val g = when (v) { Verdict.RIGHT -> Grade.GOOD; Verdict.ACCENTS, Verdict.TYPO -> Grade.HARD; Verdict.WRONG -> Grade.AGAIN }
        t.card?.let { k -> if (!grades.containsKey(k)) grades[k] = g }
        add(if (v == Verdict.WRONG) "wrong" else "right")
        when (t) {
            is Speak -> add("spoke")
            is Type -> { add("typed"); if (t.dictation) add("heard") }
            is Pick -> if (t.kind == PickKind.LISTEN) add("heard")
            is app.echoling.domain.Write -> add("wrote")
            is Build -> if (t.prompt.isEmpty()) add("heard")
            else -> {}
        }
    }

    fun onChecked(res: Pair<Verdict, String>, why: String) {
        val (v, right) = res
        if (lesson.blitz) {
            // no pause to read: a flash of colour and on to the next
            Sfx.play(if (v == Verdict.WRONG) "wrong" else "correct", 0.6f)
            grade(task, v)
            feedback = Feedback(v, right, "")
            scope.launch { kotlinx.coroutines.delay(350); feedback = null; if (i + 1 >= queue.size) finish() else i++ }
            return
        }
        if (v == Verdict.WRONG && (task is Build || task is Type) && i !in triedOnce && lesson.place.isEmpty()) {
            triedOnce += i
            Sfx.play("pair_miss")
            // a nudge that keeps the answer hidden, or the second go is no go at all
            val rights = (task as? Build)?.right ?: (task as Type).right
            val hint = when {
                rights.any { Check.sameWords(step.answer, it) } -> tr("Слова верные, но порядок другой.", "The words are right, the order isn't.")
                task is Type -> tr("Можно открыть подсказку с буквами.", "The letters hint can help.")
                else -> ""
            }
            retryNote = tr("Не совсем, попробуй ещё раз.", "Not quite – try again.") + if (hint.isNotEmpty()) " $hint" else ""
            return
        }
        if (v == Verdict.WRONG && secondTry && task !is Speak && task !is app.echoling.domain.Write) {
            secondTry = false
            // a choice locks itself by setting auto: free it, or the options stay dead (#20)
            step.auto = null
            Sfx.play("pair_miss")
            add("second")
            retryNote = tr("Почти! Попробуй ещё раз.", "Almost! Try once more.")
            return
        }
        grade(task, v)
        combo = if (v == Verdict.WRONG) 0 else combo + 1
        misses = if (v == Verdict.WRONG) misses + 1 else 0
        // a run of right answers rings brighter than a single one
        Sfx.play(when {
            v == Verdict.WRONG -> "wrong"
            combo >= 10 && combo % 5 == 0 -> "streak10"
            combo == 5 -> "streak5"
            combo == 3 -> "streak3"
            else -> "correct"
        })
        lesson.place.getOrNull(i)?.let { lv ->
            placeAsked[lv] = (placeAsked[lv] ?: 0) + 1
            if (v == Verdict.WRONG) placeWrong[lv] = (placeWrong[lv] ?: 0) + 1
            if ((placeWrong[lv] ?: 0) >= PLACE_STOP) placeStop = true
        }
        if (v == Verdict.WRONG && i !in retried && task.card != null && lesson.place.isEmpty()) { retried += i; queue += task }
        retryNote = ""
        feedback = Feedback(v, right, why)
    }

    fun next() {
        feedback = null; askOpen = false
        if (task is Pairs) { task.cards.forEach { k -> if (!grades.containsKey(k)) grades[k] = Grade.GOOD }; add("pairs") }
        if (i + 1 >= queue.size || placeStop) finish() else i++
    }

    val leader = w.leader
    // the pet does not sit over every task: it peeks out over the answer on a run of right answers, or after two misses in a row
    Stage.lang = lesson.lang; Stage.art = w.sceneArt(lesson.lang); Stage.species = leader?.species; Stage.petStage = leader?.stage ?: 0
    LaunchedEffect(i, feedback) {
        val fb = feedback
        val run = fb != null && fb.v != Verdict.WRONG && !lesson.blitz && (combo == 3 || combo == 5 || (combo >= 10 && combo % 5 == 0))
        val down = fb != null && fb.v == Verdict.WRONG && misses == 2
        Stage.mood = when { run -> Mood.CHEER; down -> Mood.SIG; else -> Mood.IDLE }
        Stage.says = when { run -> streak(combo); down -> COMFORT.random(); else -> null }
    }
    Column(Modifier.fillMaxSize().background(C.paper).statusBarsPadding().navigationBarsPadding().imePadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).clip(CircleShape).clickable { quit = true }, contentAlignment = Alignment.Center) { Icon(Ic.CLOSE, C.ink2, 20.dp) }
            Spacer(Modifier.width(8.dp))
            if (lesson.blitz) {
                Bar(left / 60f, Modifier.weight(1f), if (left > 10) C.gold else C.wrong)
                Spacer(Modifier.width(8.dp))
                Text("0:${left.toString().padStart(2, '0')}", style = T.h3.copy(color = if (left > 10) C.ink else C.wrong))
                Spacer(Modifier.width(8.dp))
                Text("✓ ${counts["right"] ?: 0}", style = T.uiM.copy(color = C.right))
            } else Bar(i / queue.size.toFloat(), Modifier.weight(1f), C.moss)
            Spacer(Modifier.width(8.dp))
            if (lesson.kind == LessonKind.TEST) {
                // the test forgives a few mistakes: show how many are left
                val left = (if (lesson.level.isNotEmpty()) ab.levelSlack else ab.testSlack) - (counts["wrong"] ?: 0)
                Text(if (left >= 0) tr("ошибок можно: $left", "mistakes left: $left") else tr("не сдан", "failed"),
                    style = T.small.copy(color = if (left > 0) C.ink2 else C.wrong))
            } else if (combo >= 3) Row(verticalAlignment = Alignment.CenterVertically) {
                Pic("ic_flame", Modifier.size(26.dp))
                Text("×$combo", style = T.uiM.copy(color = C.gold))
            }
        }
        // the question at the top, the answer (after Push) down by the thumb; it scrolls when it does not fit
        androidx.compose.foundation.layout.BoxWithConstraints(Modifier.weight(1f).fillMaxWidth()) {
        val room = maxHeight - 16.dp
        PushColumn(room, Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 8.dp)) {
            bannerOf(task)?.let { Banner(it, task) }
            when (task) {
                is NewWord -> NewWordView(task, tts, w, step)
                is Rule -> RuleView(task, tts, step)
                is app.echoling.domain.NewGlyph -> NewGlyphView(task, tts, step)
                is app.echoling.domain.Write -> WriteView(task, tts, step, feedback != null)
                is Pick -> PickView(task, tts, step, feedback != null, hint) { hint = false }
                is Pairs -> PairsView(task, tts, step) { add("wrong") }
                is Build -> BuildView(task, tts, step, feedback != null)
                is Type -> TypeView(task, tts, step, ab.typos, feedback != null) { onChecked(step.check!!.invoke(), "") }
                is Speak -> SpeakView(task, step, feedback != null, store) {
                    // «can't speak now» is for the rest of this lesson too: its other speaking tasks go (#68)
                    val rest = queue.drop(i + 1).filterNot { it is Speak }
                    while (queue.size > i + 1) queue.removeAt(queue.size - 1)
                    queue.addAll(rest)
                }
                is Story -> StoryView(task, tts, w, step)
                is app.echoling.domain.Reading -> ReadingView(task, tts, w, step)
                is Flash -> FlashView(task, lesson.deck, step) { g ->
                    if (!grades.containsKey(task.card)) grades[task.card] = g
                    add(if (g == Grade.AGAIN) "wrong" else "right")
                    if (g == Grade.AGAIN && i !in retried) { retried += i; queue += task }
                    next()
                }
            }
        }
        }
        LaunchedEffect(step.auto) { step.auto?.let { onChecked(it, (task as? Pick)?.why.orEmpty()) } }
        // footer
        val fb = feedback
        if (task is Flash || lesson.blitz) return@Column
        if (fb == null) {
            if (retryNote.isNotEmpty()) Text(retryNote, style = T.small.copy(color = C.wrong, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
                modifier = Modifier.fillMaxWidth().background(C.wrongBg).padding(horizontal = 20.dp, vertical = 10.dp))
            Box(Modifier.fillMaxWidth().padding(16.dp)) {
                if (step.info) Btn(tr("Дальше", "Continue"), Modifier.fillMaxWidth()) { next() }
                else if (task !is Speak && task !is Pairs && task !is Pick && task !is app.echoling.domain.Write) Btn(tr("Проверить", "Check"), Modifier.fillMaxWidth(), enabled = step.ready) {
                    step.check?.invoke()?.let { onChecked(it, (task as? Pick)?.why ?: whyWrong(task, it, step.answer, lesson.lang)) }
                }
                else if (task is Pairs && step.ready) Btn(tr("Дальше", "Continue"), Modifier.fillMaxWidth()) { next() }
            }
        } else {
            val ok = fb.v != Verdict.WRONG
            Visit()
            Column(Modifier.fillMaxWidth().background(if (ok) C.rightBg else C.wrongBg).padding(horizontal = 20.dp, vertical = 14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(30.dp).clip(CircleShape).background(C.card), contentAlignment = Alignment.Center) {
                        if (ok) Icon(Ic.CHECK, C.right, 18.dp) else Text("!", style = T.h3.copy(color = C.wrong))
                    }
                    Spacer(Modifier.width(10.dp))
                    Text(
                        when (fb.v) {
                            Verdict.RIGHT -> tr("Верно!", "Correct!")
                            Verdict.ACCENTS -> if (task is app.echoling.domain.Write) tr("Получилось, с подсказками:", "Done, with some help:") else tr("Верно, но проверь значки над буквами:", "Correct, but mind the accents:")
                            Verdict.TYPO -> tr("Верно, только опечатка:", "Correct, just a typo:")
                            Verdict.WRONG -> tr("Почти! Правильно так:", "Almost! The right answer:")
                        }, style = T.h3.copy(color = if (ok) C.right else C.wrong),
                    )
                }
                if (fb.v != Verdict.RIGHT || task is Build || task is Type) if (fb.right.isNotEmpty()) Text(fb.right, style = T.body.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold, color = if (ok) C.right else C.wrong), modifier = Modifier.padding(top = 4.dp))
                if (fb.why.isNotEmpty() && fb.v == Verdict.WRONG) Text(fb.why, style = T.small.copy(color = C.ink), modifier = Modifier.padding(top = 4.dp))
                // the reading of the whole answer: pinyin with its tones, romaji (#35, #44)
                val reading = remember(task) {
                    val p = task.card?.split('|').orEmpty()
                    when {
                        course == null -> ""
                        p.getOrNull(1) == "s" -> course.chapter(p[2])?.sentences?.getOrNull(p.getOrNull(3)?.toIntOrNull() ?: -1)?.r.orEmpty()
                        p.getOrNull(1) == "w" -> course.word(p.getOrNull(2).orEmpty())?.r.orEmpty()
                        else -> ""
                    }
                }
                if (reading.isNotEmpty()) Text(reading, style = T.italic.copy(color = if (ok) C.right else C.wrong), modifier = Modifier.padding(top = 2.dp))
                // every word of the sentence with its meaning, so the whole phrase is understood (#13); a word's task shows that word (#45)
                val parts = remember(task) { task.card?.split('|').orEmpty() }
                val sentence = remember(task) {
                    if (parts.getOrNull(1) == "s") course?.chapter(parts[2])?.sentences?.getOrNull(parts.getOrNull(3)?.toIntOrNull() ?: -1) else null
                }
                val gloss = remember(task) {
                    when {
                        course == null -> emptyList()
                        sentence != null -> app.echoling.domain.Cutter.wordsIn(course, sentence.s).map { it to sentence.s }
                        parts.getOrNull(1) == "w" -> listOfNotNull(course.word(parts.getOrNull(2).orEmpty())?.let { it to "" })
                        else -> emptyList()
                    }.filter { it.first.mean(app.echoling.domain.base()).isNotEmpty() }
                }
                // heard, not read: what it meant, once answered (#43, #45)
                val heard = (task as? Pick)?.kind == PickKind.LISTEN || (task as? Type)?.dictation == true || (task as? Build)?.prompt?.isEmpty() == true
                if (heard && sentence != null) sentence.mean(app.echoling.domain.base()).firstOrNull()?.let {
                    Text("«$it»", style = T.small.copy(color = C.ink), modifier = Modifier.padding(top = 4.dp))
                }
                // a tap on a word puts it in «My words» (#15) – in a review or the fixing of mistakes too (#32, #45)
                // words the course's dictionary doesn't know («abrigue», «cueste») and the whole phrase: added with a meaning of one's own (#55)
                val unknown = remember(task) { if (course != null && sentence != null) app.echoling.domain.Cutter.unknownIn(course, sentence.s) else emptyList() }
                if (gloss.isNotEmpty() || sentence != null) {
                    app.echoling.ui.kit.Wrap(Modifier.padding(top = 8.dp), gap = 6.dp) {
                        for ((wd, text) in gloss) Text("${wd.w}${if (wd.r.isNotEmpty() && reading.isNotEmpty()) " " + wd.r else ""} – ${wd.mean(app.echoling.domain.base()).first()}  +", style = T.small.copy(color = C.ink),
                            modifier = Modifier.clip(RoundedCornerShape(10.dp)).background(C.card.copy(alpha = 0.7f)).clickable { addMine(wd, text) }.padding(horizontal = 8.dp, vertical = 3.dp))
                        for (u in unknown) Text("$u – ?  +", style = T.small.copy(color = C.ink2),
                            modifier = Modifier.clip(RoundedCornerShape(10.dp)).background(C.card.copy(alpha = 0.45f)).clickable { Ui.addingBack = ""; Ui.adding = u to sentence!!.s }.padding(horizontal = 8.dp, vertical = 3.dp))
                        if (sentence != null) Text(tr("вся фраза  +", "the whole phrase  +"), style = T.small.copy(color = C.ink, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
                            modifier = Modifier.clip(RoundedCornerShape(10.dp)).background(C.card.copy(alpha = 0.7f))
                                .clickable { Ui.addingBack = sentence.mean(app.echoling.domain.base()).firstOrNull().orEmpty(); Ui.adding = sentence.s to "" }.padding(horizontal = 8.dp, vertical = 3.dp))
                    }
                    Text(tr("Нажми на слово – оно попадёт в «Мои слова»", "Tap a word to add it to «My words»"), style = T.tiny.copy(color = C.ink2), modifier = Modifier.padding(top = 4.dp))
                }
                val hookKey = task.card
                if (!ok && hookKey != null) {
                    val hook = w.hooks[hookKey]
                    if (hook != null) Row(Modifier.padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Ic.HOOK, C.gold, 14.dp); Spacer(Modifier.width(6.dp)); Text(tr("Твоя зацепка: ", "Your hook: ") + hook, style = T.small.copy(color = C.ink)) }
                    else if (hookKey.split('|').getOrNull(1) == "w" && (w.cards[hookKey]?.lapses ?: 0) >= 1)
                        Text(tr("Ускользает? Придумай зацепку в словаре – так запоминается вдвое легче.", "Keeps slipping? Make up a hook in Words – it sticks far better."),
                            style = T.tiny.copy(color = C.ink2), modifier = Modifier.padding(top = 4.dp))
                }
                val grammar = (task as? Pick)?.takeIf { it.kind == PickKind.GAP }?.card?.split('|')?.getOrNull(2)?.let { course?.grammar(it) }
                if (!ok && grammar != null) {
                    if (askOpen) Text(grammar.note.inBase(), style = T.small.copy(color = C.ink), modifier = Modifier.padding(top = 6.dp))
                    else Link(tr("Почему так?", "Why?"), color = C.wrong) { askOpen = true; add("asked") }
                }
                Spacer(Modifier.height(10.dp))
                Btn(tr("Дальше", "Continue"), Modifier.fillMaxWidth(), color = if (ok) C.right else C.wrong) { next() }
            }
        }
    }
    if (quit) LaunchedEffect(Unit) { Sfx.play("sad", 0.8f) }
    if (quit) QuitDialog(queue.size - i, i, leader?.species, leader?.stage ?: 0, { quit = false }) { Voice.stop(); Ui.back() }
}

@Composable
/** Leaving mid-lesson: the leader, teary, says how little is left; staying is the big button, leaving a quiet link. */
private fun QuitDialog(left: Int, done: Int, species: String?, stage: Int, stay: () -> Unit, leave: () -> Unit) {
    val tasks = app.echoling.domain.count(left, "задание", "задания", "заданий", "task", "tasks")
    val (title, text) = when {
        left <= 3 -> tr("Осталось совсем чуть-чуть!", "Almost there!") to tr("Ещё $tasks – и урок пройден. Не уходи, мы почти дошли!", "Just $tasks more and the lesson is done. Don't go, we're nearly there!")
        done >= left -> tr("Уже больше половины!", "More than halfway!") to tr("Осталось $tasks. Доделаем вместе?", "$tasks left. Shall we finish it together?")
        else -> tr("Уже уходишь?", "Leaving already?") to tr("Если выйти сейчас, урок не засчитается. Давай ещё немножко?", "If you leave now, the lesson won't count. Just a little more?")
    }
    androidx.compose.ui.window.Dialog(onDismissRequest = stay) {
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(C.paper).border(1.dp, C.edge, RoundedCornerShape(24.dp)).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (species != null) Critter(species, frameOf(stage, Mood.SAD), 150.dp)
            Spacer(Modifier.height(12.dp))
            Text(title, style = T.title, textAlign = TextAlign.Center)
            Spacer(Modifier.height(6.dp))
            Text(text, style = T.body, textAlign = TextAlign.Center)
            Spacer(Modifier.height(18.dp))
            Btn(tr("Продолжить урок", "Keep going"), Modifier.fillMaxWidth(), onClick = stay)
            Spacer(Modifier.height(10.dp))
            Link(tr("Всё равно выйти", "Leave anyway"), color = C.ink2, onClick = leave)
        }
    }
}

// ——— the views ———

@Composable
fun SayButton(text: String, tag: String, size: androidx.compose.ui.unit.Dp = 52.dp, slow: Boolean = true) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(size).clip(CircleShape).background(C.moss).clickable { Voice.say(text, tag) }, contentAlignment = Alignment.Center) {
            Icon(Ic.SPEAKER, C.white, size * 0.46f)
        }
        if (slow) {
            Spacer(Modifier.width(10.dp))
            Box(Modifier.size(size * 0.75f).clip(CircleShape).background(C.paper2).border(1.dp, C.edge, CircleShape).clickable { Voice.say(text, tag, slow = true) }, contentAlignment = Alignment.Center) {
                Icon(Ic.SLOW, C.ink, size * 0.36f)
            }
        }
    }
}

/** Said when the phone has no voice for [tag]. It goes on a line of its own, never beside a phrase: there it squeezed the phrase into a column of letters (#37). */
@Composable
fun NoVoice(tag: String) {
    if (Voice.missing != tag) return
    val ctx = LocalContext.current
    Link(tr("Нет голоса для этого языка – установить", "No voice for this language – install one"), color = C.wrong) { Voice.settings(ctx) }
}

/** What the stage over every task shows: the town of the language, the leader, its mood and what it says now. */
object Stage {
    var lang by mutableStateOf("es")
    /** The town picture as the learner chose it. */
    var art by mutableStateOf("town_es")
    var species by mutableStateOf<String?>(null)
    var petStage by mutableStateOf(0)
    var mood by mutableStateOf(Mood.IDLE)
    /** Instead of the task's question, after an answer: praise or comfort. */
    var says by mutableStateOf<String?>(null)
}

private val COMFORT get() = listOf(
    tr("Ничего, запомним.", "That's fine, we'll remember."), tr("Вернёмся к этому.", "We'll come back to it."),
    tr("Ошибки тоже кормят.", "Mistakes feed us too."), tr("Почти!", "Almost!"),
)

private fun streak(n: Int) = when (n) {
    3 -> tr("Три подряд!", "Three in a row!")
    5 -> tr("Пять подряд – так держать!", "Five in a row – keep going!")
    10 -> tr("Десять подряд! Ты в ударе.", "Ten in a row! You're on fire.")
    else -> tr("Уже $n подряд!", "$n in a row!")
}

/** Marks where a task's answer part starts: [PushColumn] puts what follows down at the bottom. */
@Composable
internal fun Push() = Spacer(Modifier.layoutId("push"))

/** A column at least [min] tall: what comes before a [Push] sits at the top, what comes after lower down, by the thumb. */
@Composable
private fun PushColumn(min: androidx.compose.ui.unit.Dp, modifier: Modifier, content: @Composable () -> Unit) {
    androidx.compose.ui.layout.Layout(content, modifier) { ms, c ->
        val loose = androidx.compose.ui.unit.Constraints(maxWidth = c.maxWidth)
        val ban = ms.indexOfFirst { it.layoutId == "banner" }
        val cut = ms.indexOfFirst { it.layoutId == "push" }
        val rest = ms.mapIndexed { i, m -> if (i == ban) null else m.measure(loose) }
        // a banner is a treat, not a need: when room is short (a small screen, the keyboard up) it gets smaller, and with hardly any room it stays out
        val room = min.roundToPx() - rest.sumOf { it?.height ?: 0 }
        val natural = c.maxWidth / 2 + 14.dp.roundToPx()  // a 2:1 picture and its gap
        val bp = when {
            ban < 0 -> null
            natural <= room -> ms[ban].measure(loose)
            room >= 72.dp.roundToPx() -> ms[ban].measure(loose.copy(maxHeight = room))
            else -> null
        }
        val ps = rest.mapIndexed { i, p -> if (i == ban) bp else p }
        val skip = if (ban >= 0 && bp == null) ban else -1
        val used = ps.sumOf { it?.height ?: 0 }
        val h = maxOf(used, min.roundToPx(), c.minHeight)
        layout(c.maxWidth, h) {
            var y = 0
            ps.forEachIndexed { i, p ->
                if (i == skip || p == null) return@forEachIndexed
                // the free room goes half above and half below the task, so it sits in the middle, the answers low
                if (i == cut) y += ((h - used) * 0.5f).toInt() else { p.placeRelative(0, y); y += p.height }
            }
        }
    }
}

/** Which of a kind's ten banners comes next: they go round, so the same one does not come back soon. */
private object Banners { val next = HashMap<String, Int>() }

/** A little wide scene over a task, one of ten for its kind of task (tools/banners.py). */
@Composable
private fun Banner(kind: String, task: Any) {
    val n = remember(task) { val k = Banners.next[kind] ?: (0..9).random(); Banners.next[kind] = (k + 1) % 10; k }
    // the whole picture, at the top of the task; when room is short, smaller, still whole
    Box(Modifier.layoutId("banner").fillMaxWidth().padding(bottom = 14.dp), contentAlignment = Alignment.Center) {
        Pic("ban_${kind}_$n", Modifier.aspectRatio(2f, matchHeightConstraintsFirst = true).clip(RoundedCornerShape(18.dp)), scale = androidx.compose.ui.layout.ContentScale.Crop)
    }
}

/** A task's banner kind, or none (a picture task has its own picture). */
private fun bannerOf(t: Task): String? = when (t) {
    is Pick -> when (t.kind) { PickKind.MEANING -> "meaning"; PickKind.WORD -> "word"; PickKind.LISTEN -> "listen"; PickKind.GAP -> "gap"; PickKind.QUESTION -> "question"; PickKind.PICTURE -> null }
    is Pairs -> "pairs"
    is Build -> if (t.prompt.isEmpty()) "listen" else "build"
    is Type -> if (t.dictation) "listen" else "type"
    is Speak -> "speak"
    is NewWord -> if (t.word.pic.isEmpty()) "newword" else null
    is Rule -> "rule"
    is Flash -> "review"
    is app.echoling.domain.NewGlyph, is app.echoling.domain.Write -> "write"
    else -> null
}

/** The question of a task: a plain heading, the pet is not repeated over every task. */
@Composable
internal fun Prompt(title: String) {
    Text(title, style = T.h3.copy(color = C.ink), modifier = Modifier.fillMaxWidth().padding(top = 4.dp, bottom = 16.dp))
}

/** The leader peeking out over the answer panel with a word of its own, now and then: on a run of right answers, or to comfort. */
@Composable
private fun Visit() {
    val sp = Stage.species
    val says = Stage.says
    androidx.compose.animation.AnimatedVisibility(
        sp != null && says != null,
        enter = androidx.compose.animation.slideInVertically { it } + androidx.compose.animation.fadeIn(),
        exit = androidx.compose.animation.fadeOut(),
    ) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalAlignment = Alignment.Bottom) {
            if (sp != null) Critter(sp, frameOf(Stage.petStage, Stage.mood), 84.dp)
            Text(
                says.orEmpty(), style = T.h3.copy(color = C.ink),
                modifier = Modifier.padding(start = 6.dp, bottom = 22.dp)
                    .clip(RoundedCornerShape(16.dp)).background(C.bubble).border(1.dp, C.edge, RoundedCornerShape(16.dp)).padding(horizontal = 14.dp, vertical = 8.dp),
            )
        }
    }
}

@Composable
private fun NewWordView(t: NewWord, tts: String, w: World, step: Step) {
    step.info = true
    LaunchedEffect(t) { if (!w.settings.noAudio) Voice.say(t.word.w, tts) }
    Prompt(tr("Новое слово", "New word"))
    Column(Modifier.fillMaxWidth().card(20.dp).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        if (t.word.pic.isNotEmpty()) Pic("pic_${t.word.pic}", Modifier.size(168.dp))
        Text(t.word.w, style = T.big.copy(fontSize = 34.sp), textAlign = TextAlign.Center)
        val roman = listOf(t.word.k, t.word.r).filter { it.isNotEmpty() && it != t.word.w }.joinToString(" · ")
        if (roman.isNotEmpty() && w.settings.showRoman) Text(roman, style = T.italic)
        Spacer(Modifier.height(10.dp))
        Text(t.word.mean(app.echoling.domain.base()).joinToString(", "), style = T.body, textAlign = TextAlign.Center)
        Spacer(Modifier.height(14.dp))
        SayButton(t.word.w, tts)
        NoVoice(tts)
        // a card of one's own, right from the lesson (#15)
        Spacer(Modifier.height(10.dp))
        Link(tr("+ В мои слова", "+ To my words"), color = C.moss) { addMine(t.word) }
    }
}

/** Opens «To my words» with a course word and its meaning filled in; [example] is the sentence it was met in. */
private fun addMine(word: app.echoling.domain.Word, example: String = "") {
    Ui.addingBack = word.mean(app.echoling.domain.base()).joinToString(", ")
    Ui.adding = word.w to example
}

@Composable
private fun RuleView(t: Rule, tts: String, step: Step) {
    step.info = true
    val g = t.grammar
    Prompt(g.title.inBase())
    Text(g.note.inBase(), style = T.body)
    if (g.table.isNotEmpty()) {
        Spacer(Modifier.height(12.dp))
        Column(Modifier.fillMaxWidth().paper().padding(12.dp)) {
            for (row in g.table) Row(Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
                row.forEachIndexed { j, cell -> Text(cell, style = if (j == 0) T.ui.copy(color = C.ink2) else T.uiM, modifier = Modifier.weight(1f)) }
            }
        }
    }
    Spacer(Modifier.height(12.dp))
    for (e in g.examples) Row(Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(10.dp)).clickable { Voice.say(e.s, tts) }, verticalAlignment = Alignment.CenterVertically) {
        Icon(Ic.SPEAKER, C.moss, 18.dp)
        Spacer(Modifier.width(8.dp))
        Column {
            Text(e.s, style = T.uiM)
            Text(e.t.inBase(), style = T.small)
        }
    }
}

/** The dialog or text a question is about, folded; tap a line to hear it. */
@Composable
private fun About(d: app.echoling.domain.Dialog, tts: String) {
    var open by remember(d) { mutableStateOf(false) }
    Spacer(Modifier.height(10.dp))
    Link(if (open) tr("Скрыть текст", "Hide the text") else tr("Показать текст ещё раз", "Show the text again")) { open = !open }
    if (open) Column(Modifier.fillMaxWidth().padding(top = 6.dp).paper().padding(12.dp)) {
        // the original only: its translation would give the answer away
        for (l in d.lines) Text(l.s, style = T.uiM, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(8.dp)).clickable { Voice.say(l.s, tts) })
    }
}

@Composable
private fun PickView(t: Pick, tts: String, step: Step, locked: Boolean, hintLeft: Boolean, useHint: () -> Unit) {
    var chosen by remember(t) { mutableStateOf(-1) }
    val hidden = remember(t) { mutableStateListOf<Int>() }
    step.ready = chosen >= 0
    step.check = { (if (chosen == t.answer) Verdict.RIGHT else Verdict.WRONG) to t.options[t.answer] }
    LaunchedEffect(t) { if (t.say != null && t.kind in setOf(PickKind.LISTEN, PickKind.MEANING)) Voice.say(t.say, tts) }
    Prompt(
        when (t.kind) {
            PickKind.MEANING -> tr("Что это значит?", "What does it mean?")
            PickKind.WORD -> tr("Как это сказать?", "How do you say it?")
            PickKind.LISTEN -> tr("Что ты слышишь?", "What do you hear?")
            PickKind.PICTURE -> tr("Что на картинке?", "What is this?")
            PickKind.GAP -> tr("Вставь пропущенное", "Fill the gap")
            PickKind.QUESTION -> tr("Ответь на вопрос", "Answer the question")
        },
    )
    Push()
    when (t.kind) {
        PickKind.LISTEN -> Column(Modifier.fillMaxWidth().padding(vertical = 18.dp), horizontalAlignment = Alignment.CenterHorizontally) { SayButton(t.say!!, tts, 72.dp); NoVoice(tts) }
        PickKind.PICTURE -> Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Pic("pic_${t.pic}", Modifier.size(140.dp))
            Text(t.prompt, style = T.small)
        }
        else -> {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (t.say != null) { SayButton(t.say, tts, 44.dp, slow = false); Spacer(Modifier.width(12.dp)) }
                Column {
                    Text(t.prompt, style = T.title.copy(fontSize = if (t.prompt.length > 30) 21.sp else 26.sp))
                    if (t.roman.isNotEmpty()) Text(t.roman, style = T.italic)
                    if (t.hint.isNotEmpty()) Text(t.hint, style = T.small)
                }
            }
            if (t.say != null) NoVoice(tts)
        }
    }
    // the question is about a dialog or text met just before: it can be looked at again (#65)
    t.about?.let { d -> About(d, tts) }
    Spacer(Modifier.height(14.dp))
    t.options.forEachIndexed { j, o ->
        if (j in hidden) return@forEachIndexed
        val on = chosen == j
        val (bg, line) = when {
            locked && j == t.answer -> C.rightBg to C.right.copy(alpha = .55f)
            locked && on -> C.wrongBg to C.wrong.copy(alpha = .5f)
            on -> C.sage to C.moss2
            else -> C.card to C.frame
        }
        Box(
            Modifier.fillMaxWidth().padding(vertical = 5.dp).heightIn(min = 54.dp).choice(bg, line)
                .clickable(enabled = !locked && step.auto == null) {
                    chosen = j
                    if (t.optionsTarget && t.kind != PickKind.GAP) Voice.say(o, tts)
                    // one tap answers: no separate «Check» for a choice
                    step.auto = (if (j == t.answer) Verdict.RIGHT else Verdict.WRONG) to t.options[t.answer]
                }.padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.CenterStart,
        ) { Text(o, style = T.ui.copy(fontSize = 17.sp)) }
    }
    if (hintLeft && !locked && t.options.size >= 3) {
        Link(tr("Подсказка Нунчи: убрать лишний вариант", "Nunchi's hint: drop a wrong option")) {
            t.options.indices.firstOrNull { it != t.answer && it !in hidden }?.let { hidden += it; if (chosen == it) chosen = -1; Sfx.play("hint") }
            useHint()
        }
    }
}

@Composable
private fun PairsView(t: Pairs, tts: String, step: Step, onMiss: () -> Unit) {
    val left = remember(t) { t.pairs.indices.shuffled() }
    val right = remember(t) { t.pairs.indices.shuffled() }
    val doneL = remember(t) { mutableStateListOf<Int>() }
    val doneR = remember(t) { mutableStateListOf<Int>() }
    var l by remember(t) { mutableStateOf(-1) }
    var r by remember(t) { mutableStateOf(-1) }
    var miss by remember(t) { mutableStateOf(false) }
    step.ready = doneL.size == t.pairs.size
    LaunchedEffect(l, r) {
        if (l >= 0 && r >= 0) {
            // the same text on two cards is the same answer, whichever of them is tapped
            val same = l == r || t.pairs[l].second == t.pairs[r].second || t.pairs[l].first == t.pairs[r].first
            if (same) { Sfx.play("pair", 0.8f); doneL += l; doneR += r; l = -1; r = -1 } else { Sfx.play("pair_miss"); miss = true; onMiss(); kotlinx.coroutines.delay(500); miss = false; l = -1; r = -1 }
        }
    }
    Prompt(tr("Найди пары", "Match the pairs"))
    Push()
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Column(Modifier.weight(1f)) {
            for (k in left) PairCell(t.pairs[k].first, k in doneL, l == k, miss && l == k) { l = k; Voice.say(t.pairs[k].first, tts) }
        }
        Column(Modifier.weight(1f)) {
            for (k in right) PairCell(t.pairs[k].second, k in doneR, r == k, miss && r == k) { r = k }
        }
    }
}

@Composable
private fun PairCell(text: String, done: Boolean, on: Boolean, miss: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.fillMaxWidth().padding(vertical = 5.dp).heightIn(min = 54.dp).alpha(if (done) 0.35f else 1f)
            .choice(if (miss) C.wrongBg else if (on) C.sage else C.card, if (miss) C.wrong.copy(alpha = .5f) else if (on) C.moss2 else C.frame)
            .clickable(enabled = !done, onClick = onClick).padding(10.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = T.ui, textAlign = TextAlign.Center) }
}

@Composable
private fun BuildView(t: Build, tts: String, step: Step, locked: Boolean) {
    val picked = remember(t) { mutableStateListOf<Int>() }
    step.ready = picked.isNotEmpty()
    step.check = {
        val answer = picked.joinToString(if (t.joinSpaces) " " else "") { t.tiles[it] }
        step.answer = answer
        val (v, r) = Check.verdict(answer, t.right, spaces = t.joinSpaces, typos = 0)
        // built in the learner's own language: the words are what counts, not their order (#18); the usual order is shown
        val loose = if (v == Verdict.WRONG && !t.toTarget) t.right.firstOrNull { Check.sameWords(answer, it) } else null
        if (loose != null) Verdict.RIGHT to loose else (if (v == Verdict.ACCENTS) Verdict.RIGHT else v) to r
    }
    LaunchedEffect(t) { if (t.prompt.isEmpty() && t.say != null) Voice.say(t.say, tts) }
    Prompt(if (t.prompt.isEmpty()) tr("Собери то, что слышишь", "Build what you hear") else tr("Переведи", "Translate"))
    Push()
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (t.say != null && (!t.toTarget || t.prompt.isEmpty())) { SayButton(t.say, tts, if (t.prompt.isEmpty()) 64.dp else 44.dp, slow = t.prompt.isEmpty()); Spacer(Modifier.width(12.dp)) }
        Column {
            if (t.prompt.isNotEmpty()) Text(t.prompt, style = T.title.copy(fontSize = 22.sp))
            if (t.roman.isNotEmpty()) Text(t.roman, style = T.italic)
        }
    }
    if (t.say != null && (!t.toTarget || t.prompt.isEmpty())) NoVoice(tts)
    Spacer(Modifier.height(14.dp))
    // Arabic and Hebrew tiles run right to left, as the sentence does
    val dir = if (t.toTarget && tts.substringBefore('-') in app.echoling.domain.Tongue.RTL) androidx.compose.ui.unit.LayoutDirection.Rtl
        else androidx.compose.ui.platform.LocalLayoutDirection.current
    // a tile can also be dragged: from the bank to its place in the answer, or along the answer, or out of it (#67)
    val rtl = dir == androidx.compose.ui.unit.LayoutDirection.Rtl
    val spots = remember(t) { mutableStateMapOf<Int, androidx.compose.ui.geometry.Rect>() }
    var answerBox by remember(t) { mutableStateOf(androidx.compose.ui.geometry.Rect.Zero) }
    var dragged by remember(t) { mutableStateOf(-1) }
    var shift by remember(t) { mutableStateOf(androidx.compose.ui.geometry.Offset.Zero) }
    fun drop(k: Int, from: androidx.compose.ui.geometry.Rect) {
        val at = from.center + shift
        val was = picked.indexOf(k)
        if (!answerBox.inflate(24f).contains(at)) {
            if (was >= 0) { picked.removeAt(was); Sfx.play("tile_out", 0.7f) }
            return
        }
        val others = picked.filter { it != k }
        // the first tile the drop point comes before, reading line by line
        val before = others.indexOfFirst { o ->
            val r = spots[o] ?: return@indexOfFirst false
            at.y < r.top || (at.y <= r.bottom && (if (rtl) at.x > r.center.x else at.x < r.center.x))
        }
        picked.clear(); picked.addAll(others)
        picked.add(if (before < 0) picked.size else before, k)
        if (was < 0) { if (t.toTarget) Voice.say(t.tiles[k], tts) else Sfx.play("tile_in", 0.7f) } else Sfx.play("tile_in", 0.5f)
    }
    fun Modifier.draggable(k: Int): Modifier = if (locked) this else this
        .onGloballyPositioned { if (dragged != k) spots[k] = it.boundsInWindow() }
        .zIndex(if (dragged == k) 1f else 0f)
        .graphicsLayer { if (dragged == k) { translationX = shift.x; translationY = shift.y } }
        .pointerInput(t, k) {
            detectDragGestures(
                onDragStart = { dragged = k; shift = androidx.compose.ui.geometry.Offset.Zero },
                onDrag = { ch, d -> ch.consume(); shift += d },
                onDragEnd = { spots[k]?.let { drop(k, it) }; dragged = -1; shift = androidx.compose.ui.geometry.Offset.Zero },
                onDragCancel = { dragged = -1; shift = androidx.compose.ui.geometry.Offset.Zero },
            )
        }
    androidx.compose.runtime.CompositionLocalProvider(androidx.compose.ui.platform.LocalLayoutDirection provides dir) {
        Box(Modifier.fillMaxWidth().heightIn(min = 110.dp).onGloballyPositioned { answerBox = it.boundsInWindow() }.paper(16.dp).padding(10.dp)) {
            Wrap {
                for (k in picked) key(k) { Tile(t.tiles[k], true, modifier = Modifier.draggable(k)) { if (!locked) { picked.remove(k); Sfx.play("tile_out", 0.7f) } } }
            }
        }
        Spacer(Modifier.height(16.dp))
        Wrap {
            t.tiles.forEachIndexed { k, s ->
                Tile(s, false, ghost = k in picked, modifier = if (k in picked) Modifier else Modifier.draggable(k)) { if (!locked && k !in picked) { picked += k; if (t.toTarget) Voice.say(s, tts) else Sfx.play("tile_in", 0.7f) } }
            }
        }
    }
}

@Composable
private fun Tile(text: String, placed: Boolean, ghost: Boolean = false, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.padding(bottom = 3.dp).heightIn(min = 44.dp).then(if (ghost) Modifier.clip(RoundedCornerShape(12.dp)).background(C.paper3) else Modifier.choice(C.card, C.frame, 12.dp))
            .clickable(enabled = !ghost, onClick = onClick).padding(horizontal = 14.dp, vertical = 9.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = T.ui.copy(fontSize = 17.sp, color = if (ghost) Color.Transparent else C.ink)) }
}

/** Letters a Russian or English keyboard doesn't have, per language. */
private val LETTERS = mapOf(
    "es" to "áéíóúñü¿¡", "fr" to "éèêàâçùûîôëïœ", "de" to "äöüß", "it" to "àèéìòù", "pt" to "áâãàçéêíóôõú", "ru" to "ёъ", "tr" to "çğıöşü",
    "nl" to "éëïöü", "pl" to "ąćęłńóśźż", "sv" to "åäö",
)

@Composable
private fun TypeView(t: Type, tts: String, step: Step, typos: Int, locked: Boolean, submit: () -> Unit) {
    var text by remember(t) { mutableStateOf("") }
    step.ready = text.isNotBlank()
    step.check = { step.answer = text; Check.verdict(text, t.right, t.spaces, typos) }
    LaunchedEffect(t) { if (t.dictation && t.say != null) Voice.say(t.say, tts) }
    Prompt(if (t.dictation) tr("Напиши, что слышишь", "Type what you hear") else tr("Напиши на изучаемом языке", "Type it in the language"))
    Push()
    if (t.dictation && t.say != null) Column(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) { SayButton(t.say, tts, 64.dp); NoVoice(tts) }
    else Text(t.prompt, style = T.title.copy(fontSize = 22.sp))
    Spacer(Modifier.height(14.dp))
    Field(text, { if (!locked) text = it }, tr("Ответ", "Answer"), Modifier.fillMaxWidth(), single = false, lines = 3,
        done = androidx.compose.ui.text.input.ImeAction.Done, autoFocus = !locked,
        lang = if (t.toTarget || t.dictation) tts.substringBefore('-') else app.echoling.domain.base()) {
        if (text.isNotBlank() && !locked) submit()
    }
    // first and last letters, when several answers would fit (#26)
    var hinted by remember(t) { mutableStateOf(false) }
    val target = t.right.firstOrNull().orEmpty()
    // a script without letters (#44): then the reading the keyboard needs, then the whole answer – to type it over yourself
    var level by remember(t) { mutableIntStateOf(0) }
    val ladder = t.roman.isNotEmpty() && t.toTarget && !t.dictation
    if (hinted) Text(app.echoling.domain.lettersHint(target), style = T.uiM.copy(color = C.moss, letterSpacing = 1.sp), modifier = Modifier.padding(top = 8.dp))
    if (level >= 1) Text(t.roman, style = T.uiM.copy(color = C.moss), modifier = Modifier.padding(top = 6.dp))
    if (level >= 2) Text(target, style = T.title.copy(color = C.moss, fontSize = 20.sp), modifier = Modifier.padding(top = 2.dp))
    if (level >= 2) Text(tr("Перепечатай сам – так запомнится лучше.", "Type it over yourself – it sticks better."), style = T.tiny.copy(color = C.ink2))
    if (!locked && target.isNotEmpty()) when {
        !hinted -> Link(tr("Подсказка: первая и последняя буквы", "Hint: first and last letters"), Modifier.padding(top = 8.dp)) { hinted = true }
        ladder && level == 0 -> Link(tr("Подсказка: показать чтение", "Hint: show the reading"), Modifier.padding(top = 8.dp)) { level = 1 }
        ladder && level == 1 -> Link(tr("Подсказка: показать фразу целиком", "Hint: show the whole answer"), Modifier.padding(top = 8.dp)) { level = 2 }
    }
    val extra = if (t.toTarget || t.dictation) LETTERS[tts.substringBefore('-')].orEmpty() else ""
    // letters of the language a usual keyboard lacks: said what they are for, or they look like a mistake
    if (extra.isNotEmpty() && !locked) Text(tr("Этих букв может не быть на клавиатуре – нажми, чтобы вставить:", "Your keyboard may lack these letters – tap to insert:"), style = T.tiny.copy(color = C.ink2), modifier = Modifier.padding(top = 10.dp))
    if (extra.isNotEmpty() && !locked) Wrap(Modifier.padding(top = 6.dp), gap = 6.dp) {
        for (ch in extra) Box(
            Modifier.size(42.dp).clip(RoundedCornerShape(10.dp)).background(C.card).border(1.dp, C.edge, RoundedCornerShape(10.dp))
                .clickable { text += ch },
            contentAlignment = Alignment.Center,
        ) { Text(ch.toString(), style = T.ui.copy(fontSize = 18.sp)) }
    }
}

@Composable
private fun SpeakView(t: Speak, step: Step, locked: Boolean, store: Store, onMute: () -> Unit) {
    var heard by remember(t) { mutableStateOf<List<String>>(emptyList()) }
    var flags by remember(t) { mutableStateOf<List<Boolean>?>(null) }
    var tries by remember(t) { mutableIntStateOf(0) }
    val spaces = t.tts.substringBefore('-') !in app.echoling.domain.Tongue.NOSPACE
    fun judge(list: List<String>) {
        heard = list
        val (f, pass) = Check.spoken(list, t.text, spaces)
        flags = f
        tries++
        if (pass) step.auto = Verdict.RIGHT to t.text
        else if (tries >= 3) step.auto = Verdict.WRONG to t.text
    }
    // the system's own window, only when the app may not listen itself
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { res ->
        if (res.resultCode != Activity.RESULT_OK) return@rememberLauncherForActivityResult
        judge(res.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS).orEmpty())
    }
    val ctx = LocalContext.current
    // listening in the app: the phrase stays in sight, the button breathes with the voice
    var listening by remember(t) { mutableStateOf(false) }
    var level by remember(t) { mutableStateOf(0f) }
    var partial by remember(t) { mutableStateOf("") }
    val recognizer = remember(t) {
        if (android.speech.SpeechRecognizer.isRecognitionAvailable(ctx)) android.speech.SpeechRecognizer.createSpeechRecognizer(ctx) else null
    }
    DisposableEffect(recognizer) { onDispose { recognizer?.destroy() } }
    fun listen() {
        val r = recognizer ?: return run { runCatching { launcher.launch(Voice.listenIntent(t.tts, t.text)) } }
        r.setRecognitionListener(object : android.speech.RecognitionListener {
            override fun onReadyForSpeech(params: android.os.Bundle?) { listening = true; partial = "" }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) { level = ((rmsdB + 2f) / 12f).coerceIn(0f, 1f) }
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { level = 0f }
            override fun onError(error: Int) {
                listening = false; level = 0f
                if (error == android.speech.SpeechRecognizer.ERROR_NO_MATCH || error == android.speech.SpeechRecognizer.ERROR_SPEECH_TIMEOUT) {
                    Ui.toast = tr("Не расслышал – попробуй ещё раз", "Didn't catch that – try again")
                } else Ui.toast = tr("Распознавание сейчас недоступно", "Speech recognition isn't available right now")
            }
            override fun onResults(results: android.os.Bundle?) {
                listening = false; level = 0f
                judge(results?.getStringArrayList(android.speech.SpeechRecognizer.RESULTS_RECOGNITION).orEmpty())
            }
            override fun onPartialResults(partialResults: android.os.Bundle?) {
                partial = partialResults?.getStringArrayList(android.speech.SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty()
            }
            override fun onEvent(eventType: Int, params: android.os.Bundle?) {}
        })
        Voice.stop()
        r.startListening(Voice.listenIntent(t.tts, t.text).putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true))
    }
    val askMic = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { ok ->
        if (ok) listen() else runCatching { launcher.launch(Voice.listenIntent(t.tts, t.text)) }
    }
    if (t.shadow) LaunchedEffect(t) { Voice.say(t.text, t.tts) }
    Prompt(if (t.shadow) tr("Послушай и повтори", "Listen and repeat") else tr("Скажи вслух", "Say it aloud"))
    Push()
    if (t.shadow) Text(tr("Повтори сразу за голосом, с той же мелодией. Можно сначала медленно.", "Repeat right after the voice, with the same tune. Slow first is fine."),
        style = T.small, modifier = Modifier.padding(bottom = 8.dp))
    Spacer(Modifier.height(4.dp))
    Column(Modifier.fillMaxWidth().card(20.dp).padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            SayButton(t.text, t.tts, 44.dp, slow = t.shadow)
            Spacer(Modifier.width(12.dp))
            val f = flags
            val words = if (spaces) t.text.split(' ') else t.text.map { it.toString() }
            Text(buildAnnotatedString {
                words.forEachIndexed { j, wd ->
                    val ok = f?.getOrNull(if (spaces) j else j)
                    withStyle(SpanStyle(color = when (ok) { true -> C.right; false -> C.wrong; null -> C.ink })) { append(wd) }
                    if (spaces && j < words.size - 1) append(" ")
                }
            }, style = T.title.copy(fontSize = 22.sp))
        }
        NoVoice(t.tts)
        if (t.roman.isNotEmpty()) Text(t.roman, style = T.italic)
        Text(t.meaning, style = T.small)
    }
    if (listening && partial.isNotEmpty()) Text(partial, style = T.small.copy(color = C.ink2), modifier = Modifier.padding(top = 8.dp))
    else if (heard.isNotEmpty()) Text(tr("Услышано: ", "Heard: ") + heard.first(), style = T.small, modifier = Modifier.padding(top = 8.dp))
    if (tries in 1..2 && step.auto == null) Text(tr("Ещё разок, чуть медленнее", "Once more, a little slower"), style = T.small.copy(color = C.wrong))
    Spacer(Modifier.height(24.dp))
    if (!locked) Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        val ring by androidx.compose.animation.core.animateFloatAsState(if (listening) 1f + level * 0.35f else 1f, label = "ring")
        Box(Modifier.size(150.dp), contentAlignment = Alignment.Center) {
            if (listening) Box(Modifier.size(84.dp).graphicsLayer { scaleX = ring * 1.25f; scaleY = ring * 1.25f }.clip(CircleShape).background(C.moss.copy(alpha = 0.22f)))
            Box(Modifier.size(84.dp).clip(CircleShape).background(if (listening) C.moss2 else C.moss).clickable {
                when {
                    listening -> recognizer?.stopListening()
                    recognizer == null -> runCatching { launcher.launch(Voice.listenIntent(t.tts, t.text)) }.onFailure {
                        Ui.toast = tr("На телефоне нет распознавания речи", "This phone has no speech recognition")
                    }
                    androidx.core.content.ContextCompat.checkSelfPermission(ctx, android.Manifest.permission.RECORD_AUDIO) == android.content.pm.PackageManager.PERMISSION_GRANTED -> listen()
                    else -> askMic.launch(android.Manifest.permission.RECORD_AUDIO)
                }
            }, contentAlignment = Alignment.Center) { Icon(Ic.MIC, C.white, 38.dp) }
        }
        // the line is always there, so nothing jumps when listening starts
        Text(if (listening) tr("Слушаю…", "Listening…") else " ", style = T.small.copy(color = C.moss))
        Spacer(Modifier.height(8.dp))
        Link(tr("Не могу сейчас говорить", "Can't speak now")) {
            store.settings { it.copy(noMicUntil = System.currentTimeMillis() + 3600_000) }
            onMute()
            step.auto = Verdict.RIGHT to ""
            Ui.toast = tr("Час без заданий на говорение", "No speaking tasks for an hour")
        }
    }
}

@Composable
private fun StoryView(t: Story, tts: String, w: World, step: Step) {
    step.info = true
    val open = remember(t) { mutableStateMapOf<Int, Boolean>() }
    val sceneCtx = LocalContext.current
    val scene = remember(t.pic) { t.pic.split('|').firstOrNull { it.isNotEmpty() && app.echoling.ui.kit.Art.get(sceneCtx, it) != null } }
    if (scene != null) Box(Modifier.fillMaxWidth().padding(bottom = 8.dp), contentAlignment = Alignment.Center) {
        app.echoling.ui.kit.Pic(scene, Modifier.size(if (scene.startsWith("scn_")) 220.dp else 132.dp).clip(RoundedCornerShape(18.dp)))
    }
    Prompt(if (t.phrases) tr("Фразы раздела", "The section's phrases") + ": " + t.dialog.title.inBase() else t.dialog.title.inBase())
    Text(if (t.phrases) tr("Нажми на фразу, чтобы услышать её и увидеть перевод", "Tap a phrase to hear it and see the translation")
        else tr("Нажми на реплику, чтобы услышать её и увидеть перевод", "Tap a line to hear it and see the translation"), style = T.small)
    Spacer(Modifier.height(12.dp))
    // separate sentences of a section are a list of phrases, not a talk: nobody says them to anybody (#34)
    if (t.phrases) {
        Column(Modifier.fillMaxWidth().card(20.dp).padding(horizontal = 16.dp, vertical = 8.dp)) {
            t.dialog.lines.forEachIndexed { j, l ->
                if (j > 0) Box(Modifier.fillMaxWidth().height(1.dp).background(C.edge))
                Column(Modifier.fillMaxWidth().clickable { open[j] = true; Voice.say(l.s, tts) }.padding(vertical = 10.dp)) {
                    Text(l.s, style = T.ui.copy(fontSize = 17.sp))
                    if (l.r.isNotEmpty() && w.settings.showRoman) Text(l.r, style = T.tiny)
                    if (open[j] == true) Text(l.t.inBase(), style = T.small.copy(color = C.moss))
                }
            }
        }
        return
    }
    val leader = w.leader
    t.dialog.lines.forEachIndexed { j, l ->
        val pet = l.who == "pet"
        Row(Modifier.fillMaxWidth().padding(vertical = 5.dp), horizontalArrangement = if (pet) Arrangement.Start else Arrangement.End, verticalAlignment = Alignment.Bottom) {
            if (pet && leader != null) { Critter(leader.species, frameOf(leader.stage, Mood.IDLE), 36.dp, breathe = false); Spacer(Modifier.width(6.dp)) }
            Column(
                Modifier.fillMaxWidth(0.82f).clip(RoundedCornerShape(16.dp)).background(if (pet) C.card else C.sage)
                    .border(1.dp, C.edge, RoundedCornerShape(16.dp)).clickable { open[j] = true; Voice.say(l.s, tts) }.padding(12.dp),
            ) {
                Text(l.s, style = T.ui.copy(fontSize = 17.sp))
                if (l.r.isNotEmpty() && w.settings.showRoman) Text(l.r, style = T.tiny)
                if (open[j] == true) Text(l.t.inBase(), style = T.small)
            }
        }
    }
}

/** The chapter's text: one sentence after another like a page; a tap reads a sentence and shows what it means, or the whole text is heard. */
@Composable
private fun ReadingView(t: app.echoling.domain.Reading, tts: String, w: World, step: Step) {
    step.info = true
    val open = remember(t) { mutableStateMapOf<Int, Boolean>() }
    var all by remember(t) { mutableStateOf(false) }
    Prompt(t.text.title.inBase().ifEmpty { tr("Прочитай", "Read") })
    Text(tr("Нажми на предложение – услышишь его и увидишь перевод", "Tap a sentence to hear it and see what it means"), style = T.small)
    Row(Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 6.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Ghost(tr("Слушать весь текст", "Hear it all"), Modifier.weight(1f)) { Voice.say(t.text.lines.joinToString(" ") { it.s }, tts) }
        Ghost(if (all) tr("Скрыть перевод", "Hide translation") else tr("Весь перевод", "All translation"), Modifier.weight(1f)) { all = !all }
    }
    Column(Modifier.fillMaxWidth().card(20.dp).padding(horizontal = 16.dp, vertical = 12.dp)) {
        t.text.lines.forEachIndexed { j, l ->
            val shown = all || open[j] == true
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { open[j] = !(open[j] ?: false); Voice.say(l.s, tts) }.padding(vertical = 6.dp, horizontal = 4.dp)) {
                Text(l.s, style = T.ui.copy(fontSize = 18.sp, lineHeight = 26.sp))
                if (l.r.isNotEmpty() && w.settings.showRoman) Text(l.r, style = T.tiny)
                if (shown) Text(l.t.inBase(), style = T.small.copy(color = C.moss))
            }
        }
    }
}

@Composable
private fun FlashView(t: Flash, deck: Long, step: Step, onGrade: (Grade) -> Unit) {
    var shown by remember(t) { mutableStateOf(false) }
    val ctx = LocalContext.current
    step.info = false
    Spacer(Modifier.height(20.dp))
    Column(Modifier.fillMaxWidth().card(20.dp).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        if (t.picture.isNotEmpty()) {
            val f = java.io.File(app.echoling.data.Decks.media(ctx, deck), t.picture)
            val bmp = remember(f) { runCatching { android.graphics.BitmapFactory.decodeFile(f.path)?.asImageBitmap() }.getOrNull() }
            if (bmp != null) androidx.compose.foundation.Image(bmp, null, Modifier.size(140.dp))
        }
        Text(t.front, style = T.big.copy(fontSize = 30.sp), textAlign = TextAlign.Center)
        if (shown) {
            Spacer(Modifier.height(14.dp))
            Box(Modifier.fillMaxWidth().height(1.dp).background(C.edge))
            Spacer(Modifier.height(14.dp))
            Text(t.back, style = T.body, textAlign = TextAlign.Center)
            if (t.example.isNotEmpty()) Text(t.example, style = T.italic, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
        }
    }
    Push()
    Spacer(Modifier.height(24.dp))
    if (!shown) Btn(tr("Показать ответ", "Show the answer"), Modifier.fillMaxWidth()) { shown = true }
    else Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Ghost(tr("Не помню", "Again"), Modifier.weight(1f), color = C.wrong) { onGrade(Grade.AGAIN) }
        Ghost(tr("С трудом", "Hard"), Modifier.weight(1f)) { onGrade(Grade.HARD) }
        Ghost(tr("Помню", "Good"), Modifier.weight(1f), color = C.right) { onGrade(Grade.GOOD) }
        Ghost(tr("Легко", "Easy"), Modifier.weight(1f), color = C.moss) { onGrade(Grade.EASY) }
    }
}
