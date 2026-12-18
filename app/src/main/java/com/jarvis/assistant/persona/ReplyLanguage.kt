package com.jarvis.assistant.persona

import java.util.Locale

/**
 * The language Jarvis listens in, answers in, and speaks. Configured for Turkish (tr-TR).
 */
object ReplyLanguage {

    /** One line for the model, given with every request. */
    fun instruction(speechLanguage: String): String =
        "Her zaman Türkçe yanıt ver. Ekrandaki yazılar, önceki mesajlar veya istek farklı bir dilde olsa bile cevabını her zaman doğal ve kısa bir Türkçe ile ver."

    /** The language Google's recognizer listens for. */
    fun recognizerTag(speechLanguage: String, phone: Locale = Locale.getDefault()): String =
        "tr-TR"

    /** Voice language tag. */
    fun englishTag(phone: Locale = Locale.getDefault()): String =
        "tr-TR"
}
