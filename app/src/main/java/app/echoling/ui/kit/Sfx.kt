package app.echoling.ui.kit

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool

/**
 * Little sound effects (res/raw/sfx_<name>.ogg, drawn by tools/sfx.py): right and wrong answers, taps, streaks, rewards, pets.
 * Loaded once; [on] follows the «Sounds» setting.
 */
object Sfx {
    @Volatile var on = true
    private var pool: SoundPool? = null
    private val ids = HashMap<String, Int>()
    private val ready = HashSet<Int>()

    fun init(ctx: Context, enabled: Boolean) {
        on = enabled
        if (pool != null) return
        val p = SoundPool.Builder().setMaxStreams(6)
            .setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_GAME).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build())
            .build()
        p.setOnLoadCompleteListener { _, id, status -> if (status == 0) synchronized(ready) { ready += id } }
        for (f in app.echoling.R.raw::class.java.fields) {
            if (!f.name.startsWith("sfx_")) continue
            ids[f.name.removePrefix("sfx_")] = p.load(ctx, f.getInt(null), 1)
        }
        pool = p
    }

    /** Plays a sound by name («correct», «tap», …), quietly when [volume] is below 1. */
    fun play(name: String, volume: Float = 1f, rate: Float = 1f) {
        if (!on) return
        val id = ids[name] ?: return
        if (synchronized(ready) { id !in ready }) return
        val v = (volume * 0.7f).coerceIn(0f, 1f)
        pool?.play(id, v, v, 1, 0, rate)
    }
}
