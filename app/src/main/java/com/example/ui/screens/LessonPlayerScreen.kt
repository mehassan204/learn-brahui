package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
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
import com.example.data.model.LessonPhrase
import com.example.data.model.LessonUnit
import com.example.data.model.QuizType
import com.example.ui.components.AudioSpeakerButton
import com.example.ui.components.InteractiveQuizView
import com.example.ui.theme.BrahuiGoldContainer
import com.example.ui.theme.BrahuiSaffronGold

enum class LessonPlayerStep {
    LEARN_PHRASES,
    TAKE_QUIZ,
    RESULT
}

@Composable
fun LessonPlayerScreen(
    lesson: LessonUnit,
    onComplete: (score: Int, maxScore: Int) -> Unit,
    onBack: () -> Unit,
    onPlayAudio: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var currentStep by remember { mutableStateOf(LessonPlayerStep.LEARN_PHRASES) }
    var phraseIndex by remember { mutableIntStateOf(0) }

    // Quiz states
    var quizIndex by remember { mutableIntStateOf(0) }
    var selectedOptionId by remember { mutableStateOf<String?>(null) }
    var isAnswerChecked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }

    // Sentence scramble state
    val currentQuiz = lesson.quizQuestions.getOrNull(quizIndex)
    var currentSentenceTokens by remember(quizIndex) { mutableStateOf(listOf<String>()) }
    var remainingPoolTokens by remember(quizIndex) {
        mutableStateOf(currentQuiz?.scrambledWords ?: emptyList())
    }

    Scaffold(
        topBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("btn_lesson_player_back")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Exit Lesson"
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Unit ${lesson.unitNumber}: ${lesson.title}",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = when (currentStep) {
                                    LessonPlayerStep.LEARN_PHRASES -> "Step 1 of 2: Learn Key Phrases"
                                    LessonPlayerStep.TAKE_QUIZ -> "Step 2 of 2: Mastery Quiz"
                                    LessonPlayerStep.RESULT -> "Lesson Summary"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    val progressFraction = when (currentStep) {
                        LessonPlayerStep.LEARN_PHRASES -> {
                            if (lesson.phrases.isNotEmpty()) (phraseIndex + 1).toFloat() / (lesson.phrases.size * 2) else 0f
                        }
                        LessonPlayerStep.TAKE_QUIZ -> {
                            0.5f + (if (lesson.quizQuestions.isNotEmpty()) (quizIndex + 1).toFloat() / (lesson.quizQuestions.size * 2) else 0.5f)
                        }
                        LessonPlayerStep.RESULT -> 1.0f
                    }

                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            when (currentStep) {
                LessonPlayerStep.LEARN_PHRASES -> {
                    val phrase = lesson.phrases.getOrNull(phraseIndex)
                    if (phrase != null) {
                        LearnPhraseContent(
                            phrase = phrase,
                            currentIndex = phraseIndex,
                            totalCount = lesson.phrases.size,
                            onPlayAudio = { onPlayAudio(phrase.roman, phrase.audioHint) },
                            onPrevious = { if (phraseIndex > 0) phraseIndex-- },
                            onNext = {
                                if (phraseIndex < lesson.phrases.size - 1) {
                                    phraseIndex++
                                } else {
                                    currentStep = LessonPlayerStep.TAKE_QUIZ
                                }
                            }
                        )
                    }
                }

                LessonPlayerStep.TAKE_QUIZ -> {
                    if (currentQuiz != null) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = "Question ${quizIndex + 1} of ${lesson.quizQuestions.size}",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                InteractiveQuizView(
                                    question = currentQuiz,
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

                            // Bottom Check / Continue Button
                            Button(
                                onClick = {
                                    if (!isAnswerChecked) {
                                        // Evaluate
                                        var isCorrect = false
                                        if (currentQuiz.type == QuizType.SENTENCE_SCRAMBLE) {
                                            isCorrect = currentSentenceTokens == currentQuiz.correctSentenceOrder
                                        } else {
                                            isCorrect = currentQuiz.options.find { it.id == selectedOptionId }?.isCorrect == true
                                        }
                                        if (isCorrect) score++
                                        isAnswerChecked = true
                                    } else {
                                        // Proceed to next
                                        if (quizIndex < lesson.quizQuestions.size - 1) {
                                            quizIndex++
                                            selectedOptionId = null
                                            isAnswerChecked = false
                                        } else {
                                            currentStep = LessonPlayerStep.RESULT
                                            onComplete(score, lesson.quizQuestions.size)
                                        }
                                    }
                                },
                                enabled = if (!isAnswerChecked) {
                                    if (currentQuiz.type == QuizType.SENTENCE_SCRAMBLE) {
                                        currentSentenceTokens.isNotEmpty()
                                    } else {
                                        selectedOptionId != null
                                    }
                                } else true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("btn_quiz_action")
                            ) {
                                Text(
                                    text = if (!isAnswerChecked) "Check Answer" else if (quizIndex < lesson.quizQuestions.size - 1) "Next Question" else "View Results",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                )
                            }
                        }
                    }
                }

                LessonPlayerStep.RESULT -> {
                    LessonResultCard(
                        score = score,
                        maxScore = lesson.quizQuestions.size,
                        lessonTitle = lesson.title,
                        onFinish = onBack,
                        onRetry = {
                            currentStep = LessonPlayerStep.LEARN_PHRASES
                            phraseIndex = 0
                            quizIndex = 0
                            score = 0
                            selectedOptionId = null
                            isAnswerChecked = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LearnPhraseContent(
    phrase: LessonPhrase,
    currentIndex: Int,
    totalCount: Int,
    onPlayAudio: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "Phrase ${currentIndex + 1} of $totalCount",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = phrase.roman,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        ),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = phrase.arabic,
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = phrase.english,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        textAlign = TextAlign.Center
                    )

                    if (phrase.audioHint.isNotBlank()) {
                        Text(
                            text = "/ ${phrase.audioHint} /",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    AudioSpeakerButton(onClick = onPlayAudio, size = 48)

                    if (phrase.explanation.isNotBlank()) {
                        Spacer(modifier = Modifier.height(20.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = phrase.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }
        }

        // Bottom Navigation Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = onPrevious,
                enabled = currentIndex > 0,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Text("Previous")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = onNext,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("btn_phrase_next")
            ) {
                Text(if (currentIndex < totalCount - 1) "Next Phrase" else "Start Quiz")
            }
        }
    }
}

@Composable
fun LessonResultCard(
    score: Int,
    maxScore: Int,
    lessonTitle: String,
    onFinish: () -> Unit,
    onRetry: () -> Unit
) {
    val stars = when {
        maxScore == 0 -> 3
        score == maxScore -> 3
        score >= (maxScore * 0.7) -> 2
        score > 0 -> 1
        else -> 0
    }

    val xpGain = score * 15 + 25

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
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
                modifier = Modifier.size(72.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = "Lesson Complete",
                        tint = BrahuiSaffronGold,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Lesson Complete!",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = lessonTitle,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Star Rating
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(3) { index ->
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = if (index < stars) BrahuiSaffronGold else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Score: $score of $maxScore",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "+$xpGain XP Earned",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = BrahuiSaffronGold
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = onFinish,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("btn_finish_lesson")
            ) {
                Text("Continue to Curriculum")
            }

            Spacer(modifier = Modifier.height(10.dp))

            TextButton(
                onClick = onRetry,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Practice Again")
            }
        }
    }
}
