package app.echoling

import android.graphics.Bitmap
import android.view.View
import android.widget.FrameLayout
import androidx.test.core.app.ApplicationProvider
import app.echoling.domain.Day
import app.echoling.domain.Pet
import app.echoling.domain.World
import app.echoling.work.PetWidget
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.time.LocalDate

/** The widget (#40) drawn to app/build/art/widget-*.png (run with `-Prender`). */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "ru-w393dp-h851dp-xxhdpi")
class RenderWidget {
    @Test fun render() {
        val ctx = ApplicationProvider.getApplicationContext<android.content.Context>()
        val out = File(System.getProperty("render.out") ?: "build/art").apply { mkdirs() }
        val today = LocalDate.now().toEpochDay()
        val pet = Pet(1, "abbiocco", "Тото", born = 0, food = 5000, team = 1)
        val base = World(pets = listOf(pet))
        for (hdp in listOf(120, 180)) listOf("half" to base.copy(days = mapOf(today to Day(seconds = 360), today - 1 to Day(lessons = 2), today - 2 to Day(lessons = 1))),
            "done" to base.copy(days = mapOf(today to Day(seconds = 900, lessons = 2)))).forEach { (name, w) ->
            val v = PetWidget.views(ctx, w)
            val parent = FrameLayout(ctx)
            val view = v.apply(ctx, parent)
            val wpx = (300 * ctx.resources.displayMetrics.density).toInt(); val hpx = (hdp * ctx.resources.displayMetrics.density).toInt()
            view.measure(View.MeasureSpec.makeMeasureSpec(wpx, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(hpx, View.MeasureSpec.EXACTLY))
            view.layout(0, 0, wpx, hpx)
            val b = Bitmap.createBitmap(wpx, hpx, Bitmap.Config.ARGB_8888)
            view.draw(android.graphics.Canvas(b))
            File(out, "widget-$name-$hdp.png").outputStream().use { b.compress(Bitmap.CompressFormat.PNG, 100, it) }
        }
    }
}
