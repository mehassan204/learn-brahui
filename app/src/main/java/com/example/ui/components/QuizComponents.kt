package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.QuizOption
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType
import com.example.ui.theme.BrahuiTerracotta

@Composable
fun InteractiveQuizView(
    question: QuizQuestion,
    selectedOptionId: String?,
    isAnswerChecked: Boolean,
    onSelectOption: (String) -> Unit,
    // For sentence scramble
    currentSentenceTokens: List<String>,
    remainingPoolTokens: List<String>,
    onAddSentenceToken: (String) -> Unit,
    onRemoveSentenceToken: (Int) -> Unit,
    onPlayAudio: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Question badge
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Text(
                    text = when (question.type) {
                        QuizType.MULTIPLE_CHOICE_TRANSLATION -> "Translation Challenge"
                        QuizType.SCRIPT_MATCHING -> "Script Recognition"
                        QuizType.SENTENCE_SCRAMBLE -> "Build the Sentence (SOV Order)"
                        QuizType.LISTENING_IDENTIFY -> "Audio Listening Challenge"
                    },
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Text(
                text = question.question,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )

            // Optional target Arabic / Roman display
            if (question.targetWordArabic.isNotBlank() || question.targetWordRoman.isNotBlank()) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (question.targetWordRoman.isNotBlank()) {
                            Text(
                                text = question.targetWordRoman,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (question.targetWordArabic.isNotBlank()) {
                            Text(
                                text = question.targetWordArabic,
                                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.End
                            )
                        }
                        AudioSpeakerButton(
                            onClick = {
                                onPlayAudio(question.targetWordRoman.ifBlank { question.targetWordArabic })
                            },
                            size = 36
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // RENDER BASED ON QUESTION TYPE
            if (question.type == QuizType.SENTENCE_SCRAMBLE) {
                SentenceScrambleBuilder(
                    currentSentenceTokens = currentSentenceTokens,
                    remainingPoolTokens = remainingPoolTokens,
                    isAnswerChecked = isAnswerChecked,
                    onAddSentenceToken = onAddSentenceToken,
                    onRemoveSentenceToken = onRemoveSentenceToken
                )
            } else {
                // Multiple Choice or Script Matching options
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    question.options.forEach { option ->
                        val isSelected = selectedOptionId == option.id
                        val borderColor = when {
                            !isAnswerChecked && isSelected -> MaterialTheme.colorScheme.primary
                            isAnswerChecked && option.isCorrect -> Color(0xFF2E7D32) // Success green
                            isAnswerChecked && isSelected && !option.isCorrect -> Color(0xFFC62828) // Error red
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        }

                        val containerColor = when {
                            isAnswerChecked && option.isCorrect -> Color(0xFFE8F5E9)
                            isAnswerChecked && isSelected && !option.isCorrect -> Color(0xFFFFEBEE)
                            isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                            else -> MaterialTheme.colorScheme.surface
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = containerColor,
                            border = BorderStroke(if (isSelected || (isAnswerChecked && option.isCorrect)) 2.dp else 1.dp, borderColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !isAnswerChecked) { onSelectOption(option.id) }
                                .testTag("quiz_option_${option.id}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = option.text,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )

                                if (isAnswerChecked) {
                                    if (option.isCorrect) {
                                        Icon(
                                            imageVector = Icons.Filled.Check,
                                            contentDescription = "Correct",
                                            tint = Color(0xFF2E7D32)
                                        )
                                    } else if (isSelected && !option.isCorrect) {
                                        Icon(
                                            imageVector = Icons.Filled.Close,
                                            contentDescription = "Incorrect",
                                            tint = Color(0xFFC62828)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Explanation Section after check
            AnimatedVisibility(visible = isAnswerChecked) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = "Explanation",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .size(20.dp)
                                    .padding(top = 2.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = question.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SentenceScrambleBuilder(
    currentSentenceTokens: List<String>,
    remainingPoolTokens: List<String>,
    isAnswerChecked: Boolean,
    onAddSentenceToken: (String) -> Unit,
    onRemoveSentenceToken: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Your Sentence (Tap word to remove):",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(6.dp))

        // Answer Slot Area
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 60.dp)
                .padding(bottom = 12.dp)
        ) {
            if (currentSentenceTokens.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Tap words below to arrange your sentence",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            } else {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    currentSentenceTokens.forEachIndexed { index, token ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier
                                .clickable(enabled = !isAnswerChecked) { onRemoveSentenceToken(index) }
                                .testTag("token_selected_$index")
                        ) {
                            Text(
                                text = token,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        Text(
            text = "Available Words:",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(6.dp))

        // Pool of Words
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            remainingPoolTokens.forEach { token ->
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                    modifier = Modifier
                        .clickable(enabled = !isAnswerChecked) { onAddSentenceToken(token) }
                        .testTag("token_pool_$token")
                ) {
                    Text(
                        text = token,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}
