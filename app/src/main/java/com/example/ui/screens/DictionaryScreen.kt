package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.WordProgressEntity
import com.example.data.model.DictionaryEntry
import com.example.ui.components.AudioSpeakerButton
import com.example.ui.theme.BrahuiSaffronGold
import com.example.ui.theme.BrahuiTerracotta

private fun normalizeSearch(text: String): String {
    return text.lowercase()
        .replace("á", "a").replace("ā", "a").replace("à", "a")
        .replace("é", "e").replace("ē", "e")
        .replace("í", "i").replace("ī", "i")
        .replace("ó", "o").replace("ō", "o")
        .replace("ú", "u").replace("ū", "u")
        .replace("ç", "c")
        .replace("ś", "s")
        .replace("x", "kh")
        .replace("ɬ", "l").replace("ł", "l").replace("ݪ", "l")
        .replace("ṭ", "t")
        .replace("ḍ", "d")
        .replace("ṛ", "r")
        .trim()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictionaryScreen(
    entries: List<DictionaryEntry>,
    wordProgressMap: Map<String, WordProgressEntity>,
    onToggleFavorite: (String) -> Unit,
    onPlayAudio: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedLetter by remember { mutableStateOf<Char?>(null) }
    var showOnlyFavorites by remember { mutableStateOf(false) }

    val letters = remember(entries) {
        listOf<Char?>(null) + entries.map { it.letter }.filter { it in 'A'..'Z' }.distinct().sorted()
    }

    val favoriteIds = remember(wordProgressMap) {
        wordProgressMap.filterValues { it.isFavorite }.keys
    }

    val filteredEntries = remember(entries, searchQuery, selectedLetter, showOnlyFavorites, favoriteIds) {
        val qRaw = searchQuery.trim().lowercase()
        val qNorm = normalizeSearch(searchQuery)

        entries.filter { entry ->
            val matchesSearch = if (qRaw.isBlank()) {
                true
            } else {
                val eng = entry.english.lowercase()
                val rom = entry.romanBrahui.lowercase()
                val ara = entry.arabicBrahui
                val romNorm = normalizeSearch(entry.romanBrahui)

                eng.contains(qRaw) ||
                        rom.contains(qRaw) ||
                        romNorm.contains(qNorm) ||
                        ara.contains(qRaw)
            }

            val matchesLetter = if (selectedLetter == null) {
                true
            } else {
                entry.letter == selectedLetter
            }

            val matchesFavorite = if (showOnlyFavorites) {
                favoriteIds.contains(entry.id)
            } else {
                true
            }

            matchesSearch && matchesLetter && matchesFavorite
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Brahui Dictionary",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = "${entries.size}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = "جامع براہوئی لغت نامہ • Search & Favorites",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("btn_back_dictionary")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    // Quick Favorite toggle in top bar with badge
                    IconButton(
                        onClick = { showOnlyFavorites = !showOnlyFavorites },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("btn_toggle_favorite_filter")
                    ) {
                        BadgedBox(
                            badge = {
                                if (favoriteIds.isNotEmpty()) {
                                    Badge(
                                        containerColor = BrahuiTerracotta,
                                        contentColor = Color.White
                                    ) {
                                        Text("${favoriteIds.size}")
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (showOnlyFavorites) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Favorites Only",
                                tint = if (showOnlyFavorites) BrahuiTerracotta else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Search Bar & Filter Controls
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    // Search text field
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search English, Roman, or Arabic...") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Search",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(
                                        imageVector = Icons.Filled.Clear,
                                        contentDescription = "Clear search"
                                    )
                                }
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_dictionary_search")
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Row of filter chips: Favorite filter button & Letter pills
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Favorite filter button (prominent "faborite" button)
                        FilterChip(
                            selected = showOnlyFavorites,
                            onClick = { showOnlyFavorites = !showOnlyFavorites },
                            label = {
                                Text(
                                    text = if (showOnlyFavorites) "★ Favorites (${favoriteIds.size})" else "☆ Favorites (${favoriteIds.size})",
                                    fontWeight = if (showOnlyFavorites) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (showOnlyFavorites) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = null,
                                    tint = if (showOnlyFavorites) BrahuiTerracotta else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BrahuiTerracotta.copy(alpha = 0.18f),
                                selectedLabelColor = BrahuiTerracotta
                            ),
                            modifier = Modifier.testTag("chip_favorite_filter")
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        // Alphabet horizontal row
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(letters) { letter ->
                                val isSelected = selectedLetter == letter
                                val label = letter?.toString() ?: "All"

                                FilterChip(
                                    selected = isSelected,
                                    onClick = { selectedLetter = letter },
                                    label = { Text(label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier.testTag("chip_letter_${label.lowercase()}")
                                )
                            }
                        }
                    }

                    // Count and Reset Row
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${filteredEntries.size} words found",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (searchQuery.isNotEmpty() || selectedLetter != null || showOnlyFavorites) {
                            Text(
                                text = "Clear All Filters",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier
                                    .clickable {
                                        searchQuery = ""
                                        selectedLetter = null
                                        showOnlyFavorites = false
                                    }
                                    .padding(4.dp)
                                    .testTag("btn_reset_filters")
                            )
                        }
                    }
                }
            }

            // Word List or Empty State
            if (filteredEntries.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (showOnlyFavorites) BrahuiTerracotta.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.size(80.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (showOnlyFavorites) Icons.Filled.FavoriteBorder else Icons.Filled.SearchOff,
                                    contentDescription = null,
                                    modifier = Modifier.size(40.dp),
                                    tint = if (showOnlyFavorites) BrahuiTerracotta else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = if (showOnlyFavorites) "No favorite words saved yet" else "No matching words found",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (showOnlyFavorites)
                                "Tap the heart (♥) button on any word in the dictionary to save it to your favorites list!"
                            else
                                "Try searching for a different English or Brahui word or select 'All' letters.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredEntries, key = { it.id }) { entry ->
                        val isFavorite = favoriteIds.contains(entry.id)

                        DictionaryWordCard(
                            entry = entry,
                            isFavorite = isFavorite,
                            onToggleFavorite = { onToggleFavorite(entry.id) },
                            onPlayAudio = { onPlayAudio(entry.romanBrahui, "") }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DictionaryWordCard(
    entry: DictionaryEntry,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onPlayAudio: () -> Unit
) {
    val heartColor by animateColorAsState(
        targetValue = if (isFavorite) BrahuiTerracotta else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
        label = "heartColor"
    )

    val scale by animateFloatAsState(
        targetValue = if (isFavorite) 1.15f else 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "heartScale"
    )

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isFavorite)
                BrahuiTerracotta.copy(alpha = 0.05f)
            else
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("dict_card_${entry.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // First Letter Badge
            Surface(
                shape = CircleShape,
                color = if (isFavorite) BrahuiTerracotta.copy(alpha = 0.15f) else MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = entry.letter.toString(),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isFavorite) BrahuiTerracotta else MaterialTheme.colorScheme.primary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Main Text Column: English & Brahui
            Column(
                modifier = Modifier.weight(1f)
            ) {
                // English word
                Text(
                    text = entry.english,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(2.dp))

                // Brahui Roman & Arabic script
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = entry.romanBrahui,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )

                    if (entry.arabicBrahui.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
                        ) {
                            Text(
                                text = entry.arabicBrahui,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            // Audio speaker button
            AudioSpeakerButton(
                onClick = onPlayAudio,
                size = 38
            )

            Spacer(modifier = Modifier.width(4.dp))

            // Interactive Favorite Button (faborite button requested by user)
            IconButton(
                onClick = onToggleFavorite,
                modifier = Modifier
                    .size(48.dp)
                    .minimumInteractiveComponentSize()
                    .testTag("btn_favorite_${entry.id}")
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                    tint = heartColor,
                    modifier = Modifier.scale(scale)
                )
            }
        }
    }
}
