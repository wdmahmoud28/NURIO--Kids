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

data class ScienceQuestion(
    val question: String,
    val options: List<String>,
    val answer: Int,
    val explanation: String
)

data class ScienceLesson(
    val title: String,
    val description: String,
    val questions: List<ScienceQuestion>
)

private val scienceLessons = listOf(
    ScienceLesson(
        "جسم الإنسان",
        "يتكون جسم الإنسان من أعضاء تعمل معاً. القلب يضخ الدم، والرئتان تساعداننا على التنفس، والدماغ يتحكم في الجسم.",
        listOf(
            ScienceQuestion(
                "ما العضو الذي يضخ الدم؟",
                listOf("القلب", "المعدة", "العين", "الأذن"),
                0, "القلب يضخ الدم إلى جميع أجزاء الجسم."
            ),
            ScienceQuestion(
                "بأي عضو نتنفس؟",
                listOf("العين", "الرئتان", "اليد", "القدم"),
                1, "الرئتان تساعدان الجسم على أخذ الأكسجين."
            ),
            ScienceQuestion(
                "ما العضو المسؤول عن التفكير؟",
                listOf("القلب", "الجلد", "الدماغ", "الأنف"),
                2, "الدماغ يتحكم في التفكير والحركة والتعلم."
            ),
            ScienceQuestion(
                "بأي عضو نرى الأشياء؟",
                listOf("الأذن", "العين", "اللسان", "اليد"),
                1, "العين تساعدنا على الرؤية."
            )
        )
    ),
    ScienceLesson(
        "الحيوانات",
        "الحيوانات كائنات حية متنوعة. منها حيوانات تعيش في البر، ومنها ما يعيش في الماء، ومنها ما يستطيع الطيران.",
        listOf(
            ScienceQuestion(
                "أي حيوان يعيش في الماء؟",
                listOf("السمكة", "الأسد", "الجمل", "الحصان"),
                0, "السمكة تعيش في الماء وتتنفس بواسطة الخياشيم."
            ),
            ScienceQuestion(
                "أي حيوان يُسمى ملك الغابة؟",
                listOf("الأرنب", "الأسد", "البقرة", "الدجاجة"),
                1, "الأسد من الحيوانات المفترسة."
            ),
            ScienceQuestion(
                "أي حيوان يعطينا الحليب؟",
                listOf("البقرة", "التمساح", "النسر", "الثعبان"),
                0, "البقرة من الحيوانات التي تعطينا الحليب."
            ),
            ScienceQuestion(
                "أي حيوان يستطيع الطيران؟",
                listOf("الفيل", "الأسد", "النسر", "الحصان"),
                2, "النسر من الطيور التي تطير."
            )
        )
    ),
    ScienceLesson(
        "النباتات",
        "النباتات كائنات حية تحتاج إلى الماء والهواء وضوء الشمس لكي تنمو. للجذور وظيفة امتصاص الماء من التربة.",
        listOf(
            ScienceQuestion(
                "ماذا تحتاج النباتات للنمو؟",
                listOf("الماء وضوء الشمس", "الحجارة فقط", "الحديد", "البلاستيك"),
                0, "تحتاج النباتات إلى الماء والهواء وضوء الشمس."
            ),
            ScienceQuestion(
                "ما الجزء الذي يمتص الماء من التربة؟",
                listOf("الزهرة", "الجذور", "الثمرة", "الورقة"),
                1, "الجذور تمتص الماء والأملاح من التربة."
            ),
            ScienceQuestion(
                "أي جزء يصنع الغذاء في معظم النباتات؟",
                listOf("الأوراق", "الجذور", "الثمار", "البذور"),
                0, "الأوراق تصنع الغذاء باستخدام ضوء الشمس."
            ),
            ScienceQuestion(
                "ماذا تعطينا الأشجار؟",
                listOf("الظل والأكسجين والثمار", "الوقود فقط", "الزجاج", "الحديد"),
                0, "الأشجار مفيدة للبيئة وتوفر الظل والثمار."
            )
        )
    ),
    ScienceLesson(
        "الماء والطقس",
        "الماء ضروري للحياة. يتبخر بفعل حرارة الشمس، ثم يتكاثف في السحب ويسقط مطراً.",
        listOf(
            ScienceQuestion(
                "ما مصدر الحرارة والضوء الرئيسي للأرض؟",
                listOf("القمر", "الشمس", "النجوم البعيدة", "البحر"),
                1, "الشمس هي المصدر الرئيسي للضوء والحرارة على الأرض."
            ),
            ScienceQuestion(
                "ماذا نسمي سقوط الماء من السحب؟",
                listOf("التبخر", "التجمد", "المطر", "الذوبان"),
                2, "المطر هو سقوط قطرات الماء من السحب."
            ),
            ScienceQuestion(
                "ما الحالة التي يكون فيها الماء على شكل ثلج؟",
                listOf("سائلة", "غازية", "صلبة", "بلا شكل"),
                2, "الثلج ماء في الحالة الصلبة."
            ),
            ScienceQuestion(
                "ماذا يحدث للماء عند تسخينه؟",
                listOf("يتبخر", "يتحول إلى حجر", "يختفي نهائياً", "يتحول إلى تراب"),
                0, "يتحول جزء من الماء إلى بخار عند التسخين."
            )
        )
    ),
    ScienceLesson(
        "الفضاء والكواكب",
        "الأرض كوكب نعيش عليه، وهي تدور حول الشمس. والقمر تابع طبيعي للأرض.",
        listOf(
            ScienceQuestion(
                "على أي كوكب نعيش؟",
                listOf("المريخ", "الأرض", "المشتري", "الزهرة"),
                1, "نعيش على كوكب الأرض."
            ),
            ScienceQuestion(
                "ما النجم الذي تدور حوله الأرض؟",
                listOf("القمر", "الشمس", "المريخ", "زحل"),
                1, "الأرض تدور حول الشمس."
            ),
            ScienceQuestion(
                "ما تابع الأرض الطبيعي؟",
                listOf("الشمس", "القمر", "عطارد", "المشتري"),
                1, "القمر هو التابع الطبيعي لكوكب الأرض."
            ),
            ScienceQuestion(
                "كم عدد كواكب المجموعة الشمسية؟",
                listOf("7", "8", "9", "10"),
                1, "عدد كواكب المجموعة الشمسية المعروفة ثمانية."
            )
        )
    ),
    ScienceLesson(
        "البيئة والطاقة",
        "البيئة تشمل الهواء والماء والتربة والكائنات الحية. علينا المحافظة عليها وترشيد استخدام الموارد.",
        listOf(
            ScienceQuestion(
                "كيف نحافظ على البيئة؟",
                listOf("رمي النفايات", "زراعة الأشجار", "تلويث الماء", "حرق الغابات"),
                1, "زراعة الأشجار تساعد على حماية البيئة."
            ),
            ScienceQuestion(
                "أي مصدر من الآتي متجدد؟",
                listOf("الشمس", "الفحم", "النفط", "الغاز الطبيعي"),
                0, "الطاقة الشمسية مصدر متجدد للطاقة."
            ),
            ScienceQuestion(
                "ماذا نفعل لتوفير الماء؟",
                listOf("نترك الصنبور مفتوحاً", "نستخدمه بإسراف", "نغلق الصنبور بعد الاستخدام", "نلوث الأنهار"),
                2, "إغلاق الصنبور يساعد على ترشيد استهلاك الماء."
            ),
            ScienceQuestion(
                "أي مما يلي يلوث الهواء؟",
                listOf("الأشجار", "الدخان", "المطر", "الهواء النقي"),
                1, "الدخان قد يحتوي على مواد تلوث الهواء."
            )
        )
    )
)

