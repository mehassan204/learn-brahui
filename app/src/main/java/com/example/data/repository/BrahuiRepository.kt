package com.example.data.repository

import com.example.data.local.*
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class BrahuiRepository(private val dao: LearningDao) {

    val alphabetLetters: List<AlphabetLetter> = BrahuiDataProvider.alphabetLetters
    val vocabulary: List<BrahuiWord> = BrahuiDataProvider.vocabularyList
    val lessonUnits: List<LessonUnit> = BrahuiDataProvider.lessonUnits
    val grammarTopics: List<GrammarTopic> = BrahuiDataProvider.grammarTopics

    val wordProgress: Flow<List<WordProgressEntity>> = dao.getAllWordProgress()
    val lessonProgress: Flow<List<LessonProgressEntity>> = dao.getAllLessonProgress()
    val customWords: Flow<List<CustomWordEntity>> = dao.getAllCustomWords()
    val userProfile: Flow<UserProfileEntity?> = dao.getUserProfile()

    suspend fun initializeUserProfileIfNeeded() {
        val current = dao.getUserProfile().firstOrNull()
        if (current == null) {
            dao.upsertUserProfile(
                UserProfileEntity(
                    id = 1,
                    totalXp = 50, // Welcome bonus
                    streakDays = 1,
                    lastActiveDate = System.currentTimeMillis(),
                    totalLessonsCompleted = 0,
                    totalQuizzesTaken = 0
                )
            )
        }
    }

    suspend fun toggleWordFavorite(wordId: String) {
        val existing = dao.getWordProgress(wordId)
        if (existing == null) {
            dao.upsertWordProgress(
                WordProgressEntity(
                    wordId = wordId,
                    isFavorite = true,
                    masteryLevel = 0
                )
            )
        } else {
            dao.toggleFavorite(wordId)
        }
    }

    suspend fun updateWordMastery(wordId: String, mastery: Int) {
        val existing = dao.getWordProgress(wordId)
        if (existing == null) {
            dao.upsertWordProgress(
                WordProgressEntity(
                    wordId = wordId,
                    isFavorite = false,
                    masteryLevel = mastery,
                    reviewCount = 1
                )
            )
        } else {
            dao.updateMastery(wordId, mastery)
        }
    }

    suspend fun completeLesson(lessonId: String, score: Int, maxScore: Int) {
        val stars = when {
            maxScore == 0 -> 3
            score == maxScore -> 3
            score >= (maxScore * 0.7) -> 2
            score > 0 -> 1
            else -> 0
        }
        val xpAward = score * 15 + 25

        dao.upsertLessonProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                isCompleted = true,
                score = score,
                maxScore = maxScore,
                stars = stars,
                completedTimestamp = System.currentTimeMillis()
            )
        )

        dao.addProfileStats(
            xpGain = xpAward,
            lessonsGain = 1,
            quizzesGain = 1
        )
    }

    suspend fun recordQuizCompletion(score: Int, maxScore: Int) {
        val xpAward = score * 10
        dao.addProfileStats(
            xpGain = xpAward,
            lessonsGain = 0,
            quizzesGain = 1
        )
    }

    suspend fun addCustomWord(
        roman: String,
        arabic: String,
        english: String,
        pronunciation: String,
        category: String
    ): Long {
        return dao.insertCustomWord(
            CustomWordEntity(
                brahuiRoman = roman,
                brahuiArabic = arabic,
                englishMeaning = english,
                pronunciationNote = pronunciation,
                category = category
            )
        )
    }

    suspend fun deleteCustomWord(id: Long) {
        dao.deleteCustomWord(id)
    }
}
