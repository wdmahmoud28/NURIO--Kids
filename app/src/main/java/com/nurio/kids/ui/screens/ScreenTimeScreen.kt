package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ScreenTimeScreen() {

    var dailyLimit by remember {
        mutableIntStateOf(120)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "⏱️ وقت الشاشة",
            fontSize = 27.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "الحد اليومي المسموح",
            fontSize = 18.sp
        )

        Text(
            text = "$dailyLimit دقيقة",
            fontSize = 35.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Slider(
            value = dailyLimit.toFloat(),
            onValueChange = {
                dailyLimit = it.toInt()
            },
            valueRange = 30f..300f,
            steps = 8
        )

        Text(
            text = "اختر وقتاً مناسباً لاستخدام الهاتف",
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text("🛡️ نصيحة نوريو")
                Text("خذ استراحة قصيرة بعد كل فترة من استخدام الشاشة.")
            }
        }
    }
}
