package com.superessence.cuttinx.ui.create

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.superessence.cuttinx.core.create.VoicePreset
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.withTimeoutOrNull
import java.io.File
import java.util.Locale

/**
 * Automatic voice-over of the Studio Script (4.5): every screen is read aloud by the phone's own
 * speech synthesis (works offline when the French voice is installed) into a WAV file.
 */
object VoiceOver {
    class Unavailable(msg: String) : Exception(msg)

    /** Synthesises [texts] into [dir]; null for a text that could not be spoken. Call off the main thread. */
    suspend fun synthesize(ctx: Context, texts: List<String>, dir: File, preset: VoicePreset, onProgress: (Int) -> Unit = {}): List<File?> {
        dir.mkdirs()
        val ready = CompletableDeferred<Int>()
        val tts = TextToSpeech(ctx.applicationContext) { status -> ready.complete(status) }
        try {
            val status = withTimeoutOrNull(10_000) { ready.await() }
            if (status != TextToSpeech.SUCCESS) throw Unavailable("La synthèse vocale du téléphone ne répond pas (Paramètres › Accessibilité › Synthèse vocale).")
            val lang = tts.setLanguage(Locale.FRANCE).let { r -> if (r < TextToSpeech.LANG_AVAILABLE) tts.setLanguage(Locale.FRENCH) else r }
            if (lang < TextToSpeech.LANG_AVAILABLE) throw Unavailable("Aucune voix française n'est installée (Paramètres › Synthèse vocale › Installer les données vocales).")
            tts.setSpeechRate(preset.rate.toFloat())
            tts.setPitch(preset.pitch.toFloat())
            val pending = HashMap<String, CompletableDeferred<Boolean>>()
            tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(id: String) {}
                override fun onDone(id: String) { synchronized(pending) { pending[id] }?.complete(true) }
                @Deprecated("Deprecated in Java") override fun onError(id: String) { synchronized(pending) { pending[id] }?.complete(false) }
                override fun onError(id: String, errorCode: Int) { synchronized(pending) { pending[id] }?.complete(false) }
            })
            return texts.mapIndexed { i, text ->
                onProgress(i)
                val f = File(dir, "voix_${i + 1}.wav")
                val id = "cx_voice_$i"
                val done = CompletableDeferred<Boolean>()
                synchronized(pending) { pending[id] = done }
                val spoken = speakable(text)
                val r = tts.synthesizeToFile(spoken, Bundle(), f, id)
                val ok = r == TextToSpeech.SUCCESS && (withTimeoutOrNull(30_000) { done.await() } == true)
                if (ok && f.length() > 1000) f else null
            }
        } finally {
            runCatching { tts.shutdown() }
        }
    }

    /** What the voice reads: list numbers and symbols said the natural way. */
    private fun speakable(t: String) = t.replace(Regex("^(\\d+)[.)]\\s*"), "$1 : ").replace("%", " pour cent").replace("€", " euros").replace("&", " et ")
}
