package app.echoling

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.core.app.ApplicationProvider
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Build
import app.echoling.domain.Found
import app.echoling.domain.Lang
import app.echoling.domain.Lesson
import app.echoling.domain.LessonKind
import app.echoling.domain.Maker
import app.echoling.domain.Pet
import app.echoling.domain.Pick
import app.echoling.domain.PickKind
import app.echoling.domain.Settings
import app.echoling.domain.Speak
import app.echoling.domain.Walks
import app.echoling.domain.World
import app.echoling.speech.Voice
import app.echoling.ui.Ui
import app.echoling.ui.kit.C
import app.echoling.ui.lesson.LessonScreen
import app.echoling.ui.pets.WalkButton
import app.echoling.ui.pets.WalksBlock
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import kotlin.random.Random

/** States hard to reach on a phone, drawn to app/build/art/screen-*.png (run with `-Prender`): no voice for the language (#37), a town searched through (#58). */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "ru-w393dp-h851dp-xxhdpi")
class RenderScreens {
    @get:Rule val rule = createComposeRule()

    @Test fun render() {
        Lang.ru = true
        val ctx = ApplicationProvider.getApplicationContext<android.content.Context>()
        val out = File(System.getProperty("render.out") ?: "build/art").apply { mkdirs() }
        val store = Store(ctx, CoroutineScope(Dispatchers.IO))
        val course = Courses.get(ctx, "es")!!
        val all = Walks.of(ctx, "es")
        val w = World(settings = Settings(onboarded = true, course = "es"), pets = listOf(Pet(1, "abbiocco", "Тото", born = 0, team = 1), Pet(2, "abbiocco", "Бобо", born = 0)),
            finds = all.mapIndexed { i, f -> Found("es/${f.id}", 2, i.toLong()) })
        store.update { w }
        val m = Maker(course, w, Random(2), 0L)
        val tasks = course.chapters.take(3).flatMap { c -> course.lessons(c).flatMap { m.lesson(it).tasks } }
        val long = "¿Por qué la tortilla está deliciosa?"
        val cases = listOf(
            "meaning" to tasks.filterIsInstance<Pick>().first { it.kind == PickKind.MEANING && it.say != null }.copy(prompt = long, say = long),
            "listen" to tasks.filterIsInstance<Pick>().first { it.kind == PickKind.LISTEN },
            "build" to tasks.filterIsInstance<Build>().first { it.say != null && !it.toTarget && it.prompt.isNotEmpty() },
            "speak" to Speak(long, "", "Почему тортилья вкусная?", "es-ES", null),
        )
        var show by mutableStateOf("")
        var view: android.view.View? = null
        rule.setContent {
            view = androidx.compose.ui.platform.LocalView.current
            Box(Modifier.fillMaxSize().background(C.paper)) {
                if (show == "walks") Column(Modifier.padding(16.dp)) { WalksBlock(store.now(), store); Box(Modifier.padding(top = 24.dp)) { WalkButton(store.now(), store, w.pets[1]) } }
                else if (show.isNotEmpty()) androidx.compose.runtime.key(show) { LessonScreen(store, store.now()) }
            }
        }
        rule.mainClock.autoAdvance = false
        fun shot(name: String) {
            show = name
            androidx.compose.runtime.snapshots.Snapshot.sendApplyNotifications()
            rule.mainClock.advanceTimeBy(1500)
            Voice.missing = "es-ES"
            androidx.compose.runtime.snapshots.Snapshot.sendApplyNotifications()
            rule.mainClock.advanceTimeBy(500)
            val v = view!!.rootView
            val b = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
            rule.runOnUiThread { v.draw(android.graphics.Canvas(b)) }
            File(out, "screen-$name.png").outputStream().use { b.compress(Bitmap.CompressFormat.PNG, 100, it) }
        }
        for ((name, t) in cases) { Ui.lesson = Lesson(LessonKind.REVIEW, "es", listOf(t, t)); shot(name) }
        shot("walks")
    }
}
