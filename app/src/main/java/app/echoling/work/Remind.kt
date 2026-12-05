package app.echoling.work

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import app.echoling.MainActivity
import app.echoling.R
import app.echoling.domain.Catalog
import app.echoling.domain.World
import app.echoling.domain.tr
import app.echoling.store
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

/** One quiet note a day at the chosen time, in the leader's voice, unless there was a lesson today. Inexact on purpose. */
class Remind : BroadcastReceiver() {
    override fun onReceive(ctx: Context, intent: Intent) {
        val w = ctx.store.now()
        val today = LocalDate.now().toEpochDay()
        if (w.settings.remind >= 0 && w.settings.onboarded && w.day(today).lessons == 0) post(ctx, w, today)
        schedule(ctx, w)
    }

    companion object {
        private const val CHANNEL = "daily"
        private const val ID = 7

        fun schedule(ctx: Context, w: World) {
            val am = ctx.getSystemService(AlarmManager::class.java) ?: return
            val pi = PendingIntent.getBroadcast(ctx, 0, Intent(ctx, Remind::class.java), PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
            am.cancel(pi)
            if (w.settings.remind < 0) return
            var at = LocalDate.now().atStartOfDay().plusMinutes(w.settings.remind.toLong())
            if (!at.isAfter(LocalDateTime.now().plusMinutes(1))) at = at.plusDays(1)
            am.setWindow(AlarmManager.RTC_WAKEUP, at.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), 10 * 60_000L, pi)
        }

        private fun post(ctx: Context, w: World, today: Long) {
            if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return
            val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
            nm.createNotificationChannel(NotificationChannel(CHANNEL, tr("Урок дня", "Today's lesson"), NotificationManager.IMPORTANCE_DEFAULT))
            val p = w.leader
            val who = p?.let { it.name.ifBlank { Catalog.of(it.species)?.word.orEmpty() } }
            val lines = if (who != null) listOf(
                tr("$who сидит на террасе и ждёт новых слов.", "$who is sitting on the terrace, waiting for new words."),
                tr("$who проголодался. Пять минут – и он сыт.", "$who is hungry. Five minutes and it's fed."),
                tr("$who выучил бы с тобой пару слов.", "$who would learn a couple of words with you."),
            ) else listOf(tr("Пять минут на язык?", "Five minutes for the language?"))
            val text = lines[(today % lines.size).toInt()]
            val open = PendingIntent.getActivity(ctx, 0, Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP),
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
            nm.notify(ID, NotificationCompat.Builder(ctx, CHANNEL)
                .setSmallIcon(R.drawable.ic_launcher_mono)
                .setContentTitle(tr("Словечки", "Echoling"))
                .setContentText(text)
                .setContentIntent(open)
                .setAutoCancel(true)
                .build())
        }
    }
}

/** Alarms don't survive a reboot or an update; set the note again. */
class Boot : BroadcastReceiver() {
    override fun onReceive(ctx: Context, intent: Intent) = Remind.schedule(ctx, ctx.store.now())
}
