package app.echoling.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.animation.animateContentSize
import app.echoling.data.Store
import app.echoling.domain.Lesson
import app.echoling.domain.Outcome
import app.echoling.domain.World
import app.echoling.domain.tr
import app.echoling.ui.course.ChapterSheet
import app.echoling.ui.course.LevelSheet
import app.echoling.ui.course.SectionSheet
import app.echoling.ui.course.CourseScreen
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Coach
import app.echoling.ui.kit.CoachMark
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Still
import app.echoling.ui.kit.T
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.card
import app.echoling.ui.lesson.LessonScreen
import app.echoling.ui.lesson.ResultScreen
import app.echoling.ui.pets.EggSheet
import app.echoling.ui.pets.PetSheet
import app.echoling.ui.pets.PetsScreen
import app.echoling.ui.pets.SpeciesSheet
import app.echoling.ui.practice.AddWordSheet
import app.echoling.ui.pets.FindSheet
import app.echoling.ui.practice.ImportScreen
import app.echoling.ui.practice.OutingsScreen
import app.echoling.ui.practice.PracticeScreen
import app.echoling.ui.ref.GrammarScreen
import app.echoling.ui.ref.WordSheet
import app.echoling.ui.ref.WordsScreen
import app.echoling.ui.settings.SettingsScreen
import app.echoling.ui.welcome.WelcomeScreen
import app.echoling.ui.shore.LangSheet
import app.echoling.ui.shore.NoteSheet
import app.echoling.ui.shore.QuestSheet
import app.echoling.ui.shore.FestSheet
import app.echoling.ui.stats.ShareSheet
import app.echoling.ui.shore.ShopSheet
import app.echoling.ui.shore.ShoreScreen

enum class Tab { SHORE, COURSE, PRACTICE, PETS }

sealed class Screen {
    data class Main(val tab: Tab) : Screen()
    data object Lesson : Screen()
    data object Result : Screen()
    data object Settings : Screen()
    data object Welcome : Screen()
    data object Words : Screen()
    data object Grammar : Screen()
    data object InUse : Screen()
    data object Import : Screen()
    data object Outings : Screen()
    data object Passport : Screen()
    data object Finds : Screen()
    data object Tips : Screen()
    data object Postcards : Screen()
    data object Script : Screen()
    data object Library : Screen()
    data object Article : Screen()
    data object Diary : Screen()
    data object Deck : Screen()
}

/** The moment-to-moment state of the interface. */
object Ui {
    var stack by mutableStateOf(listOf<Screen>(Screen.Main(Tab.SHORE)))
    val screen get() = stack.last()
    var tab by mutableStateOf(Tab.SHORE)

    var lesson by mutableStateOf<Lesson?>(null)
    var outcome by mutableStateOf<Outcome?>(null)
    var chapter by mutableStateOf<String?>(null)
    /** The level open on the course map: its exam, and starting over from it. */
    var level by mutableStateOf<String?>(null)
    /** The section open on the course map: "<chapter>|<section key>". */
    var section by mutableStateOf<String?>(null)
    /** The course lesson just finished ("chapter|n"): its section opens again after the result, its stone ticks in. */
    var justDone by mutableStateOf<String?>(null)
    var pet by mutableStateOf<Long?>(null)
    /** The own deck open on its page. */
    var deck by mutableStateOf(0L)
    var species by mutableStateOf<String?>(null)
    var egg by mutableStateOf<Long?>(null)
    var word by mutableStateOf<String?>(null)
    var article by mutableStateOf<String?>(null)
    /** The postcard open in the album. */
    var postcard by mutableStateOf<String?>(null)
    /** The words list opens on the hard ones. */
    var wordsHard by mutableStateOf(false)
    var noteOpen by mutableStateOf(false)
    var questsOpen by mutableStateOf(false)
    var festOpen by mutableStateOf(false)
    var glyph by mutableStateOf<String?>(null)
    /** The pets screen's tab: 0 – mine, 1 – the book, 2 – the journey. */
    var petsTab by mutableStateOf(0)
    var share by mutableStateOf<app.echoling.ui.stats.ShareReq?>(null)
    var shopOpen by mutableStateOf(false)
    var langOpen by mutableStateOf(false)
    /** «Leave the app?» after Back on the landing. */
    var exitAsk by mutableStateOf(false)
    /** A word brought by «Share» or the text menu, waiting to be added. */
    var adding by mutableStateOf<Pair<String, String>?>(null)
    /** The meaning to put on the card being added, when it is known (a course word met in a lesson). */
    var addingBack by mutableStateOf("")
    /** The walk's find open in its sheet: "<lang>/<id>". */
    var find by mutableStateOf<String?>(null)
    var toast by mutableStateOf<String?>(null)