@Composable
fun ScienceLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {
    var selectedLesson by remember { mutableIntStateOf(-1) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var totalStars by remember { mutableIntStateOf(0) }

    val lesson = if (selectedLesson >= 0) {
        scienceLessons[selectedLesson]
    } else null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🔬 علوم NURIO", fontSize = 28.sp)
        Spacer(Modifier.height(8.dp))
        Text(
            "اكتشف العالم من حولك وتعلم شيئاً جديداً كل يوم!",
            fontSize = 16.sp
        )
        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("⭐ نجومي: $totalStars", fontSize = 20.sp)
                Text("📚 عدد الدروس: ${scienceLessons.size}")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (lesson == null) {
            scienceLessons.forEachIndexed { index, item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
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
                            listOf("🫀", "🐘", "🌱", "🌦️", "🪐", "🌍")[index],
                            fontSize = 30.sp
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.title, fontSize = 19.sp)
                            Text(
                                "${item.questions.size} أسئلة تعليمية",
                                fontSize = 13.sp
                            )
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

                Text(
                    question.question,
                    fontSize = 21.sp
                )

                Spacer(Modifier.height(16.dp))

                question.options.forEachIndexed { index, option ->
                    val containerColor = when {
                        answered && index == question.answer ->
                            MaterialTheme.colorScheme.primaryContainer
                        answered && index == selectedAnswer ->
                            MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = containerColor
                        ),
                        onClick = {
                            if (!answered) {
                                selectedAnswer = index
                                answered = true

                                if (index == question.answer) {
                                    score++
                                }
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
                        else
                            "💡 الإجابة الصحيحة: ${question.options[question.answer]}",
                        fontSize = 18.sp
                    )

                    Text(
                        question.explanation,
                        fontSize = 15.sp
                    )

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
                                "السؤال التالي"
                            else
                                "إنهاء الدرس"
                        )
                    }
                }
            } else {
                Text("🎉 أحسنت! أكملت الدرس", fontSize = 24.sp)
                Text(
                    "نتيجتك: $score من ${lesson.questions.size}",
                    fontSize = 20.sp
                )
                Text("⭐ حصلت على $score نجوم", fontSize = 18.sp)

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {
                        selectedLesson = -1
                        finished = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("العودة إلى دروس العلوم")
                }
            }
        }
    }
}
