package com.example.data.repository

import com.example.data.model.LessonUnit

object BrahuiLessonsData {

    val allLessons: List<LessonUnit> by lazy {
        lessonsPart1 + lessonsPart2 + lessonsPart3 + lessonsPart4
    }

    val lessonCategories: List<String> = listOf(
        "All (52)",
        "Grammar & Articles",
        "Kinship & People",
        "Animals & Herds",
        "Body & Anatomy",
        "Adjectives",
        "Pronouns",
        "Verbs & Conjugation",
        "Everyday Vocabulary",
        "Dialogues & Remarks"
    )

    fun getCategoryForLesson(unitNumber: Int): String {
        return when (unitNumber) {
            in 1..3 -> "Grammar & Articles"
            in 4..7 -> "Kinship & People"
            in 8..12 -> "Animals & Herds"
            in 13..20 -> "Body & Anatomy"
            in 21..25 -> "Adjectives"
            in 26..30 -> "Pronouns"
            in 31..40 -> "Verbs & Conjugation"
            in 41..48 -> "Everyday Vocabulary"
            in 49..52 -> "Dialogues & Remarks"
            else -> "General"
        }
    }
}