    fun go(s: Screen) { closeSheets(); stack = stack + s }
    fun back() { if (stack.size > 1) stack = stack.dropLast(1) }
    fun home(t: Tab = tab) { closeSheets(); tab = t; stack = listOf(Screen.Main(t)) }

    fun start(l: Lesson) { closeSheets(); lesson = l; stack = stack + Screen.Lesson }
    fun finished(o: Outcome) { outcome = o; stack = stack.dropLast(1) + Screen.Result }

    fun closeSheets() {
        chapter = null; level = null; section = null; pet = null; species = null; egg = null; word = null; noteOpen = false; questsOpen = false; festOpen = false; glyph = null; share = null; shopOpen = false; langOpen = false; find = null
    }

    val anySheet get() = chapter != null || level != null || pet != null || species != null || egg != null || word != null || noteOpen ||
        questsOpen || festOpen || glyph != null || share != null || shopOpen || langOpen || exitAsk || adding != null || find != null

    val canBack get() = stack.size > 1 && !anySheet && screen != Screen.Lesson
    /** Back on a main tab: other tabs lead to the landing, the landing asks before leaving. */
    val atRoot get() = stack.size == 1 && screen is Screen.Main && !anySheet
}

@Composable
fun Root(store: Store) {
    val w by store.world.collectAsState()
    if (!w.settings.onboarded && Ui.screen != Screen.Welcome) Ui.stack = listOf(Screen.Welcome)
    BackHandler(enabled = Ui.canBack) { Ui.back() }
    // the writing trainer's letters, loaded once per course off the main thread: reviews and fading transcriptions need them
    val rootCtx = androidx.compose.ui.platform.LocalContext.current
    LaunchedEffect(w.settings.course) {
        val lang = w.settings.course
        if (lang in app.echoling.domain.Scripts.LANGS) kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { app.echoling.domain.Scripts.of(rootCtx, lang) }
    }
    BackHandler(enabled = Ui.atRoot) { if (Ui.tab != Tab.SHORE) Ui.home(Tab.SHORE) else Ui.exitAsk = true }
    LaunchedEffect(Ui.toast) {
        val t = Ui.toast ?: return@LaunchedEffect
        kotlinx.coroutines.delay(3500)
        if (Ui.toast == t) Ui.toast = null
    }
    Box(Modifier.fillMaxSize().background(C.paper)) {
        Crossfade(Ui.screen, animationSpec = tween(if (Still.on) 0 else 250), label = "screen") { s -> Screens(s, store, w) }
        ChapterSheet(w, store)
        LevelSheet(w, store)
        SectionSheet(w)
        PetSheet(w, store)
        SpeciesSheet(w)
        EggSheet(w, store)
        WordSheet(w, store)
        NoteSheet(w, store)
        QuestSheet(w, store)
        FestSheet(w, store)
        ShopSheet(w, store)
        LangSheet(w, store)
        AddWordSheet(w, store)
        FindSheet(w)
        ShareSheet(w, store)
        ExitSheet()
        Ui.toast?.let {
            Text(
                it, style = T.small.copy(color = C.ink), textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(16.dp).fillMaxWidth().card().padding(14.dp),
            )
        }
    }
}

/** Back on the landing: one question before the app closes. */
@Composable
private fun BoxScope.ExitSheet() {
    val act = androidx.activity.compose.LocalActivity.current
    Sheet(Ui.exitAsk, { Ui.exitAsk = false }) {
        Text(tr("Уже уходишь?", "Leaving already?"), style = T.h3)
        Spacer(Modifier.height(6.dp))
        Text(tr("Питомцы подождут тебя дома.", "The pets will wait for you at home."), style = T.small)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            app.echoling.ui.kit.Ghost(tr("Выйти", "Leave"), Modifier.weight(1f)) { Ui.exitAsk = false; act?.finish() }
            app.echoling.ui.kit.Btn(tr("Остаться", "Stay"), Modifier.weight(1f)) { Ui.exitAsk = false }
        }
    }
}

