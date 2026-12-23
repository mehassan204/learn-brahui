package com.example.ui.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class BrahuiAudioPlayer(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isInitialized = false

    init {
        tts = TextToSpeech(context.applicationContext, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.US)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.w("BrahuiAudioPlayer", "TTS language not supported, fallback to default")
                tts?.setLanguage(Locale.getDefault())
            }
            tts?.setSpeechRate(0.85f) // Slightly slower for language learners
            tts?.setPitch(1.05f)
            isInitialized = true
        } else {
            Log.e("BrahuiAudioPlayer", "TTS initialization failed: $status")
        }
    }

    fun speak(text: String, phoneticHint: String = "") {
        if (!isInitialized || tts == null) return

        // Prefer clean phonetic representation if available for Brahui diacritics
        val utteranceText = if (phoneticHint.isNotBlank()) {
            phoneticHint
        } else {
            cleanForTts(text)
        }

        tts?.speak(utteranceText, TextToSpeech.QUEUE_FLUSH, null, "brahui_utterance_${System.currentTimeMillis()}")
    }

    private fun cleanForTts(input: String): String {
        return input
            .replace("ł", "ll")
            .replace("Ł", "Ll")
            .replace("ḷ", "l")
            .replace("Ļ", "L")
            .replace("ṭ", "t")
            .replace("Ṭ", "T")
            .replace("ḍ", "d")
            .replace("Ḍ", "D")
            .replace("á", "aa")
            .replace("Á", "Aa")
            .replace("í", "ee")
            .replace("Í", "Ee")
            .replace("ú", "oo")
            .replace("Ú", "Oo")
            .replace("é", "ay")
            .replace("É", "Ay")
            .replace("ó", "oh")
            .replace("Ó", "Oh")
            .replace("x", "kh")
            .replace("X", "Kh")
            .replace("gh", "gh")
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isInitialized = false
    }
}
