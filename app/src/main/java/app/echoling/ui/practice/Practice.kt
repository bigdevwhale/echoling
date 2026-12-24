package app.echoling.ui.practice

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.echoling.data.Courses
import app.echoling.data.Decks
import app.echoling.data.Store
import app.echoling.domain.Abilities
import app.echoling.domain.Ability
import app.echoling.domain.Engine
import app.echoling.domain.Flash
import app.echoling.domain.Keys
import app.echoling.domain.Lesson
import app.echoling.domain.LessonKind
import app.echoling.domain.Maker
import app.echoling.domain.Outing
import app.echoling.domain.Studied
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.tr
import app.echoling.ui.Screen
import app.echoling.ui.Ui
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Field
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Section
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.card
import app.echoling.ui.kit.tinted
import androidx.compose.foundation.layout.offset
import app.echoling.ui.kit.paper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

/** Practice: what is due, mistakes, listening, speaking, grammar; outings; own decks. */
@Composable
fun PracticeScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val lang = w.settings.course
    val course = remember(lang) { Courses.get(ctx, lang) }
    val now = System.currentTimeMillis()
    val st = remember(course, w.progress) { course?.let { Studied(it, w.progress) } }
    val ab = Abilities.of(w)
    fun maker() = Maker(course!!, w, Random(System.nanoTime()), System.currentTimeMillis())
    Column(Modifier.fillMaxSize().statusBarsPadding().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
        Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(tr("Практика", "Practice"), style = T.title, modifier = Modifier.weight(1f))

            Row(Modifier.card(18.dp).clickable { Ui.go(Screen.Diary) }.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.CHART, C.moss, 18.dp)
                Spacer(Modifier.width(6.dp))
                Text(tr("Дневник", "Diary"), style = T.uiM.copy(color = C.moss))
            }
            Spacer(Modifier.width(8.dp))
            Row(Modifier.card(18.dp).clickable { Ui.go(Screen.Passport) }.padding(start = 6.dp, end = 12.dp, top = 2.dp, bottom = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                Stamp(0, Modifier.size(28.dp))
                Spacer(Modifier.width(4.dp))
                Text(tr("Паспорт", "Passport"), style = T.uiM.copy(color = C.moss))
            }
        }
        if (course != null && st != null) {
            val diary = remember(w) { app.echoling.domain.Diary(w, lang, store.today(), now) }
            CoachCard(store, w, diary)
            val due = Engine.dueCount(w, lang, now)
            val mistakes = w.mistakes.count { it.key.startsWith("$lang|") }
            val some = st.words.isNotEmpty()
            Section(tr("Тренировки", "Workouts"))
            ScriptCard(w)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Tile(Ic.CARDS, C.moss, tr("Повторение", "Review"), if (due > 0) tr("пора: $due", "due: $due") else tr("всё свежее", "all fresh"), Modifier.weight(1f), some, badge = due) {
                    Ui.start(maker().review(if (ab.has(Ability.DEBT) && due > 50) 10 else 15))
                }
                Tile(Ic.PEN, C.wrong, tr("Ошибки", "Mistakes"), if (mistakes > 0) tr("разобрать: $mistakes", "to fix: $mistakes") else tr("ошибок нет", "none yet"), Modifier.weight(1f), mistakes > 0, badge = mistakes) { Ui.start(maker().mistakes(12)) }
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Tile(Ic.EAR, C.dew, tr("На слух", "Listening"), tr("слушай и выбирай", "listen and pick"), Modifier.weight(1f), some && !w.settings.noAudio) { Ui.start(maker().listening(st, 10)) }
                Tile(Ic.SHADOW, C.rose, tr("Тень", "Shadowing"), tr("повторяй за голосом", "repeat after the voice"), Modifier.weight(1f), st.sentences.isNotEmpty() && !w.settings.noAudio) { Ui.start(maker().shadowing(st, 8)) }
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Tile(Ic.MICP, C.gold, tr("Говорение", "Speaking"), tr("скажи сам", "say it yourself"), Modifier.weight(1f), st.sentences.isNotEmpty()) { Ui.start(maker().speaking(st, 8)) }
                Tile(Ic.TILES, C.moss2, tr("Грамматика", "Grammar"), tr("правил: ${st.grammar.size}", "rules: ${st.grammar.size}"), Modifier.weight(1f), st.grammar.isNotEmpty()) { Ui.start(maker().grammarDrill(st, 12)) }
            }
            Spacer(Modifier.height(10.dp))
            Row(Modifier.fillMaxWidth().alpha(if (some) 1f else 0.5f).card(16.dp).clickable(enabled = some) { Ui.start(maker().review(5)) }.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.BOLT, C.ink, 22.dp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(tr("Две минуты", "Two minutes"), style = T.uiM)
                    Text(tr("5 быстрых карточек – в очереди, в лифте, пока закипает чайник", "5 quick cards – in a queue, a lift, while the kettle boils"), style = T.tiny)
                }
            }
            Spacer(Modifier.height(10.dp))
            // only writing, nothing to pick from (#27)
            Row(Modifier.fillMaxWidth().alpha(if (some) 1f else 0.5f).card(16.dp).clickable(enabled = some) { Ui.start(maker().writing(st, 10)) }.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.PEN, C.ink, 22.dp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(tr("Письмо", "Writing"), style = T.uiM)
                    Text(tr("10 слов и фраз: только набирать самому, без вариантов ответа", "10 words and phrases to type yourself, no options to pick from"), style = T.tiny)
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(Modifier.fillMaxWidth().alpha(if (st.words.size >= 8) 1f else 0.5f).card(16.dp).clickable(enabled = st.words.size >= 8) { Ui.start(maker().vocabQuiz(st, 15)) }
                .padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.BOOK, C.ink, 22.dp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(tr("Весь словарь", "All words"), style = T.uiM)
                    Text(if (st.words.size < 8) tr("Откроется, когда выучишь 8 слов", "Opens once you know 8 words")
                        else tr("15 слов из всех глав: и свежие, и те, что могли забыться. Слов в словаре: ${st.words.distinctBy { it.id }.size}",
                            "15 words from every chapter: fresh ones and ones that may have slipped. Words known: ${st.words.distinctBy { it.id }.size}"), style = T.tiny)
                }
            }
            Spacer(Modifier.height(10.dp))
            // a minute against the clock; the record to beat is the learner's own
            val best = w.records[lang] ?: 0
            Row(Modifier.fillMaxWidth().alpha(if (st.words.size >= 8) 1f else 0.5f).card(16.dp).clickable(enabled = st.words.size >= 8) { Ui.start(maker().blitz(st)) }
                .padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.HOURGLASS, C.ink, 22.dp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(tr("Блиц: 60 секунд", "Blitz: 60 seconds"), style = T.uiM)
                    Text(if (st.words.size < 8) tr("Откроется, когда выучишь 8 слов", "Opens once you know 8 words")
                        else if (best > 0) tr("Сколько слов успеешь? Твой рекорд: $best", "How many words in a minute? Your record: $best")
                        else tr("Сколько слов успеешь за минуту?", "How many words in a minute?"), style = T.tiny)
                }
            }
            Spacer(Modifier.height(10.dp))
            // the words learned, in sentences to read, hear and turn over (#61)
            Row(Modifier.fillMaxWidth().alpha(if (some) 1f else 0.5f).card(16.dp).clickable(enabled = some) { Ui.go(Screen.InUse) }.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.LENS, C.ink, 22.dp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(tr("Слова в предложениях", "Words in sentences"), style = T.uiM)
                    Text(tr("Все слова, что ты учишь, – в коротких фразах: прочитай, послушай, вспомни перевод", "Every word you study in short sentences: read, listen, recall the meaning"), style = T.tiny)
                }
                Icon(Ic.RIGHT, C.faint, 18.dp)
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Ghost(tr("Словарь", "Words"), Modifier.weight(1f)) { Ui.wordsHard = false; Ui.go(Screen.Words) }
                Ghost(tr("Правила", "Rules"), Modifier.weight(1f)) { Ui.go(Screen.Grammar) }
            }
            Section(tr("Вылазки", "Outings"))
            OutingsCard(w)
            Section(tr("Как учить", "How to learn"))
            val articles = remember(lang) { Courses.articles(ctx, lang) }
            val next = app.echoling.domain.Guide.next(articles, w.read, app.echoling.domain.Tips.level(course, w.progress), store.today())
            if (next != null) ArticleCard(next, false, big = true)
            Spacer(Modifier.height(8.dp))
            Row(Modifier.fillMaxWidth().card(16.dp).clickable { Ui.go(Screen.Library) }.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.LIBRARY, C.ink, 26.dp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(tr("Читальня", "Library"), style = T.uiM)
                    Text(tr("Как учить язык: память, слушание, привычка. Прочитано ${articles.count { it.id in w.read }} из ${articles.size}",
                        "How to learn: memory, listening, habit. Read ${articles.count { it.id in w.read }} of ${articles.size}"), style = T.tiny)
                }
                Icon(Ic.RIGHT, C.faint, 18.dp)
            }
        }
        Section(tr("Вне приложения", "Outside the app"))
        TodayTip(store, w)
        Spacer(Modifier.height(6.dp))
        Ghost(tr("Все советы", "All tips"), Modifier.fillMaxWidth()) { Ui.go(Screen.Tips) }
        Section(tr("Свои колоды", "Own decks"))
        val decks = w.decks.filter { it.lang == lang }
        if (decks.isEmpty()) Text(tr("Собери свою колоду по теме – книге, сериалу, поездке – и проходи по ней квиз. Ещё можно импортировать колоду Anki или таблицу CSV или добавлять слова через «Поделиться» из любого приложения.", "Make your own deck on a topic – a book, a show, a trip – and take quizzes on it. You can also import an Anki deck or a CSV table, or add words with «Share» from any app."), style = T.small)
        for (d in decks) {
            val due = w.cards.count { (k, c) -> k.startsWith("d${d.id}|") && c.due() <= now }
            val fresh = d.size - w.cards.count { it.key.startsWith("d${d.id}|") }
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp).paper(12.dp).clickable { openDeck(d.id) }.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Ic.CARDS, C.ink, 20.dp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(deckName(d.id, d.name), style = T.uiM)
                    Text(tr("Карточек: ${d.size} · пора: $due · новых: $fresh", "${d.size} cards · due: $due · new: $fresh"), style = T.tiny)
                }
                Icon(Ic.RIGHT, C.faint, 18.dp)
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Ghost(tr("Новая колода", "New deck"), Modifier.weight(1f)) { openDeck(Decks.NEW) }
            Ghost(tr("Импорт", "Import"), Modifier.weight(1f)) { Ui.go(Screen.Import) }
        }
        Spacer(Modifier.height(24.dp))
    }
}

