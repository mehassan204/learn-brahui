package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "word_progress")
data class WordProgressEntity(
    @PrimaryKey val wordId: String,
    val isFavorite: Boolean = false,
    val masteryLevel: Int = 0, // 0: New, 1: Learning, 2: Mastered
    val reviewCount: Int = 0,
    val lastReviewed: Long = System.currentTimeMillis()
)

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val isCompleted: Boolean = false,
    val score: Int = 0,
    val maxScore: Int = 0,
    val stars: Int = 0,
    val completedTimestamp: Long = 0L
)

@Entity(tableName = "custom_words")
data class CustomWordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val brahuiRoman: String,
    val brahuiArabic: String,
    val englishMeaning: String,
    val pronunciationNote: String = "",
    val category: String = "Personal Notes",
    val dateAdded: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val totalXp: Int = 0,
    val streakDays: Int = 1,
    val lastActiveDate: Long = System.currentTimeMillis(),
    val totalLessonsCompleted: Int = 0,
    val totalQuizzesTaken: Int = 0
)
