package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LearningDao {

    // Word Progress
    @Query("SELECT * FROM word_progress")
    fun getAllWordProgress(): Flow<List<WordProgressEntity>>

    @Query("SELECT * FROM word_progress WHERE wordId = :wordId")
    suspend fun getWordProgress(wordId: String): WordProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWordProgress(progress: WordProgressEntity)

    @Query("UPDATE word_progress SET isFavorite = NOT isFavorite WHERE wordId = :wordId")
    suspend fun toggleFavorite(wordId: String)

    @Query("UPDATE word_progress SET masteryLevel = :masteryLevel, reviewCount = reviewCount + 1, lastReviewed = :timestamp WHERE wordId = :wordId")
    suspend fun updateMastery(wordId: String, masteryLevel: Int, timestamp: Long = System.currentTimeMillis())

    // Lesson Progress
    @Query("SELECT * FROM lesson_progress")
    fun getAllLessonProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId")
    suspend fun getLessonProgress(lessonId: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(progress: LessonProgressEntity)

    // Custom Words
    @Query("SELECT * FROM custom_words ORDER BY dateAdded DESC")
    fun getAllCustomWords(): Flow<List<CustomWordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomWord(word: CustomWordEntity): Long

    @Query("DELETE FROM custom_words WHERE id = :id")
    suspend fun deleteCustomWord(id: Long)

    // User Profile
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun getUserProfile(): Flow<UserProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserProfile(profile: UserProfileEntity)

    @Query("UPDATE user_profile SET totalXp = totalXp + :xpGain, totalLessonsCompleted = totalLessonsCompleted + :lessonsGain, totalQuizzesTaken = totalQuizzesTaken + :quizzesGain WHERE id = 1")
    suspend fun addProfileStats(xpGain: Int, lessonsGain: Int, quizzesGain: Int)
}
