package app.echoling.work

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.widget.RemoteViews
import app.echoling.MainActivity
import app.echoling.R
import app.echoling.domain.Engine
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.tr
import app.echoling.store
import app.echoling.ui.kit.Art
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.frameOf
import java.time.LocalDate
import java.time.LocalTime

/** The home-screen widget (#40): the leader pet, today's minutes of the goal, the streak, and a button – review what's due or go on. */
class PetWidget : AppWidgetProvider() {
    override fun onUpdate(ctx: Context, mgr: AppWidgetManager, ids: IntArray) = draw(ctx, mgr, ids)

    companion object {
        /** Redrawn after any change of the world (cheap: nothing when no widget is placed). */
        fun refresh(ctx: Context) {
            val mgr = AppWidgetManager.getInstance(ctx)
            val ids = runCatching { mgr.getAppWidgetIds(ComponentName(ctx, PetWidget::class.java)) }.getOrNull() ?: return
            if (ids.isNotEmpty()) draw(ctx, mgr, ids)
        }

        private fun draw(ctx: Context, mgr: AppWidgetManager, ids: IntArray) {
            val w = ctx.store.now()
            val v = views(ctx, w)
            ids.forEach { runCatching { mgr.updateAppWidget(it, v) } }
        }

        internal fun views(ctx: Context, w: World): RemoteViews {
            val v = RemoteViews(ctx.packageName, R.layout.widget_pet)
            val today = LocalDate.now().toEpochDay()
            val lang = w.settings.course
            val goal = w.settings.goal.coerceAtLeast(1)
            val min = w.day(today).minutes
            val due = Engine.dueCount(w, lang, System.currentTimeMillis())
            val streak = Engine.streak(w, today)
            val pet = w.leader
            if (pet != null) {
                val hour = LocalTime.now().hour
                val mood = when { min >= goal -> Mood.CHEER; hour >= 22 || hour < 6 -> Mood.SLEEP; else -> Mood.IDLE }
                Art.bitmap(ctx, Art.pet(pet.species, frameOf(pet.stage, mood)))?.let { b ->
                    // pixel art stays crisp: scaled up by whole steps, never smoothed
                    val k = (216 / maxOf(b.width, b.height)).coerceAtLeast(1)
                    v.setImageViewBitmap(R.id.w_pet, if (k > 1) Bitmap.createScaledBitmap(b, b.width * k, b.height * k, false) else b)
                }
            }
            v.setTextViewText(R.id.w_title, listOfNotNull(Tongue.of(lang).let { tr(it.ru, it.en) }, tr("сегодня", "today"),
                if (streak > 0) "🔥 $streak" else null).joinToString(" · "))
            v.setTextViewText(R.id.w_today, if (min >= goal) tr("$min мин ✓", "$min min ✓") else tr("$min из $goal мин", "$min of $goal min"))
            v.setProgressBar(R.id.w_bar, 100, (min * 100 / goal).coerceAtMost(100), false)
            v.setTextViewText(R.id.w_go, if (due > 0) tr("Повторить $due", "Review $due") else tr("Продолжить урок", "Continue"))
            v.setOnClickPendingIntent(R.id.w_root, open(ctx, "", 0))
            v.setOnClickPendingIntent(R.id.w_go, open(ctx, if (due > 0) "review" else "lesson", 1))
            return v
        }

        private fun open(ctx: Context, what: String, code: Int): PendingIntent = PendingIntent.getActivity(ctx, code,
            Intent(ctx, MainActivity::class.java).putExtra("widget", what).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    }
}
