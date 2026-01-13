package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.screens.QuizScreen
import com.example.myapplication.ui.screens.ResultScreen
import com.example.myapplication.ui.screens.SplashScreen
import com.example.myapplication.ui.screens.StartScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.QuizViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var showSplash by remember { mutableStateOf(true) }

                if (showSplash) {
                    SplashScreen(onTimeout = { showSplash = false })
                } else {
                    QuizApp()
                }
            }
        }
    }
}

@Composable
fun QuizApp(viewModel: QuizViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    when {
        uiState.isQuizComplete -> {
            val category = uiState.categories.find { it.id == uiState.selectedCategoryId }
            ResultScreen(
                score = uiState.score,
                totalQuestions = viewModel.getTotalQuestions(),
                categoryName = category?.title ?: "",
                onRetakeQuiz = {
                    viewModel.startQuiz()
                },
                onBackToHome = {
                    viewModel.resetQuiz()
                }
            )
        }
        uiState.selectedCategoryId != null && uiState.currentQuestionIndex >= 0 -> {
            val currentQuestion = viewModel.getCurrentQuestion()
            if (currentQuestion != null) {
                QuizScreen(
                    question = currentQuestion,
                    currentQuestionNumber = uiState.currentQuestionIndex + 1,
                    totalQuestions = viewModel.getTotalQuestions(),
                    selectedAnswerIndex = uiState.selectedAnswerIndex,
                    isAnswerChecked = uiState.isAnswerChecked,
                    onAnswerSelected = { viewModel.selectAnswer(it) },
                    onCheckAnswer = { viewModel.checkAnswer() },
                    onNextQuestion = { viewModel.nextQuestion() },
                    onBackPressed = { viewModel.resetQuiz() }
                )
            }
        }
        else -> {
            StartScreen(
                categories = uiState.categories,
                selectedCategoryId = uiState.selectedCategoryId,
                onCategorySelected = { viewModel.selectCategory(it) },
                onStartQuiz = { viewModel.startQuiz() }
            )
        }
    }
}