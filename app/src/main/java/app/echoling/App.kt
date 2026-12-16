package app.echoling

import app.echoling.work.PetWidget
import android.app.Application
import android.content.Context
import app.echoling.data.Store
import app.echoling.data.Courses
import app.echoling.ui.kit.Art
import app.echoling.domain.Lang
import app.echoling.speech.Voice
import app.echoling.ui.kit.Sfx
import app.echoling.work.Remind
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class App : Application() {
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    lateinit var store: Store
        private set

    override fun onCreate() {
        super.onCreate()
        Lang.ru = resources.configuration.locales[0].language == "ru"
        store = Store(this, scope)
        store.onChange = { PetWidget.refresh(this) } // the widget follows every change (#40)
        PetWidget.refresh(this) // and a new version redraws it at once
        Voice.init(this)
        Sfx.init(this, store.now().settings.sounds)
        if (!BuildConfig.DEMO) Remind.schedule(this, store.now())
        // the courses begun, read and cut into sections in the background, the current one first; the towns of the language sheet too
        scope.launch(Dispatchers.Default) {
            val w = store.now()
            val langs = listOf(w.settings.course) + (w.courses.keys - w.settings.course)
            for (l in langs) Courses.warm(this@App, l)
            for (l in Courses.available(this@App)) Art.thumb(this@App, "town_$l")
        }
    }
}

val Context.app: App get() = applicationContext as App
val Context.store: Store get() = app.store
