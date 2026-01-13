package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.QuizRepository
import com.example.myapplication.model.Question
import com.example.myapplication.model.QuizCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizUiState(
    val categories: List<QuizCategory> = emptyList(),
    val selectedCategoryId: Int? = null,
    val currentQuestionIndex: Int = -1,
    val selectedAnswerIndex: Int? = null,
    val isAnswerChecked: Boolean = false,
    val score: Int = 0,
    val isQuizComplete: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class QuizViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val categories = QuizRepository.getAllCategories()
                _uiState.update { it.copy(categories = categories, isLoading = false) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Błąd ładowania danych: ${e.message}"
                    )
                }
            }
        }
    }

    fun selectCategory(categoryId: Int) {
        _uiState.update { it.copy(selectedCategoryId = categoryId) }
    }

    fun startQuiz() {
        _uiState.update {
            it.copy(
                currentQuestionIndex = 0,
                score = 0,
                isQuizComplete = false,
                selectedAnswerIndex = null,
                isAnswerChecked = false
            )
        }
    }

    fun selectAnswer(answerIndex: Int) {
        if (!_uiState.value.isAnswerChecked) {
            _uiState.update { it.copy(selectedAnswerIndex = answerIndex) }
        }
    }

    fun checkAnswer() {
        val currentState = _uiState.value
        val category = currentState.categories.find { it.id == currentState.selectedCategoryId }
        val currentQuestion = category?.questions?.getOrNull(currentState.currentQuestionIndex)

        if (currentQuestion != null && currentState.selectedAnswerIndex != null) {
            val isCorrect = currentState.selectedAnswerIndex == currentQuestion.correctAnswerIndex
            val newScore = if (isCorrect) currentState.score + 1 else currentState.score

            _uiState.update {
                it.copy(
                    isAnswerChecked = true,
                    score = newScore
                )
            }
        }
    }

    fun nextQuestion() {
        val currentState = _uiState.value
        val category = currentState.categories.find { it.id == currentState.selectedCategoryId }
        val totalQuestions = category?.questions?.size ?: 0

        if (currentState.currentQuestionIndex < totalQuestions - 1) {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = currentState.currentQuestionIndex + 1,
                    selectedAnswerIndex = null,
                    isAnswerChecked = false
                )
            }
        } else {
            _uiState.update { it.copy(isQuizComplete = true) }
        }
    }

    fun getCurrentQuestion(): Question? {
        val currentState = _uiState.value
        val category = currentState.categories.find { it.id == currentState.selectedCategoryId }
        return category?.questions?.getOrNull(currentState.currentQuestionIndex)
    }

    fun getTotalQuestions(): Int {
        val currentState = _uiState.value
        val category = currentState.categories.find { it.id == currentState.selectedCategoryId }
        return category?.questions?.size ?: 0
    }

    fun resetQuiz() {
        _uiState.update {
            it.copy(
                selectedCategoryId = null,
                currentQuestionIndex = -1,
                selectedAnswerIndex = null,
                isAnswerChecked = false,
                score = 0,
                isQuizComplete = false
            )
        }
    }
}
