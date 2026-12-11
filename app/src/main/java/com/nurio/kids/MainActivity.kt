
package com.nurio.kids

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NurioKidsApp()
        }
    }
}

@Composable
fun NurioKidsApp() {

    MaterialTheme {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "NURIO",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Blue
            )

            Text(
                text = "مرحباً بك في عالم نوريو! 🌟",
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            Button(
                onClick = {
                    // سنضيف وظيفة الزر لاحقاً
                }
            ) {
                Text("ابدأ رحلتك")
            }
        }
    }
}
