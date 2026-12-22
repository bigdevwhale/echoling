package app.echoling.ui.settings

import android.app.TimePickerDialog
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.echoling.BuildConfig
import app.echoling.currentLanguage
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.data.WeatherFetch
import app.echoling.domain.Catalog
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.base
import app.echoling.domain.hm
import app.echoling.domain.tr
import app.echoling.setLanguage
import app.echoling.speech.Voice
import app.echoling.ui.Tab
import app.echoling.ui.Ui
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Chip
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Field
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Section
import app.echoling.ui.kit.T
import app.echoling.ui.kit.TopBar
import app.echoling.ui.kit.Wrap
import app.echoling.ui.kit.card
import app.echoling.ui.pets.abilityText
import app.echoling.work.Remind
import kotlinx.coroutines.launch

/** The StillCraft bot: deep links file a bug or an idea for this app, or follow its releases. */
object Community {
    private const val BOT = "https://t.me/ArcaneWhisperBot?start="
    const val SLUG = "echoling"
    const val BUG = "${BOT}bug_$SLUG"
    const val IDEA = "${BOT}wish_$SLUG"
    const val FOLLOW = "${BOT}f_$SLUG"
    const val CHAT = "https://t.me/+Q4gFEDk8O842OGVi"
    const val SUPPORT = "https://bigdevwhale.github.io/stillcraft/support/"
    const val LINGVALE = "https://bigdevwhale.github.io/stillcraft/apps/lingvale/"
}

/** Courses one can take from the interface language: never the language itself. */
fun courseChoices(ctx: android.content.Context): List<Tongue> {
    val have = Courses.available(ctx).toSet()
    return Tongue.entries.filter { it.code in have && it.code != base() }
}

