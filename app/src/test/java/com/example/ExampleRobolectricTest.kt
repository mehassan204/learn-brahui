package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.repository.BrahuiDataProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun readStringFromContext() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Brahui Learn", appName)
    }

    @Test
    fun verifyBrahuiCurriculumData() {
        val lessons = BrahuiDataProvider.lessonUnits
        assertTrue("Curriculum must have at least 40 lessons", lessons.size >= 40)
        assertTrue("Units must contain phrases", lessons.all { it.phrases.isNotEmpty() })
        assertTrue("Units must contain quiz questions", lessons.all { it.quizQuestions.isNotEmpty() })

        val vocabulary = BrahuiDataProvider.vocabularyList
        assertTrue("Vocabulary must contain words", vocabulary.isNotEmpty())
        assertTrue("Must include Dravidian roots like Dír and Asiṭ",
            vocabulary.any { it.roman == "Dír" } && vocabulary.any { it.roman == "Asiṭ" }
        )

        val grammarTopics = BrahuiDataProvider.grammarTopics
        assertTrue("Must include grammar topics", grammarTopics.isNotEmpty())

        val alphabet = BrahuiDataProvider.alphabetLetters
        assertTrue("Must include unique Brahui phonemes like ł",
            alphabet.any { it.letterRoman.contains("Ł") }
        )
    }

    @Test
    fun verifyBrahuiDictionaryRepository() {
        val entries = com.example.data.repository.BrahuiDictionaryRepository.allDictionaryEntries
        assertTrue("Dictionary must have extensive entries", entries.size >= 500)

        val letters = com.example.data.repository.BrahuiDictionaryRepository.availableLetters
        assertTrue("Dictionary must cover from A to Z", letters.contains('A') && letters.contains('Z'))

        // Verify searchable entry
        val water = entries.firstOrNull { it.english.equals("Water", ignoreCase = true) }
        assertTrue("Dictionary must contain 'Water' (Dír)", water != null && water.romanBrahui.contains("Dīr", ignoreCase = true) || water?.romanBrahui?.contains("Dir", ignoreCase = true) == true)
    }
}
