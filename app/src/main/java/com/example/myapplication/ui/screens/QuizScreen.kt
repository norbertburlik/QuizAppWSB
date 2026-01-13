package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Question
import com.example.myapplication.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    question: Question,
    currentQuestionNumber: Int,
    totalQuestions: Int,
    selectedAnswerIndex: Int?,
    isAnswerChecked: Boolean,
    onAnswerSelected: (Int) -> Unit,
    onCheckAnswer: () -> Unit,
    onNextQuestion: () -> Unit,
    onBackPressed: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
    ) {
        // Top bar
        TopAppBar(
            title = {
                Text(
                    text = "Pytanie $currentQuestionNumber/$totalQuestions",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackPressed) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Wróć"
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = CardBackground
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            // Progress bar
            LinearProgressIndicator(
                progress = { currentQuestionNumber.toFloat() / totalQuestions.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = PrimaryBlue,
                trackColor = BorderGray,
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Question text
            Text(
                text = question.questionText,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 28.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Answer options
            question.options.forEachIndexed { index, option ->
                AnswerOption(
                    text = option,
                    isSelected = selectedAnswerIndex == index,
                    isCorrect = isAnswerChecked && index == question.correctAnswerIndex,
                    isIncorrect = isAnswerChecked && selectedAnswerIndex == index && index != question.correctAnswerIndex,
                    isAnswerChecked = isAnswerChecked,
                    onClick = { onAnswerSelected(index) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Feedback message
            if (isAnswerChecked) {
                Spacer(modifier = Modifier.height(16.dp))

                val isCorrect = selectedAnswerIndex == question.correctAnswerIndex
                Text(
                    text = if (isCorrect) "Poprawna odpowiedź!" else "Niepoprawna odpowiedź!",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isCorrect) CorrectGreen else IncorrectRed,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Action button
            if (!isAnswerChecked) {
                Button(
                    onClick = onCheckAnswer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = selectedAnswerIndex != null,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlue,
                        disabledContainerColor = DisabledGray
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Sprawdź",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            } else {
                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlue
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Następne pytanie",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun AnswerOption(
    text: String,
    isSelected: Boolean,
    isCorrect: Boolean,
    isIncorrect: Boolean,
    isAnswerChecked: Boolean,
    onClick: () -> Unit
) {
    val borderColor = when {
        isCorrect -> CorrectGreen
        isIncorrect -> IncorrectRed
        isSelected && !isAnswerChecked -> SelectedBorder
        else -> BorderGray
    }

    val borderWidth = when {
        isCorrect || isIncorrect || (isSelected && !isAnswerChecked) -> 2.dp
        else -> 1.dp
    }

    val backgroundColor = when {
        isCorrect -> CorrectGreen.copy(alpha = 0.1f)
        isIncorrect -> IncorrectRed.copy(alpha = 0.1f)
        else -> CardBackground
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !isAnswerChecked, onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = borderWidth,
                    color = borderColor,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp)
        ) {
            Text(
                text = text,
                fontSize = 16.sp,
                color = TextPrimary,
                fontWeight = if (isSelected || isCorrect) FontWeight.Medium else FontWeight.Normal
            )
        }
    }
}