@Composable
fun SettingsScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val s = w.settings
    fun open(url: String) = runCatching { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    val exporter = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) runCatching { ctx.contentResolver.openOutputStream(uri)?.use { it.write(store.export().toByteArray()) } }
            .onSuccess { Ui.toast = tr("Копия сохранена", "A copy is saved") }
    }
    val importer = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        val text = runCatching { ctx.contentResolver.openInputStream(uri)?.use { it.readBytes().toString(Charsets.UTF_8) } }.getOrNull().orEmpty()
        Ui.toast = if (store.import(text)) tr("Всё восстановлено", "Everything is restored") else tr("Это не копия Словечек", "That isn't an Echoling copy")
    }
    val notes = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}
    var town by remember { mutableStateOf("") }
    var found by remember { mutableStateOf(listOf<Triple<String, Double, Double>>()) }

    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 18.dp)) {
        TopBar(tr("Настройки", "Settings")) { Ui.back() }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Section(tr("Изучаю", "Learning"))
            Wrap(gap = 6.dp) {
                for (t in courseChoices(ctx)) Chip(t.title, t.code == s.course) { store.switchCourse(t.code) }
            }
            Text(tr("Прогресс каждого языка хранится отдельно. Питомцы общие.", "Each language keeps its own progress. The pets are shared."), style = T.tiny, modifier = Modifier.padding(top = 4.dp))

            Section(tr("Цель на день", "Daily goal"))
            Wrap(gap = 6.dp) {
                for (m in listOf(5, 10, 15, 20, 30)) Chip(tr("$m мин", "$m min"), s.goal == m) { store.settings { it.copy(goal = m) } }
            }

            Section(tr("Оформление", "Look"))
            Wrap(gap = 6.dp) {
                Chip(tr("Как в телефоне", "As the phone"), s.theme == 0) { store.settings { it.copy(theme = 0) } }
                Chip(tr("Светлая", "Light"), s.theme == 1) { store.settings { it.copy(theme = 1) } }
                Chip(tr("Тёмная", "Dark"), s.theme == 2) { store.settings { it.copy(theme = 2) } }
            }
            app.echoling.ui.kit.Link(tr("Показать подсказки снова", "Show the hints again")) {
                app.echoling.ui.kit.Coach.reset(ctx); Ui.toast = tr("Подсказки появятся на каждом экране", "The hints will show on each screen again")
            }

            Section(tr("Напоминание", "Reminder"))
            Toggle(tr("Напоминать о занятии", "Remind me to study"), tr("Раз в день, от имени вожака. Если урок уже был – не придёт.", "Once a day, from your leader. Skipped if you've studied already."), s.remind >= 0) { on ->
                store.settings { it.copy(remind = if (on) 19 * 60 else -1) }; Remind.schedule(ctx, store.now())
                if (on && android.os.Build.VERSION.SDK_INT >= 33) notes.launch(android.Manifest.permission.POST_NOTIFICATIONS)
            }
            if (s.remind >= 0) Ghost(tr("Время: ", "Time: ") + hm(s.remind), Modifier.fillMaxWidth()) {
                TimePickerDialog(ctx, { _, h, m -> store.settings { it.copy(remind = h * 60 + m) }; Remind.schedule(ctx, store.now()) },
                    s.remind / 60, s.remind % 60, true).show()
            }

            Section(tr("Звук и речь", "Sound and speech"))
            Toggle(tr("Озвучка", "Audio"), tr("Слова и фразы читает голос телефона", "Words and phrases are read by the phone's voice"), !s.noAudio) { on -> store.settings { it.copy(noAudio = !on) } }
            Toggle(tr("Звуки", "Sounds"), tr("Звуки ответов, нажатий и наград", "Sounds for answers, taps and rewards"), s.sounds) { on -> store.settings { it.copy(sounds = on) }; app.echoling.ui.kit.Sfx.on = on; if (on) app.echoling.ui.kit.Sfx.play("toggle") }
            Toggle(tr("Транскрипция", "Romanization"), tr("Латиница под японским, китайским, корейским и русским", "Latin letters under Japanese, Chinese, Korean and Russian"), s.showRoman) { on -> store.settings { it.copy(showRoman = on) } }
            if (s.course in app.echoling.domain.Scripts.LANGS) Toggle(tr("Знаки в уроках", "Characters in lessons"), tr("Новые знаки из слов урока показываются и прописываются прямо в уроке", "New characters from the lesson's words are shown and traced in the lesson itself"), s.glyphs) { on -> store.settings { it.copy(glyphs = on) } }
            Line(Ic.SPEAKER, tr("Голоса телефона", "Phone voices"), tr("Если язык звучит не так – скачай голос в настройках синтеза речи", "If a language sounds wrong, download its voice in the speech settings")) { Voice.settings(ctx) }

            Section(tr("Погода", "Weather"))
            Text(tr("Некоторые яйца находятся в дождь, в мороз или в жару. Укажи город – погода будет настоящей. Без города – по времени года.",
                "Some eggs turn up in rain, frost or heat. Name your town and the weather is real. Without one, it follows the season."), style = T.small)
            if (s.town.isNotEmpty()) Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(s.town, style = T.uiM, modifier = Modifier.weight(1f))
                Ghost(tr("Убрать", "Remove")) { store.settings { it.copy(town = "", lat = 0.0, lon = 0.0) } }
            }
            Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Field(town, { town = it }, tr("Город", "Town"), Modifier.weight(1f), onDone = { scope.launch { found = WeatherFetch.towns(town, base()) } })
                Spacer(Modifier.width(6.dp))
                Ghost(tr("Найти", "Find"), enabled = town.isNotBlank()) { scope.launch { found = WeatherFetch.towns(town, base()) } }
            }
            for ((label, lat, lon) in found) Text(label, style = T.ui, modifier = Modifier.fillMaxWidth().clickable {
                store.settings { it.copy(town = label, lat = lat, lon = lon) }; found = emptyList(); town = ""
            }.padding(vertical = 8.dp))

            Section(tr("Язык приложения", "App language"))
            Wrap(gap = 6.dp) {
                val cur = currentLanguage()
                Chip(tr("Как в телефоне", "As the phone"), cur.isEmpty()) { setLanguage("") }
                Chip("Русский", cur == "ru") { setLanguage("ru") }
                Chip("English", cur == "en") { setLanguage("en") }
            }
            Text(tr("От языка приложения зависит, с какого языка ты учишь. Английский учится с русского, русский – с английского.",
                "The app language is the one you learn from. English is learned from Russian, Russian from English."), style = T.tiny, modifier = Modifier.padding(top = 4.dp))

            Section("Lingvale")
            Text(tr("Словечки – часть семьи Lingvale. Поставь Lingvale, и твои питомцы поселятся в общей деревне рядом с жильцами других приложений.",
                "Echoling is part of the Lingvale family. Install Lingvale and your pets move into the shared village next to the residents of the other apps."), style = T.small)
            Line(Ic.CITY, tr("О Lingvale", "About Lingvale")) { open(Community.LINGVALE) }

            Section(tr("Копия", "Backup"))
            Line(Ic.LETTER, tr("Сохранить в файл", "Save to a file"), tr("Прогресс, питомцы и повторения. Колоды не входят", "Progress, pets and reviews. Decks are not included")) { exporter.launch("echoling.json") }
            Line(Ic.BOOK, tr("Восстановить из файла", "Restore from a file"), tr("Заменит то, что есть сейчас", "Replaces what is here now")) { importer.launch(arrayOf("application/json", "*/*")) }

            Section("StillCraft")
            Line(Ic.HELP, tr("Сообщить об ошибке", "Report a bug")) { open(Community.BUG) }
            Line(Ic.PEN, tr("Предложить идею", "Suggest an idea")) { open(Community.IDEA) }
            Line(Ic.LETTER, tr("Следить за обновлениями", "Follow updates")) { open(Community.FOLLOW) }
            Line(Ic.SHARE, tr("Чат StillCraft в Telegram", "StillCraft chat on Telegram")) { open(Community.CHAT) }
            Line(Ic.STAR, tr("Поддержать Словечки", "Support Echoling")) { open(Community.SUPPORT) }
            Text(tr("Словечки ", "Echoling ") + BuildConfig.VERSION_NAME + tr(" · бесплатно, без рекламы, всё на телефоне", " · free, no ads, everything on your phone"),
                style = T.tiny, modifier = Modifier.padding(vertical = 18.dp).fillMaxWidth(), textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun Toggle(title: String, text: String, on: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().clickable { onChange(!on) }.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) { Text(title, style = T.uiM); Text(text, style = T.tiny) }
        Spacer(Modifier.width(10.dp))
        Switch(on, onChange, colors = SwitchDefaults.colors(checkedTrackColor = C.moss, checkedThumbColor = C.white, uncheckedTrackColor = C.paper2, uncheckedThumbColor = C.faint))
    }
}

