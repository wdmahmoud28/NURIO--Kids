package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GamesScreen() {

    var number1 by remember { mutableIntStateOf(0) }
    var number2 by remember { mutableIntStateOf(0) }
    var answer by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("حل المسألة واجمع النجوم!") }

    fun newQuestion() {
        number1 = (1..10).random()
        number2 = (1..10).random()
        answer = number1 + number2
        message = "حاول مرة أخرى 💪"
    }

    LaunchedEffect(Unit) {
        newQuestion()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "🎮 ألعاب NURIO",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "⭐ نقاطك: $score",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "$number1 + $number2 = ?",
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        (0..3).forEach { index ->
            val option = answer + index - 1

            Button(
                onClick = {
                    if (option == answer) {
                        score += 1
                        message = "أحسنت! إجابة صحيحة 🎉"
                        newQuestion()
                    } else {
                        message = "حاول مرة أخرى 💪"
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp)
            ) {
                Text(
                    text = option.toString(),
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = message,
            fontSize = 17.sp
        )
    }
}
