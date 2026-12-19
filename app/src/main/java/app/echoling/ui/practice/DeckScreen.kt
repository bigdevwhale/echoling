package app.echoling.ui.practice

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.echoling.data.Deck
import app.echoling.data.Decks
import app.echoling.data.Note
import app.echoling.data.Store
import app.echoling.domain.DeckQuiz
import app.echoling.domain.Keys
import app.echoling.domain.Lesson
import app.echoling.domain.LessonKind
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
import app.echoling.ui.kit.Link
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.paper
import kotlin.random.Random

/** The name shown for a deck: «My words» has none of its own. */
fun deckName(id: Long, name: String) = if (id == Decks.MINE && name.isBlank()) tr("Мои слова", "My words") else name.ifBlank { tr("Без названия", "Untitled") }

/** Opens a deck's page; [Decks.NEW] opens the page that makes one. */
fun openDeck(id: Long) { Ui.deck = id; Ui.go(Screen.Deck) }

/** Ten questions over a deck's cards: meaning, word, pairs, typing. */
fun startQuiz(ctx: android.content.Context, w: World, id: Long) {
    val d = Decks.load(ctx, id) ?: return
    val now = System.currentTimeMillis()
    val items = d.notes.mapIndexed { i, n -> DeckQuiz.Item(i, n.front, n.back) }
    val due = d.notes.indices.filter { w.cards[Keys.deck(id, it)]?.let { c -> c.due() <= now } == true }.toSet()
    val seen = d.notes.indices.filter { w.cards.containsKey(Keys.deck(id, it)) }.toSet()
    val spaces = d.lang.substringBefore('-') !in app.echoling.domain.Tongue.NOSPACE
    val tasks = DeckQuiz.make(id, items, due, seen, spaces, Random(now))
        ?: return run { Ui.toast = tr("Для квиза нужно хотя бы ${DeckQuiz.MIN} карточки с переводом", "A quiz needs at least ${DeckQuiz.MIN} cards with a meaning") }
    Ui.start(Lesson(LessonKind.REVIEW, w.settings.course, tasks, title = deckName(id, d.name), deck = id))
}