/** Twenty cards of a deck: what is due, then new ones in order. */
fun startDeck(ctx: android.content.Context, w: World, id: Long) {
    val d = Decks.load(ctx, id) ?: return
    val now = System.currentTimeMillis()
    val due = d.notes.indices.filter { w.cards[Keys.deck(id, it)]?.let { c -> c.due() <= now } == true }
    val fresh = d.notes.indices.filter { !w.cards.containsKey(Keys.deck(id, it)) }
    val pick = (due.shuffled() + fresh.take(10)).take(20)
    if (pick.isEmpty()) { Ui.toast = tr("В этой колоде пока нечего повторять", "Nothing due in this deck yet"); return }
    val tasks = pick.map { i -> val n = d.notes[i]; Flash(n.front, n.back, n.example, n.picture, Keys.deck(id, i)) }
    Ui.start(Lesson(LessonKind.REVIEW, w.settings.course, tasks, title = d.name, deck = id))
}

@Composable
private fun Tile(ic: Ic, tint: androidx.compose.ui.graphics.Color, title: String, sub: String, modifier: Modifier, enabled: Boolean, badge: Int = 0, onClick: () -> Unit) {
    // a white card: the picture, the name, one line under it; a coloured count when something waits
    Column(modifier.height(118.dp).card(16.dp).clickable(enabled = enabled, onClick = onClick).padding(horizontal = 14.dp, vertical = 12.dp)) {
        Row(verticalAlignment = Alignment.Top) {
            Box(Modifier.alpha(if (enabled) 1f else 0.4f)) { Icon(ic, tint, 26.dp) }
            Spacer(Modifier.weight(1f))
            if (badge > 0 && enabled) Text("$badge", style = T.tiny.copy(color = C.white, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
                modifier = Modifier.clip(androidx.compose.foundation.shape.RoundedCornerShape(10.dp)).background(tint).padding(horizontal = 8.dp, vertical = 2.dp))
        }
        Spacer(Modifier.weight(1f))
        Text(title, style = T.uiM.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold, color = if (enabled) C.ink else C.faint))
        if (sub.isNotEmpty()) Text(sub, style = T.tiny, maxLines = 1)
    }
}

