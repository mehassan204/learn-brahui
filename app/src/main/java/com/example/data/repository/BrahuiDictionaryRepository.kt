package com.example.data.repository

import com.example.data.model.BrahuiWord
import com.example.data.model.DictionaryEntry

object BrahuiDictionaryRepository {

    val allDictionaryEntries: List<DictionaryEntry> by lazy {
        val baseList = dictionaryEntriesA_B +
                dictionaryEntriesC_D +
                dictionaryEntriesE_G +
                dictionaryEntriesH_L +
                dictionaryEntriesM_P +
                dictionaryEntriesQ_T +
                dictionaryEntriesU_Z

        // Also incorporate all core curriculum vocabulary words as searchable dictionary entries
        val vocabEntries = BrahuiDataProvider.vocabularyList.map { word ->
            DictionaryEntry(
                id = word.id,
                english = word.english,
                romanBrahui = word.roman,
                arabicBrahui = word.arabic,
                letter = word.english.firstOrNull { it.isLetter() }?.uppercaseChar() ?: 'A'
            )
        }

        // Combine and distinct by ID and lowercase English
        (baseList + vocabEntries)
            .distinctBy { it.id }
            .sortedWith(compareBy({ it.letter }, { it.english.lowercase() }))
    }

    val availableLetters: List<Char> by lazy {
        allDictionaryEntries.map { it.letter }.filter { it in 'A'..'Z' }.distinct().sorted()
    }

    fun DictionaryEntry.toBrahuiWord(): BrahuiWord {
        return BrahuiWord(
            id = this.id,
            roman = this.romanBrahui,
            arabic = this.arabicBrahui,
            english = this.english,
            category = "Dictionary"
        )
    }
}
