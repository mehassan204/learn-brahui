package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.GrammarTopic
import com.example.ui.components.AudioSpeakerButton
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarScreen(
    topics: List<GrammarTopic>,
    onSelectTopic: (GrammarTopic) -> Unit,
    onPlayAudio: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    var activeToolIndex by remember { mutableIntStateOf(0) } // 0: Noun Cases, 1: Verb Tenses, 2: Enclitics
    var isWorkbenchExpanded by remember { mutableStateOf(true) }

    val categories = remember(topics) {
        listOf("All") + topics.map { it.category }.distinct()
    }

    val filteredTopics = remember(topics, searchQuery, selectedCategory) {
        val q = searchQuery.trim().lowercase()
        topics.filter { topic ->
            val matchesCategory = selectedCategory == "All" || topic.category.equals(selectedCategory, ignoreCase = true)
            val matchesSearch = q.isEmpty() ||
                    topic.title.lowercase().contains(q) ||
                    topic.titleArabic.contains(q) ||
                    topic.subtitle.lowercase().contains(q) ||
                    topic.overview.lowercase().contains(q) ||
                    topic.rules.any { rule ->
                        rule.title.lowercase().contains(q) ||
                        rule.description.lowercase().contains(q) ||
                        rule.examples.any { ex ->
                            ex.roman.lowercase().contains(q) ||
                            ex.english.lowercase().contains(q) ||
                            ex.arabic.contains(q)
                        }
                    }
            matchesCategory && matchesSearch
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
    ) {
        // Hero Header & Reference Info
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BrahuiTealContainer.copy(alpha = 0.45f)
                ),
                border = BorderStroke(1.dp, BrahuiTealPrimary.copy(alpha = 0.25f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("grammar_hero_banner")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = BrahuiTealPrimary
                        ) {
                            Text(
                                text = "Linguistic Reference",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }

                        Text(
                            text = "براہوئی گرائمر",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = BrahuiTealPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Classical Brahui Grammar",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Based on Denys Bray's classic grammatical treatise 'The Brahui Language' & historical Dravidian morphology. Explore complete declensions, unique negative verb infixes, enclitics, and syntactic patterns.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Metrics row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MetricPill(
                            icon = Icons.Filled.MenuBook,
                            label = "${topics.size} Chapters",
                            modifier = Modifier.weight(1f)
                        )
                        MetricPill(
                            icon = Icons.Filled.FormatListNumbered,
                            label = "${topics.sumOf { it.rules.size }} Core Rules",
                            modifier = Modifier.weight(1f)
                        )
                        MetricPill(
                            icon = Icons.Filled.Quiz,
                            label = "${topics.sumOf { it.quickQuiz.size }} Quizzes",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Interactive Grammar Workbench (Tool Selector)
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("interactive_grammar_workbench")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .animateContentSize()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = BrahuiTerracotta.copy(alpha = 0.15f),
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.BuildCircle,
                                        contentDescription = null,
                                        tint = BrahuiTerracotta,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column {
                                Text(
                                    text = "Interactive Grammar Workbench",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Live conjugator and morpheme generator",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        IconButton(
                            onClick = { isWorkbenchExpanded = !isWorkbenchExpanded },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = if (isWorkbenchExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (isWorkbenchExpanded) "Collapse" else "Expand",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    if (isWorkbenchExpanded) {
                        Spacer(modifier = Modifier.height(12.dp))

                        // Tab selector for tools
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf(
                                "Noun Cases" to Icons.Filled.Extension,
                                "Verb Tenses" to Icons.Filled.Transform,
                                "Enclitics" to Icons.Filled.Link
                            ).forEachIndexed { index, (label, icon) ->
                                val isSelected = activeToolIndex == index
                                Surface(
                                    selected = isSelected,
                                    onClick = { activeToolIndex = index },
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isSelected) MaterialTheme.colorScheme.surface else Color.Transparent,
                                    shadowElevation = if (isSelected) 1.dp else 0.dp,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(vertical = 8.dp),
                                        horizontalArrangement = Arrangement.Center,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = icon,
                                            contentDescription = null,
                                            tint = if (isSelected) BrahuiTerracotta else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                            ),
                                            color = if (isSelected) BrahuiTerracotta else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        when (activeToolIndex) {
                            0 -> InteractiveNounCaseWorkbench(onPlayAudio = onPlayAudio)
                            1 -> InteractiveVerbTenseWorkbench(onPlayAudio = onPlayAudio)
                            2 -> InteractiveEncliticWorkbench(onPlayAudio = onPlayAudio)
                        }
                    }
                }
            }
        }

        // Search & Filter Section
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                // Search Input Field
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search grammar rules, suffixes, verbs...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(imageVector = Icons.Filled.Close, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("grammar_search_input")
                )

                // Category Chips Carousel
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(categories) { category ->
                        val isSelected = selectedCategory == category
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedCategory = category },
                            label = {
                                Text(
                                    text = if (category == "All") "All Chapters (${topics.size})" else category,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                    )
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BrahuiTealPrimary,
                                selectedLabelColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }
        }

        // Section Title & Counter
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (selectedCategory == "All") "All Grammar Chapters" else "$selectedCategory Chapters",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${filteredTopics.size} of ${topics.size} available",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Topics List
        if (filteredTopics.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SearchOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "No grammar topics found",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Try searching for terms like 'past', 'negative', 'case', 'plural', or select 'All'.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            items(filteredTopics) { topic ->
                ProfessionalGrammarTopicCard(
                    topic = topic,
                    chapterNumber = topics.indexOf(topic) + 1,
                    onClick = { onSelectTopic(topic) }
                )
            }
        }
    }
}

@Composable
private fun MetricPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = BrahuiTealPrimary,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// Tool 1: Interactive Noun Case Conjugator
@Composable
private fun InteractiveNounCaseWorkbench(
    onPlayAudio: (String, String) -> Unit
) {
    val sampleNouns = listOf(
        "Urá" to "House (Vowel)",
        "Shahr" to "City (Consonant)",
        "Mash" to "Mountain",
        "Kitáb" to "Book",
        "Bandagh" to "Person"
    )
    var selectedNounIndex by remember { mutableIntStateOf(0) }

    val cases = listOf(
        "Nominative" to ("" to "Subject (The house)" to "اُرا"),
        "Accusative (-e)" to ("-e" to "Object (To/the house)" to "اُراے"),
        "Genitive (-na)" to ("-na" to "Possession (Of the house)" to "اُرا نا"),
        "Instrumental (-aṭ)" to ("-aṭ" to "Means (With the house)" to "اُرا اٹ"),
        "Ablative (-án)" to ("-án" to "Source (From the house)" to "اُرا آن"),
        "Locative (-ṭí)" to ("-ṭí" to "Inside (In the house)" to "اُراٹی"),
        "Associative (-to)" to ("-to" to "Company (With the house)" to "اُرا تو"),
        "Vocative (-á)" to ("-á" to "Address (O house!)" to "اُرا یا!")
    )
    var selectedCaseIndex by remember { mutableIntStateOf(0) }

    val (currentNoun, nounDesc) = sampleNouns[selectedNounIndex]
    val (caseName, caseData) = cases[selectedCaseIndex]
    val (suffixData, meaning) = caseData
    val (suffix, _) = suffixData

    val conjugatedRoman = "$currentNoun$suffix"

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Step 1: Choose Noun Stem",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(sampleNouns.size) { index ->
                val (noun, label) = sampleNouns[index]
                FilterChip(
                    selected = selectedNounIndex == index,
                    onClick = { selectedNounIndex = index },
                    label = { Text("$noun ($label)", style = MaterialTheme.typography.labelSmall) },
                    shape = RoundedCornerShape(10.dp)
                )
            }
        }

        Text(
            text = "Step 2: Choose Case Suffix",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // 2 rows of cases
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                cases.take(4).forEachIndexed { index, (name, _) ->
                    FilterChip(
                        selected = selectedCaseIndex == index,
                        onClick = { selectedCaseIndex = index },
                        label = { Text(name, style = MaterialTheme.typography.labelSmall) },
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                cases.drop(4).forEachIndexed { dropIdx, (name, _) ->
                    val actualIdx = dropIdx + 4
                    FilterChip(
                        selected = selectedCaseIndex == actualIdx,
                        onClick = { selectedCaseIndex = actualIdx },
                        label = { Text(name, style = MaterialTheme.typography.labelSmall) },
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }
        }

        // Conjugation Result Card
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = BrahuiTerracottaContainer.copy(alpha = 0.35f),
            border = BorderStroke(1.dp, BrahuiTerracotta.copy(alpha = 0.3f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = conjugatedRoman,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = BrahuiTerracotta
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = BrahuiTerracotta
                        ) {
                            Text(
                                text = suffix.ifEmpty { "Stem" },
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "$caseName • $meaning",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                AudioSpeakerButton(
                    onClick = { onPlayAudio(conjugatedRoman, "") },
                    size = 38,
                    containerColor = BrahuiTerracotta,
                    iconTint = Color.White
                )
            }
        }
    }
}

// Tool 2: Interactive Verb Tense Workbench (Affirmative vs Negative)
@Composable
private fun InteractiveVerbTenseWorkbench(
    onPlayAudio: (String, String) -> Unit
) {
    val sampleVerbs = listOf(
        "Bin-" to "Hear",
        "Xuán-" to "Read",
        "Kun-" to "Eat",
        "Xal-" to "Strike",
        "Hin-" to "Go"
    )
    var selectedVerbIndex by remember { mutableIntStateOf(0) }

    val forms = listOf(
        "Present Affirmative" to Triple("-i-va", "I will hear / I hear", "Bin-i-va"),
        "Present Negative (-par-)" to Triple("-par-a", "I will NOT hear", "Bin-par-a"),
        "Past Affirmative" to Triple("-ē-ṭ", "I heard", "Bin-ē-ṭ"),
        "Past Negative (-tau-)" to Triple("-tau-ṭ", "I did NOT hear", "Bin-tau-ṭ"),
        "Imperative (Singular)" to Triple("-ak", "Listen!", "Bin-ak"),
        "Prohibitive (-pa)" to Triple("-pa", "Do NOT listen!", "Bin-pa")
    )
    var selectedFormIndex by remember { mutableIntStateOf(1) } // Default to famous negative infix

    val (root, _) = sampleVerbs[selectedVerbIndex]
    val (formTitle, formData) = forms[selectedFormIndex]
    val (ending, meaningTemplate, exampleBase) = formData

    val conjugated = if (root.startsWith("Bin")) exampleBase else "${root.removeSuffix("-")}$ending"

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Step 1: Choose Verbal Root",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(sampleVerbs.size) { index ->
                val (verb, label) = sampleVerbs[index]
                FilterChip(
                    selected = selectedVerbIndex == index,
                    onClick = { selectedVerbIndex = index },
                    label = { Text("$verb ($label)", style = MaterialTheme.typography.labelSmall) },
                    shape = RoundedCornerShape(10.dp)
                )
            }
        }

        Text(
            text = "Step 2: Choose Tense / Polarity (Notice Negative Infixes!)",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                forms.take(3).forEachIndexed { index, (name, _) ->
                    FilterChip(
                        selected = selectedFormIndex == index,
                        onClick = { selectedFormIndex = index },
                        label = { Text(name, style = MaterialTheme.typography.labelSmall) },
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                forms.drop(3).forEachIndexed { dropIdx, (name, _) ->
                    val actualIdx = dropIdx + 3
                    FilterChip(
                        selected = selectedFormIndex == actualIdx,
                        onClick = { selectedFormIndex = actualIdx },
                        label = { Text(name, style = MaterialTheme.typography.labelSmall) },
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }
        }

        // Verb Result Box
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = BrahuiTealContainer.copy(alpha = 0.4f),
            border = BorderStroke(1.dp, BrahuiTealPrimary.copy(alpha = 0.3f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = conjugated,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = BrahuiTealPrimary
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (formTitle.contains("Negative") || formTitle.contains("Prohibitive"))
                                MaterialTheme.colorScheme.error
                            else
                                BrahuiTealPrimary
                        ) {
                            Text(
                                text = if (formTitle.contains("Negative") || formTitle.contains("Prohibitive")) "Negative Infix" else "Affirmative",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "$formTitle • $meaningTemplate",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                AudioSpeakerButton(
                    onClick = { onPlayAudio(conjugated, "") },
                    size = 38,
                    containerColor = BrahuiTealPrimary,
                    iconTint = Color.White
                )
            }
        }
    }
}

// Tool 3: Interactive Enclitics Reference
@Composable
private fun InteractiveEncliticWorkbench(
    onPlayAudio: (String, String) -> Unit
) {
    val enclitics = listOf(
        EncliticData("-ka", "My / To me", "Báwa-ka", "My father", "Tissu-ka", "Gave to me"),
        EncliticData("-ne", "Your / To you", "Kitáb-ne", "Your book", "Páni-ne", "Let me tell you"),
        EncliticData("-ta", "His, Her / To him", "Urá-ta", "His/her house", "Xalku-ta", "Struck him"),
        EncliticData("-nan", "Our / To us", "Shahr-nan", "Our city", "Tiss-nan", "Gave to us"),
        EncliticData("-num", "Your all's", "Mārt-num", "Your sons", "Pāne-num", "Tells you all"),
        EncliticData("-tá", "Their / To them", "Daghár-tá", "Their land", "Xalku-tá", "Struck them")
    )
    var selectedEncliticIndex by remember { mutableIntStateOf(0) }
    val item = enclitics[selectedEncliticIndex]

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Select Pronominal Enclitic Suffix:",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(enclitics.size) { index ->
                val e = enclitics[index]
                FilterChip(
                    selected = selectedEncliticIndex == index,
                    onClick = { selectedEncliticIndex = index },
                    label = { Text("${e.suffix} (${e.meaning})", style = MaterialTheme.typography.labelSmall) },
                    shape = RoundedCornerShape(10.dp)
                )
            }
        }

        // Live display on noun vs verb
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = BrahuiGoldContainer.copy(alpha = 0.4f),
            border = BorderStroke(1.dp, BrahuiSaffronGold.copy(alpha = 0.3f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "Enclitic ${item.suffix} (${item.meaning})",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = BrahuiGoldOnContainer
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "1. Attached to Noun (Possession):",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${item.nounExample} ➔ “${item.nounMeaning}”",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    AudioSpeakerButton(
                        onClick = { onPlayAudio(item.nounExample, "") },
                        size = 34
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "2. Attached to Verb (Object):",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${item.verbExample} ➔ “${item.verbMeaning}”",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    AudioSpeakerButton(
                        onClick = { onPlayAudio(item.verbExample, "") },
                        size = 34
                    )
                }
            }
        }
    }
}

