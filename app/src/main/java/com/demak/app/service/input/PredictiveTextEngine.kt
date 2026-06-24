package com.demak.app.service.input

/**
 * Tiny prefix-based predictive text engine. Backed by a small bilingual
 * (Indonesian + English) frequency word list — enough to power the suggestion
 * bar without bundling a full dictionary.
 */
class PredictiveTextEngine(extraWords: List<String> = emptyList()) {

    private val words: List<String> = (BASE_WORDS + extraWords).distinct()

    /** Returns up to [limit] suggestions for the given prefix (case-insensitive). */
    fun suggest(prefix: String, limit: Int = 3): List<String> {
        if (prefix.isBlank()) return emptyList()
        val p = prefix.lowercase()
        return words.asSequence()
            .filter { it.startsWith(p) && it != p }
            .sortedBy { it.length }
            .take(limit)
            .toList()
    }

    private companion object {
        val BASE_WORDS = listOf(
            // Indonesian
            "saya", "anda", "aku", "apa", "siapa", "kapan", "kenapa", "bagaimana",
            "tolong", "terima", "kasih", "iya", "tidak", "mau", "makan", "minum",
            "bantu", "sekarang", "nanti", "halo", "selamat", "pagi", "siang", "malam",
            // English
            "hello", "help", "yes", "no", "please", "thanks", "thank", "you",
            "what", "when", "where", "who", "how", "now", "later", "good",
            "morning", "afternoon", "night", "water", "food", "call", "emergency",
        )
    }
}
