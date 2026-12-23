package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.AddWordDialog
import com.example.ui.components.AppTopHeader
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.BrahuiViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                BrahuiAppRoot()
            }
        }
    }
}

data class NavTabItem(
    val screen: AppScreen,
    val label: String,
    val arabicLabel: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun BrahuiAppRoot(viewModel: BrahuiViewModel = viewModel()) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val wordProgressMap by viewModel.wordProgressMap.collectAsStateWithLifecycle()
    val lessonProgressMap by viewModel.lessonProgressMap.collectAsStateWithLifecycle()
    val customWords by viewModel.customWords.collectAsStateWithLifecycle()

    val selectedLesson by viewModel.selectedLesson.collectAsStateWithLifecycle()
    val selectedGrammarTopic by viewModel.selectedGrammarTopic.collectAsStateWithLifecycle()

    val vocabSearchQuery by viewModel.vocabSearchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val showOnlyFavorites by viewModel.showOnlyFavorites.collectAsStateWithLifecycle()
    val flashcardIndex by viewModel.flashcardIndex.collectAsStateWithLifecycle()
    val isFlashcardFlipped by viewModel.isFlashcardFlipped.collectAsStateWithLifecycle()
    val showAddWordDialog by viewModel.showAddWordDialog.collectAsStateWithLifecycle()

    // Back handling
    BackHandler(enabled = currentScreen != AppScreen.HOME) {
        viewModel.navigateBack()
    }

    val navTabs = remember {
        listOf(
            NavTabItem(AppScreen.HOME, "Home", "گھر", Icons.Filled.Home, Icons.Outlined.Home),
            NavTabItem(AppScreen.LESSONS, "Lessons", "سبق", Icons.Filled.School, Icons.Outlined.School),
            NavTabItem(AppScreen.DICTIONARY, "Dictionary", "لغت", Icons.Filled.Spellcheck, Icons.Outlined.Spellcheck),
            NavTabItem(AppScreen.GRAMMAR, "Grammar", "قاعدہ", Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
            NavTabItem(AppScreen.VOCABULARY, "Vocab", "لوز", Icons.Filled.AutoStories, Icons.Outlined.AutoStories)
        )
    }

    val isFullScreenMode = currentScreen == AppScreen.LESSON_PLAYER || currentScreen == AppScreen.GRAMMAR_DETAIL

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            if (!isFullScreenMode && currentScreen != AppScreen.DICTIONARY) {
                val (screenTitle, screenSubtitle) = when (currentScreen) {
                    AppScreen.HOME -> "Brahui Learn" to "براہوئی زبان نا دربر"
                    AppScreen.LESSONS -> "Lessons & Units" to "سبق آک"
                    AppScreen.GRAMMAR -> "Grammar Guides" to "گرائمر و قاعدہ"
                    AppScreen.VOCABULARY -> "Vocabulary Builder" to "لوز بِلڈر"
                    AppScreen.PRACTICE -> "Practice & Quizzes" to "مشق و تکرار"
                    AppScreen.ALPHABET -> "Alphabet & Sounds" to "حرف آک و توار"
                    else -> "Brahui Learn" to null
                }

                AppTopHeader(
                    title = screenTitle,
                    subtitle = screenSubtitle,
                    canNavigateBack = currentScreen == AppScreen.ALPHABET,
                    onBackClick = { viewModel.navigateBack() },
                    streakDays = userProfile?.streakDays ?: 1,
                    totalXp = userProfile?.totalXp ?: 50,
                    onOpenDictionary = { viewModel.navigateTo(AppScreen.DICTIONARY) }
                )
            }
        },
        bottomBar = {
            if (!isFullScreenMode) {
                NavigationBar(
                    modifier = Modifier.testTag("main_navigation_bar"),
                    tonalElevation = 8.dp
                ) {
                    navTabs.forEach { tab ->
                        val isSelected = currentScreen == tab.screen
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { viewModel.navigateTo(tab.screen) },
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tab.label
                                )
                            },
                            label = { Text(tab.label) },
                            modifier = Modifier.testTag("nav_tab_${tab.label.lowercase()}")
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                AppScreen.HOME -> {
                    val wordOfTheDay = viewModel.allWords.firstOrNull() ?: viewModel.allWords[0]
                    HomeScreen(
                        userProfile = userProfile,
                        wordOfTheDay = wordOfTheDay,
                        totalLessons = viewModel.allLessons.size,
                        completedLessonsCount = lessonProgressMap.values.count { it.isCompleted },
                        masteredWordsCount = wordProgressMap.values.count { it.masteryLevel == 2 },
                        onNavigate = { viewModel.navigateTo(it) },
                        onPlayAudio = { roman, hint -> viewModel.playAudio(roman, hint) }
                    )
                }

                AppScreen.LESSONS -> {
                    LessonsScreen(
                        lessons = viewModel.allLessons,
                        progressMap = lessonProgressMap,
                        onSelectLesson = { viewModel.openLesson(it) }
                    )
                }

                AppScreen.LESSON_PLAYER -> {
                    selectedLesson?.let { lesson ->
                        LessonPlayerScreen(
                            lesson = lesson,
                            onComplete = { score, maxScore ->
                                viewModel.completeLesson(lesson.id, score, maxScore)
                            },
                            onBack = { viewModel.navigateBack() },
                            onPlayAudio = { roman, hint -> viewModel.playAudio(roman, hint) }
                        )
                    }
                }

                AppScreen.GRAMMAR -> {
                    GrammarScreen(
                        topics = viewModel.allGrammarTopics,
                        onSelectTopic = { viewModel.openGrammarDetail(it) },
                        onPlayAudio = { roman, hint -> viewModel.playAudio(roman, hint) }
                    )
                }

                AppScreen.GRAMMAR_DETAIL -> {
                    selectedGrammarTopic?.let { topic ->
                        GrammarDetailScreen(
                            topic = topic,
                            onBack = { viewModel.navigateBack() },
                            onPlayAudio = { roman, hint -> viewModel.playAudio(roman, hint) },
                            onRecordQuizScore = { score, max ->
                                viewModel.recordQuizCompletion(score, max)
                            }
                        )
                    }
                }

                AppScreen.VOCABULARY -> {
                    VocabularyScreen(
                        words = viewModel.allWords,
                        customWords = customWords,
                        wordProgressMap = wordProgressMap,
                        searchQuery = vocabSearchQuery,
                        onSearchQueryChange = { viewModel.setVocabSearchQuery(it) },
                        selectedCategory = selectedCategory,
                        onSelectCategory = { viewModel.setSelectedCategory(it) },
                        showOnlyFavorites = showOnlyFavorites,
                        onToggleShowOnlyFavorites = { viewModel.toggleShowOnlyFavorites() },
                        flashcardIndex = flashcardIndex,
                        isFlashcardFlipped = isFlashcardFlipped,
                        onToggleFlashcardFlip = { viewModel.toggleFlashcardFlip() },
                        onNextFlashcard = { size -> viewModel.nextFlashcard(size) },
                        onPrevFlashcard = { size -> viewModel.prevFlashcard(size) },
                        onPlayAudio = { roman, hint -> viewModel.playAudio(roman, hint) },
                        onToggleFavorite = { viewModel.toggleWordFavorite(it) },
                        onSetMastery = { wordId, level -> viewModel.setWordMastery(wordId, level) },
                        onOpenAddWordDialog = { viewModel.setShowAddWordDialog(true) },
                        onDeleteCustomWord = { viewModel.deleteCustomWord(it) },
                        onOpenDictionary = { viewModel.navigateTo(AppScreen.DICTIONARY) }
                    )
                }

                AppScreen.DICTIONARY -> {
                    DictionaryScreen(
                        entries = viewModel.allDictionaryEntries,
                        wordProgressMap = wordProgressMap,
                        onToggleFavorite = { wordId -> viewModel.toggleWordFavorite(wordId) },
                        onPlayAudio = { roman, hint -> viewModel.playAudio(roman, hint) },
                        onBack = { viewModel.navigateBack() }
                    )
                }

                AppScreen.PRACTICE -> {
                    PracticeScreen(
                        vocabulary = viewModel.allWords,
                        onRecordQuizScore = { score, max ->
                            viewModel.recordQuizCompletion(score, max)
                        },
                        onPlayAudio = { roman, hint -> viewModel.playAudio(roman, hint) }
                    )
                }

                AppScreen.ALPHABET -> {
                    AlphabetScreen(
                        letters = viewModel.allAlphabetLetters,
                        onPlayAudio = { roman, hint -> viewModel.playAudio(roman, hint) }
                    )
                }
            }

            // Custom Word Dialog
            if (showAddWordDialog) {
                AddWordDialog(
                    onDismiss = { viewModel.setShowAddWordDialog(false) },
                    onSave = { roman, arabic, english, pronunciation, category ->
                        viewModel.addCustomWord(roman, arabic, english, pronunciation, category)
                    }
                )
            }
        }
    }
}
