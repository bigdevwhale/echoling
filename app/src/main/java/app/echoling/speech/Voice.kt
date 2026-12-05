package app.echoling.speech

import android.content.Context
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.Locale

/**
 * The phone's own text-to-speech speaks the course. When the language's voice is missing,
 * [missing] holds it so the screen can point to the phone's voice settings.
 */
object Voice {
    private var tts: TextToSpeech? = null
    private var ready = false
    private var pending: Pair<String, String>? = null
    var missing by mutableStateOf<String?>(null)
    var speaking by mutableStateOf(false)

    fun init(ctx: Context) {
        if (tts != null) return
        tts = TextToSpeech(ctx.applicationContext) { status ->
            ready = status == TextToSpeech.SUCCESS
            if (ready) {
                tts?.setOnUtteranceProgressListener(object : android.speech.tts.UtteranceProgressListener() {
                    override fun onStart(id: String?) { speaking = true }
                    override fun onDone(id: String?) { speaking = false }
                    @Deprecated("old api") override fun onError(id: String?) { speaking = false }
                })
                pending?.let { (t, l) -> say(t, l) }
                pending = null
            }
        }
    }

    /** Speaks [text] in [tag] (es-ES, ja-JP…); [slow] for the tortoise button. */
    fun say(text: String, tag: String, slow: Boolean = false) {
        val t = tts
        if (t == null || !ready) { pending = text to tag; return }
        val loc = Locale.forLanguageTag(tag)
        val ok = t.isLanguageAvailable(loc)
        if (ok < TextToSpeech.LANG_AVAILABLE) { missing = tag; return }
        missing = null
        t.language = loc
        t.setSpeechRate(if (slow) 0.6f else 0.95f)
        t.speak(text.replace("___", "…"), TextToSpeech.QUEUE_FLUSH, null, "e" + text.hashCode())
    }

    fun stop() { tts?.stop(); speaking = false }

    /** Opens the phone's text-to-speech settings, where voices are installed. */
    fun settings(ctx: Context) {
        runCatching { ctx.startActivity(Intent("com.android.settings.TTS_SETTINGS").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    }

    /** The phone's speech recogniser, asked for [tag] and several guesses. */
    fun listenIntent(tag: String, prompt: String) = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        putExtra(RecognizerIntent.EXTRA_LANGUAGE, tag)
        putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, tag)
        putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, true)
        putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
        putExtra(RecognizerIntent.EXTRA_PROMPT, prompt)
    }
}
