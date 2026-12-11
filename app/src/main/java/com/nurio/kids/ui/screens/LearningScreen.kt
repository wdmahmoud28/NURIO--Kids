package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nurio.kids.ui.theme.NurioPurple

private data class Lesson(
    val title: String,
    val description: String,
    val emoji: String
)

@Composable
fun LearningScreen(
    onLessonCompleted: () -> Unit
) {
    val lessons = listOf(
        Lesson("الحروف العربية", "تعلم الحروف بطريقة ممتعة", "🔤"),
        Lesson("الأرقام", "تعلم العد من 1 إلى 20", "🔢"),
        Lesson("اللغة الإنجليزية", "تعلم كلمات إنجليزية جديدة", "🌍"),
        Lesson("العلوم", "اكتشف العالم من حولك", "🔬"),
        Lesson("الحساب", "تمارين جمع وطرح بسيطة", "➕")
    )

    var completedLessons by remember {
        mutableStateOf(setOf<String>())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "📚 عالم التعليم",
            fontSize = 25.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "أنجز الدروس واجمع النجوم!",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "الدروس المكتملة: ${completedLessons.size}/${lessons.size}"
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(lessons) { lesson ->
                val isCompleted = lesson.title in completedLessons

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "${lesson.emoji} ${lesson.title}",
                            fontSize = 19.sp
                        )

                        Text(
                            text = lesson.description,
                            fontSize = 14.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                if (!isCompleted) {
                                    completedLessons =
                                        completedLessons + lesson.title
                                    onLessonCompleted()
                                }
                            },
                            enabled = !isCompleted,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NurioPurple
                            )
                        ) {
                            Text(
                                if (isCompleted) "تم الإنجاز ✓"
                                else "إكمال الدرس"
                            )
                        }
                    }
                }
            }
        }
    }
}
