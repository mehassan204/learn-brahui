package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.CustomWordEntity
import com.example.data.local.WordProgressEntity
import com.example.data.model.BrahuiWord
import com.example.ui.components.InteractiveFlashcard
import com.example.ui.components.WordCard
import com.example.ui.theme.BrahuiTerracotta

enum class VocabViewMode {
    FLASHCARDS,
    BROWSE_LIST
}

@Composable
fun VocabularyScreen(
    words: List<BrahuiWord>,
    customWords: List<CustomWordEntity>,
    wordProgressMap: Map<String, WordProgressEntity>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedCategory: String,
    onSelectCategory: (String) -> Unit,
    showOnlyFavorites: Boolean,
    onToggleShowOnlyFavorites: () -> Unit,
    flashcardIndex: Int,
    isFlashcardFlipped: Boolean,
    onToggleFlashcardFlip: () -> Unit,
    onNextFlashcard: (Int) -> Unit,
    onPrevFlashcard: (Int) -> Unit,
    onPlayAudio: (String, String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSetMastery: (String, Int) -> Unit,
    onOpenAddWordDialog: () -> Unit,
    onDeleteCustomWord: (Long) -> Unit,
    onOpenDictionary: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var viewMode by remember { mutableStateOf(VocabViewMode.BROWSE_LIST) }

    // Combine standard words and custom user words
    val combinedList = remember(words, customWords) {
        val mappedCustom = customWords.map { custom ->
            BrahuiWord(
                id = "custom_${custom.id}",
                roman = custom.brahuiRoman,
                arabic = custom.brahuiArabic,
                english = custom.englishMeaning,
                category = custom.category,
                pronunciationNote = custom.pronunciationNote,
                exampleSentenceRoman = "Custom user vocabulary entry",
                exampleSentenceArabic = "",
                exampleSentenceEnglish = ""
            )
        }
        words + mappedCustom
    }

    val categories = remember(combinedList) {
        listOf("All") + combinedList.map { it.category }.distinct()
    }

    val filteredWords = remember(combinedList, searchQuery, selectedCategory, showOnlyFavorites, wordProgressMap) {
        val qRaw = searchQuery.trim().lowercase()
        val qNorm = qRaw
            .replace("á", "a").replace("ā", "a")
            .replace("í", "i").replace("ī", "i")
            .replace("ú", "u").replace("ū", "u")
            .replace("ō", "o").replace("ē", "e")
            .replace("ç", "c").replace("ś", "s")
            .replace("x", "kh")

        combinedList.filter { word ->
            val matchesCategory = selectedCategory == "All" || word.category == selectedCategory
            val matchesFavorite = !showOnlyFavorites || (wordProgressMap[word.id]?.isFavorite == true)
            val matchesSearch = qRaw.isBlank() ||
                    word.roman.contains(qRaw, ignoreCase = true) ||
                    word.english.contains(qRaw, ignoreCase = true) ||
                    word.arabic.contains(qRaw) ||
                    word.roman.lowercase()
                        .replace("á", "a").replace("ā", "a")
                        .replace("í", "i").replace("ī", "i")
                        .replace("ú", "u").replace("ū", "u")
                        .replace("ō", "o").replace("ē", "e")
                        .replace("ç", "c").replace("ś", "s")
                        .replace("x", "kh")
                        .contains(qNorm)

            matchesCategory && matchesFavorite && matchesSearch
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        // Brahui Dictionary Quick Button & Banner
        if (onOpenDictionary != null) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenDictionary() }
                    .testTag("btn_dictionary_banner_vocab")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Spellcheck,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Brahui Dictionary (750+ Words)",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "A-Z searchable words • Tap heart to favorite",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Button(
                        onClick = onOpenDictionary,
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier
                            .height(36.dp)
                            .testTag("btn_open_dict_from_vocab")
                    ) {
                        Text(
                            "Dictionary",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        // View Mode Switch & Add Word Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Mode Toggle (Browse vs Flashcards)
            SingleChoiceSegmentedButtonRow(modifier = Modifier.weight(1f)) {
                SegmentedButton(
                    selected = viewMode == VocabViewMode.BROWSE_LIST,
                    onClick = { viewMode = VocabViewMode.BROWSE_LIST },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
                ) {
                    Icon(
                        imageVector = Icons.Filled.List,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Word List")
                }
                SegmentedButton(
                    selected = viewMode == VocabViewMode.FLASHCARDS,
                    onClick = { viewMode = VocabViewMode.FLASHCARDS },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Style,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Flashcards")
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Add Custom Word button
            FilledTonalButton(
                onClick = onOpenAddWordDialog,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .height(40.dp)
                    .testTag("btn_add_custom_word")
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add custom word",
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = { Text("Search English, Roman, or Arabic...") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "Search"
                )
            },
            trailingIcon = {
                if (searchQuery.isNotBlank()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Clear search"
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("input_vocab_search")
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Filter Row (Categories + Favorite Toggle)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            item {
                FilterChip(
                    selected = showOnlyFavorites,
                    onClick = onToggleShowOnlyFavorites,
                    leadingIcon = {
                        Icon(
                            imageVector = if (showOnlyFavorites) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = null,
                            tint = if (showOnlyFavorites) BrahuiTerracotta else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = { Text("Favorites") }
                )
            }

            items(categories) { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { onSelectCategory(category) },
                    label = { Text(category) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Active Content
        if (filteredWords.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.SearchOff,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No words found",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Try adjusting your search query or category filter.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            when (viewMode) {
                VocabViewMode.FLASHCARDS -> {
                    val safeIndex = flashcardIndex.coerceIn(0, filteredWords.size - 1)
                    val currentWord = filteredWords[safeIndex]

                    InteractiveFlashcard(
                        word = currentWord,
                        isFlipped = isFlashcardFlipped,
                        onFlip = onToggleFlashcardFlip,
                        onPlayAudio = { onPlayAudio(currentWord.roman, currentWord.pronunciationNote) },
                        onMarkMastery = { level -> onSetMastery(currentWord.id, level) },
                        onPrevious = { onPrevFlashcard(filteredWords.size) },
                        onNext = { onNextFlashcard(filteredWords.size) },
                        currentIndex = safeIndex,
                        totalCount = filteredWords.size,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }

                VocabViewMode.BROWSE_LIST -> {
                    Text(
                        text = "Showing ${filteredWords.size} words",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 32.dp)
                    ) {
                        items(filteredWords, key = { it.id }) { word ->
                            val progress = wordProgressMap[word.id]
                            WordCard(
                                word = word,
                                isFavorite = progress?.isFavorite == true,
                                masteryLevel = progress?.masteryLevel ?: 0,
                                onPlayAudio = { onPlayAudio(word.roman, word.pronunciationNote) },
                                onToggleFavorite = { onToggleFavorite(word.id) },
                                onSetMastery = { level -> onSetMastery(word.id, level) }
                            )
                        }
                    }
                }
            }
        }
    }
}
