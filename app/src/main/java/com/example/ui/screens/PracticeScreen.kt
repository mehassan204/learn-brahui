package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BrahuiWord
import com.example.data.model.QuizOption
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType
import com.example.ui.components.InteractiveQuizView
import com.example.ui.theme.BrahuiGoldContainer
import com.example.ui.theme.BrahuiSaffronGold
import com.example.ui.theme.BrahuiTerracotta
import com.example.ui.theme.BrahuiTerracottaContainer

enum class PracticeMode {
    MENU,
    ACTIVE_DRILL,
    DRILL_SUMMARY
}

@Composable
fun PracticeScreen(
    vocabulary: List<BrahuiWord>,
    onRecordQuizScore: (Int, Int) -> Unit,
    onPlayAudio: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var practiceMode by remember { mutableStateOf(PracticeMode.MENU) }
    var drillQuestions by remember { mutableStateOf<List<QuizQuestion>>(emptyList()) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOptionId by remember { mutableStateOf<String?>(null) }
    var isAnswerChecked by remember { mutableStateOf(false) }
    var drillScore by remember { mutableIntStateOf(0) }

    // Sentence scramble state
    val currentQuestion = drillQuestions.getOrNull(currentQuestionIndex)
    var currentSentenceTokens by remember(currentQuestionIndex, practiceMode) { mutableStateOf(listOf<String>()) }
    var remainingPoolTokens by remember(currentQuestionIndex, practiceMode) {
        mutableStateOf(currentQuestion?.scrambledWords ?: emptyList())
    }

    when (practiceMode) {
        PracticeMode.MENU -> {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
            ) {
                item {
                    Text(
                        text = "Interactive Practice Drills",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Sharpen your knowledge with adaptive quizzes, audio tests, and sentence builders.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                item {
                    PracticeModeCard(
                        title = "Speed Translation Drill",
                        subtitle = "Rapid multiple choice: English to Roman & Arabic",
                        icon = Icons.Filled.Bolt,
                        badgeText = "Fast & Fun",
                        color = BrahuiSaffronGold,
                        containerColor = BrahuiGoldContainer,
                        onClick = {
                            drillQuestions = generateTranslationDrill(vocabulary)
                            currentQuestionIndex = 0
                            drillScore = 0
                            selectedOptionId = null
                            isAnswerChecked = false
                            practiceMode = PracticeMode.ACTIVE_DRILL
                        }
                    )
                }

                item {
                    PracticeModeCard(
                        title = "Script Recognition Matcher",
                        subtitle = "Match Perso-Arabic (Nastaliq) characters to Roman Brolikva",
                        icon = Icons.Filled.Translate,
                        badgeText = "Script Training",
                        color = MaterialTheme.colorScheme.primary,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        onClick = {
                            drillQuestions = generateScriptDrill(vocabulary)
                            currentQuestionIndex = 0
                            drillScore = 0
                            selectedOptionId = null
                            isAnswerChecked = false
                            practiceMode = PracticeMode.ACTIVE_DRILL
                        }
                    )
                }

                item {
                    PracticeModeCard(
                        title = "SOV Sentence Scramble",
                        subtitle = "Arrange words in the correct Brahui Subject-Object-Verb order",
                        icon = Icons.Filled.Splitscreen,
                        badgeText = "Syntax Mastery",
                        color = BrahuiTerracotta,
                        containerColor = BrahuiTerracottaContainer,
                        onClick = {
                            drillQuestions = generateSentenceScrambleDrill()
                            currentQuestionIndex = 0
                            drillScore = 0
                            selectedOptionId = null
                            isAnswerChecked = false
                            practiceMode = PracticeMode.ACTIVE_DRILL
                        }
                    )
                }

                item {
                    PracticeModeCard(
                        title = "Audio Listening Challenge",
                        subtitle = "Listen to pronunciation and identify the correct meaning",
                        icon = Icons.Filled.GraphicEq,
                        badgeText = "Listening Skill",
                        color = Color(0xFF2E7D32),
                        containerColor = Color(0xFFE8F5E9),
                        onClick = {
                            drillQuestions = generateAudioDrill(vocabulary)
                            currentQuestionIndex = 0
                            drillScore = 0
                            selectedOptionId = null
                            isAnswerChecked = false
                            practiceMode = PracticeMode.ACTIVE_DRILL
                        }
                    )
                }
            }
        }

        PracticeMode.ACTIVE_DRILL -> {
            if (currentQuestion != null) {
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        // Header with exit button & progress
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = { practiceMode = PracticeMode.MENU }) {
                                Icon(imageVector = Icons.Filled.Close, contentDescription = "Exit Drill")
                            }

                            Text(
                                text = "Drill: ${currentQuestionIndex + 1} of ${drillQuestions.size}",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )

                            Text(
                                text = "Score: $drillScore",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        LinearProgressIndicator(
                            progress = { (currentQuestionIndex + 1).toFloat() / drillQuestions.size },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .padding(vertical = 4.dp),
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        InteractiveQuizView(
                            question = currentQuestion,
                            selectedOptionId = selectedOptionId,
                            isAnswerChecked = isAnswerChecked,
                            onSelectOption = { selectedOptionId = it },
                            currentSentenceTokens = currentSentenceTokens,
                            remainingPoolTokens = remainingPoolTokens,
                            onAddSentenceToken = { token ->
                                currentSentenceTokens = currentSentenceTokens + token
                                remainingPoolTokens = remainingPoolTokens - token
                            },
                            onRemoveSentenceToken = { index ->
                                val removed = currentSentenceTokens[index]
                                currentSentenceTokens = currentSentenceTokens.filterIndexed { i, _ -> i != index }
                                remainingPoolTokens = remainingPoolTokens + removed
                            },
                            onPlayAudio = { onPlayAudio(it, "") }
                        )
                    }

                    // Action Button
                    Button(
                        onClick = {
                            if (!isAnswerChecked) {
                                var isCorrect = false
                                if (currentQuestion.type == QuizType.SENTENCE_SCRAMBLE) {
                                    isCorrect = currentSentenceTokens == currentQuestion.correctSentenceOrder
                                } else {
                                    isCorrect = currentQuestion.options.find { it.id == selectedOptionId }?.isCorrect == true
                                }
                                if (isCorrect) drillScore++
                                isAnswerChecked = true
                            } else {
                                if (currentQuestionIndex < drillQuestions.size - 1) {
                                    currentQuestionIndex++
                                    selectedOptionId = null
                                    isAnswerChecked = false
                                } else {
                                    onRecordQuizScore(drillScore, drillQuestions.size)
                                    practiceMode = PracticeMode.DRILL_SUMMARY
                                }
                            }
                        },
                        enabled = if (!isAnswerChecked) {
                            if (currentQuestion.type == QuizType.SENTENCE_SCRAMBLE) {
                                currentSentenceTokens.isNotEmpty()
                            } else {
                                selectedOptionId != null
                            }
                        } else true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("btn_drill_action")
                    ) {
                        Text(
                            text = if (!isAnswerChecked) "Verify Answer" else if (currentQuestionIndex < drillQuestions.size - 1) "Next Challenge" else "Complete Drill",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }

        PracticeMode.DRILL_SUMMARY -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = BrahuiGoldContainer,
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Stars,
                                    contentDescription = null,
                                    tint = BrahuiSaffronGold,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Drill Completed!",
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "You scored $drillScore out of ${drillQuestions.size}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = "+${drillScore * 10} XP Added to Profile",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = BrahuiSaffronGold
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = { practiceMode = PracticeMode.MENU },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text("Back to Practice Drills")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PracticeModeCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    badgeText: String,
    color: Color,
    containerColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("practice_card_${title.take(10).lowercase()}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = containerColor,
                modifier = Modifier.size(50.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = color,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = containerColor.copy(alpha = 0.5f),
                    modifier = Modifier.padding(bottom = 4.dp)
                ) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = color,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.outline
            )
        }
    }
}

// Generators for Drills
private fun generateTranslationDrill(vocabulary: List<BrahuiWord>): List<QuizQuestion> {
    val sample = vocabulary.shuffled().take(5)
    return sample.mapIndexed { index, word ->
        val otherWords = vocabulary.filter { it.id != word.id }.shuffled().take(3)
        val options = (otherWords.map { QuizOption(it.id, it.english, false) } + QuizOption(word.id, word.english, true)).shuffled()

        QuizQuestion(
            id = "td_$index",
            question = "What is the meaning of '${word.roman}' (${word.arabic})?",
            type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
            targetWordRoman = word.roman,
            targetWordArabic = word.arabic,
            options = options,
            explanation = "'${word.roman}' means '${word.english}'."
        )
    }
}

private fun generateScriptDrill(vocabulary: List<BrahuiWord>): List<QuizQuestion> {
    val sample = vocabulary.shuffled().take(5)
    return sample.mapIndexed { index, word ->
        val otherWords = vocabulary.filter { it.id != word.id }.shuffled().take(3)
        val options = (otherWords.map { QuizOption(it.id, it.roman, false) } + QuizOption(word.id, word.roman, true)).shuffled()

        QuizQuestion(
            id = "sd_$index",
            question = "Select the correct Roman transliteration for the Arabic script:",
            type = QuizType.SCRIPT_MATCHING,
            targetWordArabic = word.arabic,
            options = options,
            explanation = "Arabic script '${word.arabic}' corresponds to Romanized Brahui '${word.roman}' (${word.english})."
        )
    }
}

private fun generateSentenceScrambleDrill(): List<QuizQuestion> {
    return listOf(
        QuizQuestion(
            id = "scramble_1",
            question = "Arrange the words to say: 'I read the book' (SOV order)",
            type = QuizType.SENTENCE_SCRAMBLE,
            correctSentenceOrder = listOf("Í", "kitáb-e", "xuána-wa"),
            scrambledWords = listOf("xuána-wa", "Í", "kitáb-e"),
            options = emptyList(),
            explanation = "Subject (Í = I) + Object (kitáb-e = book + Accusative -e) + Verb (xuána-wa = read)."
        ),
        QuizQuestion(
            id = "scramble_2",
            question = "Arrange the words to say: 'My father is a friend'",
            type = QuizType.SENTENCE_SCRAMBLE,
            correctSentenceOrder = listOf("Kanna", "báwa", "sangat", "e"),
            scrambledWords = listOf("sangat", "e", "báwa", "Kanna"),
            options = emptyList(),
            explanation = "Kanna báwa (my father) + sangat (friend) + e (is)."
        ),
        QuizQuestion(
            id = "scramble_3",
            question = "Arrange the words to say: 'The boy brings water'",
            type = QuizType.SENTENCE_SCRAMBLE,
            correctSentenceOrder = listOf("Már", "dír", "hating-ik"),
            scrambledWords = listOf("hating-ik", "dír", "Már"),
            options = emptyList(),
            explanation = "Subject (Már) + Object (dír) + Verb (hating-ik)."
        )
    )
}

private fun generateAudioDrill(vocabulary: List<BrahuiWord>): List<QuizQuestion> {
    val sample = vocabulary.shuffled().take(5)
    return sample.mapIndexed { index, word ->
        val otherWords = vocabulary.filter { it.id != word.id }.shuffled().take(3)
        val options = (otherWords.map { QuizOption(it.id, it.english, false) } + QuizOption(word.id, word.english, true)).shuffled()

        QuizQuestion(
            id = "ad_$index",
            question = "Listen to the pronunciation and select the English meaning:",
            type = QuizType.LISTENING_IDENTIFY,
            targetWordRoman = word.roman,
            targetWordArabic = word.arabic,
            options = options,
            explanation = "The audio pronounced '${word.roman}', which translates to '${word.english}'."
        )
    }
}
