package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.CustomWordEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.UserProfileEntity
import com.example.data.local.WordProgressEntity
import com.example.data.model.*
import com.example.data.repository.BrahuiRepository
import com.example.data.repository.BrahuiDictionaryRepository
import com.example.ui.audio.BrahuiAudioPlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppScreen {
    HOME,
    LESSONS,
    LESSON_PLAYER,
    GRAMMAR,
    GRAMMAR_DETAIL,
    VOCABULARY,
    DICTIONARY,
    PRACTICE,
    ALPHABET
}

class BrahuiViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository = BrahuiRepository(database.learningDao())
    val audioPlayer = BrahuiAudioPlayer(application)

    // Navigation State
    private val _currentScreen = MutableStateFlow(AppScreen.HOME)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    // Navigation Backstack for Android BackHandler
    private val screenBackStack = mutableListOf<AppScreen>()

    // Current Selection
    private val _selectedLesson = MutableStateFlow<LessonUnit?>(null)
    val selectedLesson: StateFlow<LessonUnit?> = _selectedLesson.asStateFlow()

    private val _selectedGrammarTopic = MutableStateFlow<GrammarTopic?>(null)
    val selectedGrammarTopic: StateFlow<GrammarTopic?> = _selectedGrammarTopic.asStateFlow()

    // Vocabulary & Flashcard State
    private val _vocabSearchQuery = MutableStateFlow("")
    val vocabSearchQuery: StateFlow<String> = _vocabSearchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _showOnlyFavorites = MutableStateFlow(false)
    val showOnlyFavorites: StateFlow<Boolean> = _showOnlyFavorites.asStateFlow()

    private val _flashcardIndex = MutableStateFlow(0)
    val flashcardIndex: StateFlow<Int> = _flashcardIndex.asStateFlow()

    private val _isFlashcardFlipped = MutableStateFlow(false)
    val isFlashcardFlipped: StateFlow<Boolean> = _isFlashcardFlipped.asStateFlow()

    private val _showAddWordDialog = MutableStateFlow(false)
    val showAddWordDialog: StateFlow<Boolean> = _showAddWordDialog.asStateFlow()

    // Repository content
    val allLessons: List<LessonUnit> = repository.lessonUnits
    val allGrammarTopics: List<GrammarTopic> = repository.grammarTopics
    val allAlphabetLetters: List<AlphabetLetter> = repository.alphabetLetters
    val allWords: List<BrahuiWord> = repository.vocabulary
    val allDictionaryEntries: List<DictionaryEntry> = BrahuiDictionaryRepository.allDictionaryEntries

    // Database reactive states
    val userProfile: StateFlow<UserProfileEntity?> = repository.userProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val wordProgressMap: StateFlow<Map<String, WordProgressEntity>> = repository.wordProgress
        .map { list -> list.associateBy { it.wordId } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val lessonProgressMap: StateFlow<Map<String, LessonProgressEntity>> = repository.lessonProgress
        .map { list -> list.associateBy { it.lessonId } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val customWords: StateFlow<List<CustomWordEntity>> = repository.customWords
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            repository.initializeUserProfileIfNeeded()
        }
    }

    fun navigateTo(screen: AppScreen) {
        if (_currentScreen.value != screen) {
            screenBackStack.add(_currentScreen.value)
            _currentScreen.value = screen
        }
    }

    fun navigateBack(): Boolean {
        if (screenBackStack.isNotEmpty()) {
            _currentScreen.value = screenBackStack.removeAt(screenBackStack.lastIndex)
            return true
        }
        if (_currentScreen.value != AppScreen.HOME) {
            _currentScreen.value = AppScreen.HOME
            return true
        }
        return false
    }

    fun openLesson(lesson: LessonUnit) {
        _selectedLesson.value = lesson
        navigateTo(AppScreen.LESSON_PLAYER)
    }

    fun openGrammarDetail(topic: GrammarTopic) {
        _selectedGrammarTopic.value = topic
        navigateTo(AppScreen.GRAMMAR_DETAIL)
    }

    fun playAudio(text: String, phoneticHint: String = "") {
        audioPlayer.speak(text, phoneticHint)
    }

    // Vocabulary Actions
    fun setVocabSearchQuery(query: String) {
        _vocabSearchQuery.value = query
        _flashcardIndex.value = 0
        _isFlashcardFlipped.value = false
    }

    fun setSelectedCategory(category: String) {
        _selectedCategory.value = category
        _flashcardIndex.value = 0
        _isFlashcardFlipped.value = false
    }

    fun toggleShowOnlyFavorites() {
        _showOnlyFavorites.value = !_showOnlyFavorites.value
        _flashcardIndex.value = 0
        _isFlashcardFlipped.value = false
    }

    fun toggleFlashcardFlip() {
        _isFlashcardFlipped.value = !_isFlashcardFlipped.value
    }

    fun nextFlashcard(totalSize: Int) {
        if (totalSize > 0) {
            _flashcardIndex.value = (_flashcardIndex.value + 1) % totalSize
            _isFlashcardFlipped.value = false
        }
    }

    fun prevFlashcard(totalSize: Int) {
        if (totalSize > 0) {
            _flashcardIndex.value = if (_flashcardIndex.value - 1 < 0) totalSize - 1 else _flashcardIndex.value - 1
            _isFlashcardFlipped.value = false
        }
    }

    fun toggleWordFavorite(wordId: String) {
        viewModelScope.launch {
            repository.toggleWordFavorite(wordId)
        }
    }

    fun setWordMastery(wordId: String, masteryLevel: Int) {
        viewModelScope.launch {
            repository.updateWordMastery(wordId, masteryLevel)
        }
    }

    fun setShowAddWordDialog(show: Boolean) {
        _showAddWordDialog.value = show
    }

    fun addCustomWord(roman: String, arabic: String, english: String, pronunciation: String, category: String) {
        viewModelScope.launch {
            repository.addCustomWord(roman, arabic, english, pronunciation, category)
            setShowAddWordDialog(false)
        }
    }

    fun deleteCustomWord(id: Long) {
        viewModelScope.launch {
            repository.deleteCustomWord(id)
        }
    }

    // Lesson Completion
    fun completeLesson(lessonId: String, score: Int, maxScore: Int) {
        viewModelScope.launch {
            repository.completeLesson(lessonId, score, maxScore)
        }
    }

    fun recordQuizCompletion(score: Int, maxScore: Int) {
        viewModelScope.launch {
            repository.recordQuizCompletion(score, maxScore)
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioPlayer.shutdown()
    }
}
