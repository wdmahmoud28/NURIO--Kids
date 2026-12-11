package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class GeographyQuestion(
    val question: String,
    val options: List<String>,
    val answer: Int,
    val explanation: String
)

data class GeographyLesson(
    val title: String,
    val description: String,
    val questions: List<GeographyQuestion>
)

private val geographyLessons = listOf(
    GeographyLesson(
        "كوكب الأرض",
        "الأرض كوكب نعيش عليه. يتكون سطحها من يابسة وماء، وتحيط بها طبقة من الهواء تسمى الغلاف الجوي.",
        listOf(
            GeographyQuestion("ما الكوكب الذي نعيش عليه؟",
                listOf("المريخ", "الأرض", "زحل", "الزهرة"), 1,
                "الأرض هي الكوكب الذي نعيش عليه."),
            GeographyQuestion("ما الذي يغطي جزءاً كبيراً من سطح الأرض؟",
                listOf("الماء", "الرمال فقط", "الجبال فقط", "الجليد فقط"), 0,
                "الماء يغطي نحو 71% من سطح الأرض."),
            GeographyQuestion("ماذا يسمى الهواء المحيط بالأرض؟",
                listOf("الغلاف الصخري", "الغلاف الجوي", "المحيط", "القشرة"), 1,
                "الغلاف الجوي يحيط بالأرض ويساعد على حماية الحياة."),
            GeographyQuestion("ما شكل الأرض تقريباً؟",
                listOf("مربع", "مسطح تماماً", "كروي مفلطح قليلاً", "مثلث"), 2,
                "الأرض شبه كروية ومفلطحة قليلاً عند القطبين.")
        )
    ),
    GeographyLesson(
        "القارات والمحيطات",
        "تنقسم اليابسة إلى سبع قارات، وتوجد خمسة محيطات رئيسية تحيط بها وتفصل بينها.",
        listOf(
            GeographyQuestion("كم عدد القارات؟",
                listOf("5", "6", "7", "8"), 2,
                "عدد القارات سبع."),
            GeographyQuestion("في أي قارة يقع السودان؟",
                listOf("آسيا", "أفريقيا", "أوروبا", "أستراليا"), 1,
                "السودان يقع في قارة أفريقيا."),
            GeographyQuestion("ما أكبر محيط في العالم؟",
                listOf("الأطلسي", "الهندي", "الهادئ", "المتجمد الشمالي"), 2,
                "المحيط الهادئ هو أكبر المحيطات."),
            GeographyQuestion("في أي قارة تقع البرازيل؟",
                listOf("أفريقيا", "أمريكا الجنوبية", "آسيا", "أوروبا"), 1,
                "البرازيل تقع في أمريكا الجنوبية.")
        )
    ),
    GeographyLesson(
        "السودان",
        "السودان دولة تقع في شمال شرق أفريقيا. عاصمتها الخرطوم، ويمر بها نهر النيل، وتتميز بتنوع البيئات والثقافات.",
        listOf(
            GeographyQuestion("في أي قارة يقع السودان؟",
                listOf("أفريقيا", "آسيا", "أوروبا", "أمريكا الشمالية"), 0,
                "السودان دولة أفريقية."),
            GeographyQuestion("ما عاصمة السودان؟",
                listOf("عطبرة", "الخرطوم", "بورتسودان", "الأبيض"), 1,
                "الخرطوم هي عاصمة السودان."),
            GeographyQuestion("ما النهر المهم الذي يمر بالسودان؟",
                listOf("الأمازون", "النيل", "الدانوب", "الراين"), 1,
                "يمر نهر النيل بالسودان ويلتقي فيه النيل الأبيض والأزرق."),
            GeographyQuestion("على أي بحر يطل شرق السودان؟",
                listOf("البحر المتوسط", "البحر الأحمر", "بحر العرب", "البحر الأسود"), 1,
                "للسودان ساحل على البحر الأحمر.")
        )
    ),
    GeographyLesson(
        "الخرائط والاتجاهات",
        "الخريطة رسم يوضح الأماكن. الاتجاهات الأساسية أربعة: الشمال والجنوب والشرق والغرب.",
        listOf(
            GeographyQuestion("ماذا توضح الخريطة؟",
                listOf("الأماكن والمواقع", "الأصوات", "الروائح", "الألوان فقط"), 0,
                "الخريطة تمثل الأماكن والمواقع بصورة مصغرة."),
            GeographyQuestion("كم عدد الاتجاهات الأساسية؟",
                listOf("2", "3", "4", "5"), 2,
                "الاتجاهات الأساسية أربعة."),
            GeographyQuestion("من أي جهة تشرق الشمس؟",
                listOf("الغرب", "الشرق", "الشمال", "الجنوب"), 1,
                "تشرق الشمس من جهة الشرق."),
            GeographyQuestion("ما الأداة التي تساعد على تحديد الاتجاه؟",
                listOf("البوصلة", "المسطرة", "الميزان", "الساعة"), 0,
                "البوصلة تساعد على معرفة الاتجاهات.")
        )
    ),
    GeographyLesson(
        "التضاريس",
        "التضاريس هي أشكال سطح الأرض، ومنها الجبال والسهول والهضاب والوديان والصحاري.",
        listOf(
            GeographyQuestion("ما الجبل؟",
                listOf("أرض مرتفعة", "بحر عميق", "سهل منخفض", "نهر"), 0,
                "الجبل منطقة مرتفعة من سطح الأرض."),
            GeographyQuestion("ما السهل؟",
                listOf("أرض منبسطة نسبياً", "قمة جبل", "محيط", "جزيرة صغيرة"), 0,
                "السهول أراضٍ منبسطة أو قليلة الانحدار."),
            GeographyQuestion("ما الصحراء؟",
                listOf("منطقة قليلة الأمطار", "غابة كثيفة دائماً", "بحيرة", "نهر"), 0,
                "الصحراء منطقة جافة قليلة الأمطار."),
            GeographyQuestion("ماذا يسمى مجرى الماء الطبيعي؟",
                listOf("جبل", "نهر", "هضبة", "صحراء"), 1,
                "النهر مجرى طبيعي للمياه.")
        )
    ),
    GeographyLesson(
        "المناخ والبيئة",
        "المناخ هو حالة الطقس المعتادة في مكان ما خلال فترة طويلة. وتختلف البيئات بين الصحراوية والزراعية والغابية والساحلية.",
        listOf(
            GeographyQuestion("ما المناخ؟",
                listOf("حالة الطقس المعتادة لفترة طويلة", "طقس ساعة واحدة", "شكل الجبل", "نوع التربة فقط"), 0,
                "المناخ يصف أنماط الطقس على مدى طويل."),
            GeographyQuestion("أي مكان يتميز بأمطار كثيرة وأشجار كثيفة؟",
                listOf("الغابة المطيرة", "الصحراء", "القطب", "الكثبان الرملية"), 0,
                "الغابات المطيرة تتميز بالأمطار والغطاء النباتي الكثيف."),
            GeographyQuestion("ما فائدة الأشجار للبيئة؟",
                listOf("تزيد التلوث", "تحمي التربة وتوفر الظل", "تجفف الأنهار", "تمنع الهواء"), 1,
                "الأشجار تساعد على حماية التربة وتوفير موائل للكائنات."),
            GeographyQuestion("ماذا نفعل لحماية البيئة؟",
                listOf("رمي النفايات", "قطع الأشجار بلا حاجة", "زراعة الأشجار", "تلويث الأنهار"), 2,
                "زراعة الأشجار والمحافظة على النظافة تحمي البيئة.")
        )
    )
)

