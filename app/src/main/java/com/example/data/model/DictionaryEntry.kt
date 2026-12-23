package com.example.data.model

data class DictionaryEntry(
    val id: String,
    val english: String,
    val romanBrahui: String,
    val arabicBrahui: String = "",
    val letter: Char = english.firstOrNull()?.uppercaseChar() ?: 'A'
)