@Composable
private fun Line(ic: Ic, title: String, sub: String = "", onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick).padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(ic, C.ink, 22.dp)
        Spacer(Modifier.width(14.dp))
        Column { Text(title, style = T.ui); if (sub.isNotEmpty()) Text(sub, style = T.tiny) }
    }
}

/** One language to choose: a strip of its town, its own name, what it is called in the learner's language (a line of its own: beside the greeting long ones were cut off, #62) and its greeting. */
@Composable
fun LangCard(t: Tongue, modifier: Modifier, onClick: () -> Unit) {
    Box(modifier.heightIn(min = 84.dp).clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick)) {
        TownStrip(t.code, Modifier.matchParentSize())
        Column(Modifier.align(Alignment.CenterStart).padding(horizontal = 12.dp, vertical = 6.dp)) {
            Text(t.native, style = T.h3.copy(color = Color.White), maxLines = 1)
            Text(t.title, style = T.small.copy(color = Color.White), maxLines = 1)
            Text(t.hello, style = T.tiny.copy(color = Color.White.copy(alpha = 0.85f)), maxLines = 1)
        }
    }
}

/** The town of a language cut to a strip, darkened on the left so white words read on it. */
@Composable
fun TownStrip(code: String, modifier: Modifier) {
    val ctx = LocalContext.current
    // decoded off the main thread: a sheet of languages opens at once, the towns fade in
    val img by androidx.compose.runtime.produceState(app.echoling.ui.kit.Art.thumbNow("town_$code"), code) {
        if (value == null) value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { app.echoling.ui.kit.Art.thumb(ctx, "town_$code") }
    }
    Box(modifier.background(Color(0xFF6B7A6A))) {
        img?.let { androidx.compose.foundation.Image(it, null, Modifier.matchParentSize(), contentScale = ContentScale.Crop, alignment = androidx.compose.ui.BiasAlignment(0f, -0.15f)) }
        Box(Modifier.matchParentSize().background(androidx.compose.ui.graphics.Brush.horizontalGradient(
            0f to Color.Black.copy(alpha = 0.62f), 0.65f to Color.Black.copy(alpha = 0.22f), 1f to Color.Transparent)))
    }
}
