package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class NurioSubject(
    val title: String,
    val description: String,
    val emoji: String,
    val screen: String
)

private val nurioSubjects = listOf(
    NurioSubject("اللغة العربية", "الحروف والإملاء والقراءة وتكوين الجمل", "📚", "ARABIC"),
    NurioSubject("اللغة الإنجليزية", "الحروف والكلمات والقواعد والمحادثة", "🔤", "ENGLISH"),
    NurioSubject("الرياضيات", "الأرقام والحساب والهندسة والتفكير", "🔢", "MATH"),
    NurioSubject("العلوم", "الإنسان والحيوانات والنباتات والفضاء", "🔬", "SCIENCE"),
    NurioSubject("الجغرافيا", "الأرض والقارات والسودان والخرائط", "🌍", "GEOGRAPHY"),
    NurioSubject("الحاسوب والتكنولوجيا", "الحاسوب والإنترنت والبرمجة والسلامة الرقمية", "💻", "COMPUTER"),
    NurioSubject("المهارات الحياتية والصحة", "النظافة والغذاء والسلامة وإدارة الوقت", "🌱", "LIFE_SKILLS"),
    NurioSubject("الفنون والإبداع", "الألوان والرسم والتصميم والأشغال اليدوية", "🎨", "ARTS"),
    NurioSubject("القيم والأخلاق", "الصدق والأمانة والاحترام والتعاون", "⭐", "VALUES"),
    NurioSubject("التربية الإسلامية", "القرآن والصلاة والأخلاق والسيرة النبوية", "🕌", "ISLAMIC")
)

@Composable
fun LearningScreen(
    onNavigate: (String) -> Unit,
    onLessonCompleted: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "📚 عالم NURIO التعليمي",
            fontSize = 25.sp
        )

        Text(
            text = "اختر المادة التي تريد تعلمها، واستمتع بالدروس والاختبارات.",
            fontSize = 16.sp
        )

        Text(
            text = "المناهج التعليمية",
            fontSize = 20.sp
        )

        nurioSubjects.forEachIndexed { index, subject ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = subject.emoji,
                        fontSize = 30.sp
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "${index + 1}. ${subject.title}",
                            fontSize = 17.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = subject.description,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Button(
                        onClick = {
                            onNavigate(subject.screen)
                        },
                        contentPadding = PaddingValues(
                            horizontal = 12.dp,
                            vertical = 8.dp
                        )
                    ) {
                        Text("ابدأ")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "🌟 تعلم كل يوم، واكتشف شيئاً جديداً!",
            fontSize = 17.sp
        )
    }
}