@Composable
fun GeographyLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {
    var selectedLesson by remember { mutableIntStateOf(-1) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var totalStars by remember { mutableIntStateOf(0) }

    val lesson = if (selectedLesson >= 0) geographyLessons[selectedLesson] else null

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🌍 جغرافيا NURIO", fontSize = 27.sp)
        Spacer(Modifier.height(8.dp))
        Text("اكتشف كوكب الأرض وتعرف على العالم!", fontSize = 16.sp)

        Spacer(Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("⭐ نجومي: $totalStars", fontSize = 20.sp)
                Text("📚 عدد الدروس: ${geographyLessons.size}")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (lesson == null) {
            geographyLessons.forEachIndexed { index, item ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 5.dp),
                    onClick = {
                        selectedLesson = index
                        questionIndex = 0
                        selectedAnswer = -1
                        score = 0
                        answered = false
                        finished = false
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            listOf("🌎", "🌐", "🇸🇩", "🧭", "⛰️", "🌦️")[index],
                            fontSize = 29.sp
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.title, fontSize = 19.sp)
                            Text("${item.questions.size} أسئلة تعليمية")
                        }
                        Text("ابدأ ←", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        } else {
            Text(lesson.title, fontSize = 24.sp)
            Spacer(Modifier.height(10.dp))

            Card(Modifier.fillMaxWidth()) {
                Text(
                    lesson.description,
                    modifier = Modifier.padding(16.dp),
                    fontSize = 17.sp,
                    lineHeight = 26.sp
                )
            }

            Spacer(Modifier.height(16.dp))

            if (!finished) {
                val question = lesson.questions[questionIndex]

                LinearProgressIndicator(
                    progress = (questionIndex + 1).toFloat() /
                        lesson.questions.size,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))
                Text(
                    "السؤال ${questionIndex + 1} من ${lesson.questions.size}",
                    fontSize = 16.sp
                )
                Spacer(Modifier.height(12.dp))
                Text(question.question, fontSize = 21.sp)
                Spacer(Modifier.height(16.dp))

                question.options.forEachIndexed { index, option ->
                    val color = when {
                        answered && index == question.answer ->
                            MaterialTheme.colorScheme.primaryContainer
                        answered && index == selectedAnswer ->
                            MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = color),
                        onClick = {
                            if (!answered) {
                                selectedAnswer = index
                                answered = true
                                if (index == question.answer) score++
                            }
                        }
                    ) {
                        Text(
                            option,
                            modifier = Modifier.padding(16.dp),
                            fontSize = 18.sp
                        )
                    }
                }

                if (answered) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        if (selectedAnswer == question.answer)
                            "🎉 إجابة صحيحة!"
                        else "💡 الإجابة الصحيحة: ${question.options[question.answer]}",
                        fontSize = 18.sp
                    )
                    Text(question.explanation, fontSize = 15.sp)
                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (questionIndex < lesson.questions.lastIndex) {
                                questionIndex++
                                selectedAnswer = -1
                                answered = false
                            } else {
                                finished = true
                                totalStars += score
                                onLessonCompleted()
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (questionIndex < lesson.questions.lastIndex)
                                "السؤال التالي" else "إنهاء الدرس"
                        )
                    }
                }
            } else {
                Text("🎉 أحسنت! أكملت الدرس", fontSize = 24.sp)
                Text("نتيجتك: $score من ${lesson.questions.size}", fontSize = 20.sp)
                Text("⭐ حصلت على $score نجوم", fontSize = 18.sp)
                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {
                        selectedLesson = -1
                        finished = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("العودة إلى دروس الجغرافيا")
                }
            }
        }
    }
}