private data class EncliticData(
    val suffix: String,
    val meaning: String,
    val nounExample: String,
    val nounMeaning: String,
    val verbExample: String,
    val verbMeaning: String
)

@Composable
fun ProfessionalGrammarTopicCard(
    topic: GrammarTopic,
    chapterNumber: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val categoryColor = when (topic.category) {
        "Foundations" -> BrahuiTealPrimary
        "Nouns & Cases" -> BrahuiTerracotta
        "Adjectives & Adverbs" -> Color(0xFF2E7D32)
        "Pronouns & Enclitics" -> Color(0xFF00796B)
        "Verbs & Conjugation" -> Color(0xFF5E35B1)
        "Syntax & Structure" -> Color(0xFFC25500)
        else -> MaterialTheme.colorScheme.primary
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("grammar_card_${topic.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            // Category & Chapter Badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = categoryColor.copy(alpha = 0.12f)
                    ) {
                        Text(
                            text = "Ch. $chapterNumber • ${topic.category}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = categoryColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    if (topic.dravidianHeritageNote.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = BrahuiGoldContainer.copy(alpha = 0.4f)
                        ) {
                            Text(
                                text = "Dravidian Origin",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = BrahuiGoldOnContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Arabic Script Chapter Title
                Text(
                    text = topic.titleArabic,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Default
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main English Title
            Text(
                text = topic.title,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Subtitle
            Text(
                text = topic.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Rules preview snippet
            if (topic.rules.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Rule,
                            contentDescription = null,
                            tint = categoryColor,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Key: ${topic.rules.first().title}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Bottom row: Metrics + Action button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${topic.rules.size} rules • ${topic.quickQuiz.size} quiz questions",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline
                )

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = categoryColor,
                    modifier = Modifier.clickable { onClick() }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Study Guide",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Filled.ChevronRight,
                            contentDescription = "Read Guide",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