/** Importing an Anki package or a table: read, show the fields, choose front and back, keep. */
@Composable
fun ImportScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var raw by remember { mutableStateOf<Decks.Raw?>(null) }
    var map by remember { mutableStateOf<Decks.Mapping?>(null) }
    var busy by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri ?: return@rememberLauncherForActivityResult
        busy = true; error = ""
        scope.launch {
            runCatching { withContext(Dispatchers.IO) { Decks.read(ctx, uri) } }
                .onSuccess { raw = it; map = Decks.guess(it) }
                .onFailure { error = tr("Не получилось прочитать файл: ", "Couldn't read the file: ") + (it.message ?: "") }
            busy = false
        }
    }
    Column(Modifier.fillMaxSize().statusBarsPadding().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
        TopBar(tr("Импорт", "Import")) { raw?.dir?.deleteRecursively(); Ui.back() }
        val r = raw
        val m = map
        if (r == null || m == null) {
            Text(tr("Колода Anki (.apkg, .colpkg) или таблица (.csv, .tsv, .txt): первый столбец – слово, второй – перевод, третий – пример. Картинки из колод Anki сохраняются.",
                "An Anki deck (.apkg, .colpkg) or a table (.csv, .tsv, .txt): first column the word, second the meaning, third an example. Pictures from Anki decks are kept."), style = T.body)
            Text(tr("Колода будет учиться для языка: ${Tongue.of(w.settings.course).title}", "The deck is studied for: ${Tongue.of(w.settings.course).title}"), style = T.small, modifier = Modifier.padding(top = 8.dp))
            Spacer(Modifier.height(16.dp))
            Btn(if (busy) tr("Читаю…", "Reading…") else tr("Выбрать файл", "Choose a file"), Modifier.fillMaxWidth(), enabled = !busy) { pick.launch(arrayOf("*/*")) }
            if (error.isNotEmpty()) Text(error, style = T.small.copy(color = C.wrong), modifier = Modifier.padding(top = 8.dp))
            return@Column
        }
        Text(r.name, style = T.title)
        Text(tr("Карточек: ${r.rows.size}", "Cards: ${r.rows.size}"), style = T.small)
        Spacer(Modifier.height(12.dp))
        FieldPick(tr("Слово (лицо)", "Word (front)"), r, m.front) { map = m.copy(front = it) }
        FieldPick(tr("Перевод (оборот)", "Meaning (back)"), r, m.back) { map = m.copy(back = it) }
        FieldPick(tr("Пример", "Example"), r, m.example, allowNone = true) { map = m.copy(example = it) }
        Spacer(Modifier.height(16.dp))
        Btn(if (busy) tr("Сохраняю…", "Saving…") else tr("Сохранить колоду", "Keep the deck"), Modifier.fillMaxWidth(), enabled = !busy) {
            busy = true
            scope.launch {
                val id = store.newId()
                val meta = withContext(Dispatchers.IO) { Decks.keep(ctx, r, m, id, w.settings.course, store.today()) }
                store.addDeck(meta)
                busy = false; raw = null
                Ui.toast = tr("Колода сохранена: ${meta.size} карточек", "Deck kept: ${meta.size} cards")
                Ui.back()
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun FieldPick(label: String, r: Decks.Raw, chosen: Int, allowNone: Boolean = false, onPick: (Int) -> Unit) {
    Text(label, style = T.h3, modifier = Modifier.padding(top = 10.dp))
    if (allowNone) Choice(tr("нет", "none"), "", chosen == -1) { onPick(-1) }
    r.fieldNames.forEachIndexed { i, n -> Choice(n, r.sample(i), chosen == i) { onPick(i) } }
}

@Composable
private fun Choice(name: String, sample: String, on: Boolean, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp).then(if (on) Modifier.card(10.dp, C.sage) else Modifier.paper(10.dp)).clickable(onClick = onClick).padding(10.dp)) {
        Text(name, style = T.uiM, modifier = Modifier.width(110.dp), maxLines = 1)
        Text(sample, style = T.small, maxLines = 1)
    }
}

/** A word brought by «Share» or the text menu: the word, its meaning, the sentence it came in. */
@Composable
fun BoxScope.AddWordSheet(w: World, store: Store) {
    val ctx = LocalContext.current
    val a = Ui.adding
    var front by remember(a) { mutableStateOf(a?.first.orEmpty()) }
    var back by remember(a) { mutableStateOf(Ui.addingBack) }
    Sheet(a != null, { Ui.adding = null; Ui.addingBack = "" }) {
        a ?: return@Sheet
        Text(tr("В «Мои слова»", "To «My words»"), style = T.title)
        Text(Tongue.of(w.settings.course).title, style = T.small)
        Spacer(Modifier.height(10.dp))
        Field(front, { front = it }, tr("Слово или фраза", "Word or phrase"), Modifier.fillMaxWidth(), lang = w.settings.course)
        Spacer(Modifier.height(8.dp))
        Field(back, { back = it }, tr("Перевод", "Meaning"), Modifier.fillMaxWidth())
        if (a.second.isNotEmpty()) Text(a.second, style = T.italic, modifier = Modifier.padding(top = 8.dp), maxLines = 4)
        // the same word twice is one card that sits badly, not two cards (#70)
        val known = remember(front) { Decks.findMine(ctx, front) }
        if (known >= 0) Text(tr("Это слово уже есть в «Моих словах». Оно будет чаще попадаться в повторении.",
            "This word is already in «My words». It will come up more often in reviews."), style = T.small.copy(color = C.gold), modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(12.dp))
        Btn(if (known >= 0) tr("Повторять чаще", "Review it more often") else tr("Добавить", "Add"), Modifier.fillMaxWidth(), enabled = front.isNotBlank()) {
            if (known >= 0) {
                store.again(app.echoling.domain.Keys.deck(Decks.MINE, known))
                Ui.adding = null; Ui.addingBack = ""
                Ui.toast = tr("Слово будет чаще в повторении", "It will come up more often")
                return@Btn
            }
            val n = Decks.addMine(ctx, store, front, back, a.second.takeIf { it != front }.orEmpty())
            Ui.adding = null; Ui.addingBack = ""
            Ui.toast = tr("Добавлено. В «Моих словах» $n", "Added. «My words»: $n")
        }
    }
}

/** The way into «Прописи», for courses with their own letters: a few of them big, how many are met. */
@androidx.compose.runtime.Composable
private fun ScriptCard(w: app.echoling.domain.World) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val lang = w.settings.course
    if (lang !in app.echoling.domain.Scripts.LANGS) return
    val d = androidx.compose.runtime.remember(lang) { app.echoling.domain.Scripts.of(ctx, lang) } ?: return
    val met = app.echoling.domain.Scripts.count(w, lang)
    val due = w.cards.count { (k, c) -> k.startsWith("$lang|c|") && c.due() <= System.currentTimeMillis() }
    val sample = (app.echoling.domain.Scripts.next(w, lang, d)?.c ?: d.all).take(3).joinToString("")
    Row(
        Modifier.fillMaxWidth().padding(bottom = 10.dp).tinted(C.moss, 16.dp).clickable { Ui.go(Screen.Script) }.padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(sample, style = T.big.copy(fontSize = 26.sp), maxLines = 1)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(tr("Прописи", "Writing"), style = T.uiM)
            Text(tr("Знаков: $met из ${d.all.size}", "Characters: $met of ${d.all.size}") + if (due > 0) tr(" · повторить $due", " · $due to review") else "", style = T.tiny)
        }
        Icon(Ic.PEN, C.moss, 22.dp)
    }
}