/** One deck: its cards to add, change and remove; a quiz or flashcards over them. */
@Composable
fun DeckScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val id = Ui.deck
    if (id == Decks.NEW) { NewDeck(store); return }
    // read again whenever the deck's size or name changes in the world
    val meta = w.decks.firstOrNull { it.id == id }
    var rev by remember { mutableIntStateOf(0) }
    val deck: Deck? = remember(id, meta, rev) { Decks.load(ctx, id) }
    // a deck just deleted: leave its page once, not again while the page fades out
    if (deck == null || meta == null) { if (Ui.screen == Screen.Deck) Ui.back(); return }
    var editing by remember { mutableStateOf<Int?>(null) }
    var renaming by remember { mutableStateOf(false) }
    var dropping by remember { mutableStateOf(false) }
    val ready = DeckQuiz.usable(deck.notes.mapIndexed { i, n -> DeckQuiz.Item(i, n.front, n.back) }).size
    val now = System.currentTimeMillis()
    val due = deck.notes.indices.count { w.cards[Keys.deck(id, it)]?.let { c -> c.due() <= now } == true }

    androidx.activity.compose.BackHandler(editing != null || renaming || dropping) { editing = null; renaming = false; dropping = false }
    Box(Modifier.fillMaxSize()) {
        LazyColumn(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
            item {
                TopBar(deckName(id, deck.name), tr("Карточек: ${deck.notes.size}", "Cards: ${deck.notes.size}") + if (due > 0) tr(" · пора повторить: $due", " · due: $due") else "") { Ui.back() }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Btn(tr("Квиз", "Quiz"), Modifier.weight(1f), enabled = ready >= DeckQuiz.MIN) { startQuiz(ctx, w, id) }
                    Ghost(tr("Карточки", "Flashcards"), Modifier.weight(1f), enabled = deck.notes.isNotEmpty()) { startDeck(ctx, w, id) }
                }
                Text(
                    if (ready < DeckQuiz.MIN) tr("Для квиза нужно хотя бы ${DeckQuiz.MIN} карточки со словом и переводом. Сейчас: $ready.",
                        "A quiz needs at least ${DeckQuiz.MIN} cards with a word and a meaning. Now: $ready.")
                    else tr("В квизе нужно выбрать перевод и слово, найти пары и написать слово по памяти. Ответы засчитываются в повторения.",
                        "The quiz asks for the meaning and the word, pairs and typing. The answers count for your reviews."),
                    style = T.tiny, modifier = Modifier.padding(top = 8.dp),
                )
                Spacer(Modifier.height(12.dp))
                Ghost(tr("+ Добавить карточку", "+ Add a card"), Modifier.fillMaxWidth()) { editing = -1 }
                Spacer(Modifier.height(8.dp))
            }
            itemsIndexed(deck.notes) { i, n ->
                Row(Modifier.fillMaxWidth().padding(vertical = 3.dp).paper(12.dp).clickable { editing = i }.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(n.front, style = T.uiM, maxLines = 2)
                        if (n.back.isNotBlank()) Text(n.back, style = T.small, maxLines = 2)
                    }
                    Icon(Ic.PEN, C.faint, 18.dp)
                }
            }
            item {
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    Link(tr("Переименовать", "Rename")) { renaming = true }
                    Link(tr("Удалить колоду", "Delete the deck"), color = C.wrong) { dropping = true }
                }
                Spacer(Modifier.height(32.dp))
            }
        }

        // a card: a new one (-1) or one of the deck
        val e = editing
        var front by remember(e) { mutableStateOf(e?.let { deck.notes.getOrNull(it)?.front }.orEmpty()) }
        var back by remember(e) { mutableStateOf(e?.let { deck.notes.getOrNull(it)?.back }.orEmpty()) }
        var example by remember(e) { mutableStateOf(e?.let { deck.notes.getOrNull(it)?.example }.orEmpty()) }
        var focus by remember(e) { mutableIntStateOf(0) }
        Sheet(e != null, { editing = null }) {
            e ?: return@Sheet
            Text(if (e < 0) tr("Новая карточка", "New card") else tr("Карточка", "Card"), style = T.title)
            if (e < 0) Text(tr("В колоде: ${deck.notes.size}", "In the deck: ${deck.notes.size}"), style = T.small)
            Spacer(Modifier.height(10.dp))
            // the fields are made anew after each «Add», so the word field takes the focus again
            androidx.compose.runtime.key(focus) {
                Field(front, { front = it }, tr("Слово или фраза", "Word or phrase"), Modifier.fillMaxWidth(), lang = w.settings.course, autoFocus = e < 0)
                Spacer(Modifier.height(8.dp))
                Field(back, { back = it }, tr("Перевод", "Meaning"), Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Field(example, { example = it }, tr("Пример (можно пропустить)", "Example (optional)"), Modifier.fillMaxWidth(), single = false, lines = 3)
            }
            Spacer(Modifier.height(12.dp))
            Btn(if (e < 0) tr("Добавить", "Add") else tr("Сохранить", "Save"), Modifier.fillMaxWidth(), enabled = front.isNotBlank()) {
                Decks.put(ctx, store, id, e, Note(front.trim(), back.trim(), example.trim()))
                rev++
                if (e < 0) {
                    // the sheet stays open: cards are usually added one after another
                    // no toast: it would cover this button; the count above grows instead
                    front = ""; back = ""; example = ""; focus++
                } else editing = null
            }
            if (e >= 0) Link(tr("Удалить карточку", "Delete the card"), Modifier.padding(top = 12.dp).align(Alignment.CenterHorizontally), color = C.wrong) {
                Decks.remove(ctx, store, id, e); rev++; editing = null
            }
        }

        var name by remember(renaming) { mutableStateOf(deck.name) }
        Sheet(renaming, { renaming = false }) {
            Text(tr("Название колоды", "Deck name"), style = T.title)
            Spacer(Modifier.height(10.dp))
            Field(name, { name = it }, tr("Например, «Гарри Поттер» или «Поездка в Рим»", "E.g. «Harry Potter» or «Trip to Rome»"), Modifier.fillMaxWidth(), autoFocus = true)
            Spacer(Modifier.height(12.dp))
            Btn(tr("Сохранить", "Save"), Modifier.fillMaxWidth(), enabled = name.isNotBlank()) { Decks.rename(ctx, store, id, name); rev++; renaming = false }
        }

        Sheet(dropping, { dropping = false }) {
            Text(tr("Удалить «${deckName(id, deck.name)}»?", "Delete «${deckName(id, deck.name)}»?"), style = T.title)
            Text(tr("Карточек: ${deck.notes.size}. Вместе с ними пропадут и их повторения.", "Cards: ${deck.notes.size}. Their reviews go with them."),
                style = T.small, modifier = Modifier.padding(top = 6.dp))
            Spacer(Modifier.height(12.dp))
            Btn(tr("Удалить", "Delete"), Modifier.fillMaxWidth(), color = C.wrong) { dropping = false; Ui.back(); Decks.drop(ctx, store, id) }
            Spacer(Modifier.height(8.dp))
            Ghost(tr("Оставить", "Keep it"), Modifier.fillMaxWidth()) { dropping = false }
        }
    }
}

/** Naming a new deck: a topic, a book, a trip. */
@Composable
private fun NewDeck(store: Store) {
    val ctx = LocalContext.current
    var name by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
        TopBar(tr("Новая колода", "New deck")) { Ui.back() }
        Text(tr("Колода – это свои карточки по одной теме: книга, сериал, поездка, работа. Слова из неё можно повторять карточками и проходить квизом.",
            "A deck is your own cards on one topic: a book, a show, a trip, work. Review them as flashcards or take a quiz."), style = T.body)
        Spacer(Modifier.height(12.dp))
        Field(name, { name = it }, tr("Например, «Гарри Поттер» или «Поездка в Рим»", "E.g. «Harry Potter» or «Trip to Rome»"), Modifier.fillMaxWidth(), autoFocus = true)
        Spacer(Modifier.height(12.dp))
        Btn(tr("Создать", "Create"), Modifier.fillMaxWidth(), enabled = name.isNotBlank()) {
            val id = Decks.create(ctx, store, name)
            // the new deck's page replaces this one, so «back» leads to practice
            Ui.deck = id; Ui.stack = Ui.stack.dropLast(1) + Screen.Deck
        }
    }
}