@Composable
private fun Screens(s: Screen, store: Store, w: World) {
    when (s) {
        is Screen.Main -> Column(Modifier.fillMaxSize()) {
            Box(Modifier.weight(1f)) {
                when (s.tab) {
                    Tab.SHORE -> ShoreScreen(store, w)
                    Tab.COURSE -> CourseScreen(store, w)
                    Tab.PRACTICE -> PracticeScreen(store, w)
                    Tab.PETS -> PetsScreen(store, w)
                }
                // the first look at each place: one short word from the leader
                val (key, text) = when (s.tab) {
                    Tab.SHORE -> "home" to Coach.HOME
                    Tab.COURSE -> "course" to Coach.COURSE
                    Tab.PRACTICE -> "practice" to Coach.PRACTICE
                    Tab.PETS -> "pets" to Coach.PETS
                }
                if (!Ui.anySheet) CoachMark(key, text, w.leader?.species, w.leader?.stage ?: 2)
            }
            NavBar(s.tab, w)
        }
        Screen.Lesson -> Box(Modifier.fillMaxSize()) { LessonScreen(store, w); CoachMark("lesson", Coach.LESSON, w.leader?.species, w.leader?.stage ?: 2, bottom = 84.dp) }
        Screen.Result -> ResultScreen(store, w)
        Screen.Settings -> SettingsScreen(store, w)
        Screen.Welcome -> WelcomeScreen(store, w)
        Screen.Words -> WordsScreen(store, w)
        Screen.Grammar -> GrammarScreen(store, w)
        Screen.InUse -> app.echoling.ui.ref.InUseScreen(w)
        Screen.Import -> ImportScreen(store, w)
        Screen.Outings -> OutingsScreen(store, w)
        Screen.Passport -> app.echoling.ui.practice.PassportScreen(store, w)
        Screen.Finds -> app.echoling.ui.pets.FindsScreen(store, w)
        Screen.Tips -> app.echoling.ui.practice.TipsScreen(store, w)
        Screen.Postcards -> app.echoling.ui.shore.PostcardsScreen(store, w)
        Screen.Script -> app.echoling.ui.practice.ScriptScreen(store, w)
        Screen.Library -> app.echoling.ui.practice.LibraryScreen(store, w)
        Screen.Article -> app.echoling.ui.practice.ArticleScreen(store, w)
        Screen.Diary -> app.echoling.ui.practice.DiaryScreen(store, w)
        Screen.Deck -> app.echoling.ui.practice.DeckScreen(store, w)
    }
}

/** Four places: the landing, the course map, practice, the pets. A plain white bar under a thin line; the chosen place is lit in colour on a soft pill. */
private val NAV_GREY = androidx.compose.ui.graphics.ColorFilter.colorMatrix(androidx.compose.ui.graphics.ColorMatrix().apply { setToSaturation(0f) })

@Composable
private fun NavBar(tab: Tab, w: World) {
    Column(Modifier.fillMaxWidth().background(C.card)) {
        Box(Modifier.fillMaxWidth().height(2.dp).background(C.edge))
        Row(
            Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val items = listOf(
                Triple(Tab.SHORE, "ic_nav_home", tr("Дом", "Home")),
                Triple(Tab.COURSE, "ic_nav_road", tr("Курс", "Course")),
                Triple(Tab.PRACTICE, "ic_nav_cards", tr("Практика", "Practice")),
                Triple(Tab.PETS, "ic_nav_paw", tr("Питомцы", "Pets")),
            )
            for ((t, pix, label) in items) {
                val on = t == tab
                Column(
                    Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).clickable { app.echoling.ui.kit.Sfx.play("tab", 0.6f); Ui.home(t) }.padding(vertical = 2.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        Modifier.clip(RoundedCornerShape(14.dp)).background(if (on) C.sage else androidx.compose.ui.graphics.Color.Transparent)
                            .padding(horizontal = 14.dp, vertical = 3.dp),
                    ) {
                        app.echoling.ui.kit.Pic(pix, Modifier.size(32.dp).alpha(if (on) 1f else 0.55f), filter = if (on) null else NAV_GREY)
                        if (t == Tab.PETS && w.eggs.any { it.ready }) Box(Modifier.align(Alignment.TopEnd).size(8.dp).clip(RoundedCornerShape(4.dp)).background(C.wrong))
                    }
                    Spacer(Modifier.size(1.dp))
                    Text(label, style = T.tiny.copy(color = if (on) C.ink else C.faint, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), maxLines = 1)
                }
            }
        }
    }
}
