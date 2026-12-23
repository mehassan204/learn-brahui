package com.example.data.model

data class BrahuiWord(
    val id: String,
    val roman: String,         // Brolikva / Latin transliteration (e.g., "Jór ure?")
    val arabic: String,        // Perso-Arabic Brahui script (e.g., "جوڑ اُرے؟")
    val english: String,       // English meaning (e.g., "How are you?")
    val literalMeaning: String = "", // Optional literal breakdown
    val category: String,      // "Basics", "Family", "Numbers", etc.
    val pronunciationNote: String = "", // e.g. "J-oh-r oo-reh"
    val exampleSentenceRoman: String = "",
    val exampleSentenceArabic: String = "",
    val exampleSentenceEnglish: String = "",
    val linguisticNote: String = "" // e.g. "Dravidian root cognate to Tamil 'oru'..."
)

data class AlphabetLetter(
    val letterArabic: String,
    val letterRoman: String,
    val soundIpa: String,
    val description: String,
    val isUniqueToBrahui: Boolean,
    val exampleWordRoman: String,
    val exampleWordArabic: String,
    val exampleWordEnglish: String
)

data class LessonPhrase(
    val id: String,
    val roman: String,
    val arabic: String,
    val english: String,
    val explanation: String = "",
    val audioHint: String = ""
)

data class QuizOption(
    val id: String,
    val text: String,
    val isCorrect: Boolean
)

enum class QuizType {
    MULTIPLE_CHOICE_TRANSLATION,
    SCRIPT_MATCHING,
    SENTENCE_SCRAMBLE,
    LISTENING_IDENTIFY
}

data class QuizQuestion(
    val id: String,
    val question: String,
    val type: QuizType,
    val targetWordRoman: String = "",
    val targetWordArabic: String = "",
    val options: List<QuizOption>,
    val correctSentenceOrder: List<String> = emptyList(), // For Sentence Scramble
    val scrambledWords: List<String> = emptyList(),      // For Sentence Scramble
    val explanation: String
)

data class LessonUnit(
    val id: String,
    val unitNumber: Int,
    val title: String,
    val titleArabic: String,
    val subtitle: String,
    val iconName: String,
    val summary: String,
    val phrases: List<LessonPhrase>,
    val quizQuestions: List<QuizQuestion>
)

data class GrammarExample(
    val roman: String,
    val arabic: String,
    val english: String,
    val grammaticalBreakdown: String
)

data class GrammarRule(
    val title: String,
    val description: String,
    val examples: List<GrammarExample>
)

data class GrammarTopic(
    val id: String,
    val title: String,
    val titleArabic: String,
    val subtitle: String,
    val category: String, // "Foundations", "Nouns & Cases", "Verbs & Tenses", "Syntax"
    val overview: String,
    val dravidianHeritageNote: String = "",
    val rules: List<GrammarRule>,
    val quickQuiz: List<QuizQuestion>
)
