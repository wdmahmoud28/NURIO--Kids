package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class KidsApp(
    val name: String,
    val description: String,
    val emoji: String
)

@Composable
fun AppsScreen() {

    val apps = listOf(
        KidsApp("التعليم", "تطبيقات التعلم والمعرفة", "📚"),
        KidsApp("الرسم", "الإبداع والرسم والتلوين", "🎨"),
        KidsApp("القراءة", "القصص والكتب للأطفال", "📖"),
        KidsApp("الألعاب", "الألعاب التعليمية والترفيهية", "🎮"),
        KidsApp("العلوم", "تجارب واكتشافات ممتعة", "🔬")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "📱 عالم التطبيقات",
            fontSize = 25.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "مساحة آمنة لاكتشاف التطبيقات",
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(apps) { app ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Text(
                            text = app.emoji,
                            fontSize = 30.sp
                        )

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = app.name,
                                fontSize = 18.sp
                            )

                            Text(
                                text = app.description,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
