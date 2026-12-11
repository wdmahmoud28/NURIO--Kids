package com.nurio.kids.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class MathExercise(
    val question: String,
    val options: List<String>,
    val answer: String,
    val explanation: String
)

@Composable
fun MathLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {

    val sections = listOf(
        "الأرقام",
        "الجمع والطرح",
        "الضرب والقسمة",
        "الكسور",
        "الهندسة",
        "القياس والوقت",
        "النقود",
        "التفكير المنطقي"
    )

    var section by remember { mutableStateOf("الأرقام") }

    val exercises = remember {
        mapOf(

            "الأرقام" to listOf(
                MathExercise(
                    "ما العدد الذي يأتي بعد 9؟",
                    listOf("8", "10", "11", "7"),
                    "10",
                    "بعد العدد 9 يأتي العدد 10."
                ),
                MathExercise(
                    "كم يساوي 5 عشرات؟",
                    listOf("5", "50", "500", "15"),
                    "50",
                    "العشرة تساوي 10، إذن 5 عشرات تساوي 50."
                ),
                MathExercise(
                    "ما العدد الأكبر؟",
                    listOf("23", "32", "13", "20"),
                    "32",
                    "32 هو العدد الأكبر بين الأعداد."
                ),
                MathExercise(
                    "ما العدد الذي يسبق 100؟",
                    listOf("99", "101", "90", "98"),
                    "99",
                    "العدد الذي يسبق 100 هو 99."
                )
            ),

            "الجمع والطرح" to listOf(
                MathExercise(
                    "كم يساوي 5 + 3؟",
                    listOf("6", "7", "8", "9"),
                    "8",
                    "5 + 3 = 8."
                ),
                MathExercise(
                    "كم يساوي 10 - 4؟",
                    listOf("5", "6", "7", "8"),
                    "6",
                    "10 - 4 = 6."
                ),
                MathExercise(
                    "معك 7 تفاحات وأعطاك صديقك 2. كم أصبحت؟",
                    listOf("8", "9", "10", "5"),
                    "9",
                    "7 + 2 = 9 تفاحات."
                ),
                MathExercise(
                    "كم يساوي 20 - 8؟",
                    listOf("10", "11", "12", "13"),
                    "12",
                    "20 - 8 = 12."
                )
            ),

            "الضرب والقسمة" to listOf(
                MathExercise(
                    "كم يساوي 3 × 4؟",
                    listOf("7", "10", "12", "14"),
                    "12",
                    "3 × 4 يعني 3 مجموعات في كل مجموعة 4، والناتج 12."
                ),
                MathExercise(
                    "كم يساوي 5 × 5؟",
                    listOf("20", "25", "30", "15"),
                    "25",
                    "5 × 5 = 25."
                ),
                MathExercise(
                    "كم يساوي 12 ÷ 3؟",
                    listOf("3", "4", "5", "6"),
                    "4",
                    "12 ÷ 3 = 4."
                ),
                MathExercise(
                    "كم يساوي 20 ÷ 5؟",
                    listOf("2", "3", "4", "5"),
                    "4",
                    "20 ÷ 5 = 4."
                )
            ),

            "الكسور" to listOf(
                MathExercise(
                    "ما الكسر الذي يمثل نصف الشيء؟",
                    listOf("1/2", "1/3", "1/4", "2/3"),
                    "1/2",
                    "النصف يعني تقسيم الشيء إلى جزأين متساويين وأخذ جزء واحد."
                ),
                MathExercise(
                    "ما نصف العدد 10؟",
                    listOf("2", "4", "5", "8"),
                    "5",
                    "10 ÷ 2 = 5."
                ),
                MathExercise(
                    "أي كسر يمثل الربع؟",
                    listOf("1/2", "1/4", "3/4", "2/3"),
                    "1/4",
                    "الربع يعني تقسيم الشيء إلى أربعة أجزاء متساوية وأخذ جزء واحد."
                ),
                MathExercise(
                    "كم يساوي 0.5 على شكل كسر؟",
                    listOf("1/2", "1/4", "1/3", "3/4"),
                    "1/2",
                    "0.5 يساوي نصفاً، أي 1/2."
                )
            ),

            "الهندسة" to listOf(
                MathExercise(
                    "كم ضلعاً للمثلث؟",
                    listOf("2", "3", "4", "5"),
                    "3",
                    "المثلث له ثلاثة أضلاع وثلاث زوايا."
                ),
                MathExercise(
                    "كم ضلعاً للمربع؟",
                    listOf("3", "4", "5", "6"),
                    "4",
                    "المربع له أربعة أضلاع متساوية."
                ),
                MathExercise(
                    "ما الشكل الذي ليس له زوايا؟",
                    listOf("مربع", "مثلث", "دائرة", "مستطيل"),
                    "دائرة",
                    "الدائرة ليس لها أضلاع مستقيمة أو زوايا."
                ),
                MathExercise(
                    "كم زاوية للمستطيل؟",
                    listOf("2", "3", "4", "5"),
                    "4",
                    "المستطيل له أربع زوايا."
                )
            ),

            "القياس والوقت" to listOf(
                MathExercise(
                    "كم دقيقة في الساعة؟",
                    listOf("30", "45", "60", "100"),
                    "60",
                    "الساعة الواحدة تحتوي على 60 دقيقة."
                ),
                MathExercise(
                    "كم يوماً في الأسبوع؟",
                    listOf("5", "6", "7", "8"),
                    "7",
                    "الأسبوع يتكون من سبعة أيام."
                ),
                MathExercise(
                    "أي وحدة نستخدم لقياس طول القلم؟",
                    listOf("كيلومتر", "سنتيمتر", "لتر", "كيلوغرام"),
                    "سنتيمتر",
                    "نستخدم السنتيمتر لقياس الأشياء الصغيرة مثل القلم."
                ),
                MathExercise(
                    "أي وحدة نستخدم لقياس وزن الجسم؟",
                    listOf("لتر", "متر", "كيلوغرام", "ساعة"),
                    "كيلوغرام",
                    "الكيلوغرام وحدة لقياس الكتلة."
                )
            ),

            "النقود" to listOf(
                MathExercise(
                    "معك 10 جنيهات واشتريت شيئاً بـ 4 جنيهات. كم الباقي؟",
                    listOf("4", "5", "6", "7"),
                    "6",
                    "10 - 4 = 6 جنيهات."
                ),
                MathExercise(
                    "معك 5 جنيهات وأعطاك والدك 5 أخرى. كم معك؟",
                    listOf("5", "10", "15", "20"),
                    "10",
                    "5 + 5 = 10 جنيهات."
                ),
                MathExercise(
                    "اشتريت كتاباً بـ 8 جنيهات وقلماً بـ 2 جنيه. كم دفعت؟",
                    listOf("8", "9", "10", "12"),
                    "10",
                    "8 + 2 = 10 جنيهات."
                ),
                MathExercise(
                    "معك 20 جنيهاً واشتريت لعبة بـ 12 جنيهاً. كم الباقي؟",
                    listOf("6", "7", "8", "9"),
                    "8",
                    "20 - 12 = 8 جنيهات."
                )
            ),

            "التفكير المنطقي" to listOf(
                MathExercise(
                    "أكمل النمط: 2، 4، 6، 8، ؟",
                    listOf("9", "10", "11", "12"),
                    "10",
                    "نضيف 2 في كل مرة، إذن العدد التالي 10."
                ),
                MathExercise(
                    "أكمل النمط: 5، 10، 15، ؟",
                    listOf("16", "18", "20", "25"),
                    "20",
                    "نضيف 5 في كل مرة."
                ),
                MathExercise(
                    "ما العدد المختلف؟ 2، 4، 6، 9، 8",
                    listOf("2", "4", "9", "8"),
                    "9",
                    "الأعداد الأخرى زوجية، أما 9 فهو فردي."
                ),
                MathExercise(
                    "إذا كان لديك 3 صناديق في كل صندوق كرتان، كم كرة لديك؟",
                    listOf("5", "6", "7", "9"),
                    "6",
                    "3 × 2 = 6 كرات."
                )
            )
        )
    }

    var completedSections by remember {
        mutableStateOf(setOf<String>())
    }

    var questionIndex by remember(section) {
        mutableIntStateOf(0)
    }

    var selectedAnswer by remember(section) {
        mutableStateOf("")
    }

    var feedback by remember(section) {
        mutableStateOf("")
    }

    var score by remember(section) {
        mutableIntStateOf(0)
    }

    var answered by remember(section) {
        mutableStateOf(false)
    }

    val currentExercises = exercises[section] ?: emptyList()

    val currentQuestion =
        currentExercises[questionIndex.coerceIn(
            0,
            currentExercises.lastIndex
        )]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            "🧮 عالم الرياضيات",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "تعلم الحساب واستمتع بالتحديات",
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            sections.forEach { item ->
                FilterChip(
                    selected = section == item,
                    onClick = { section = item },
                    label = { Text(item) }
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        "📘 درس: $section",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        when (section) {
                            "الأرقام" ->
                                "تعلم قراءة الأعداد ومقارنتها وفهم العشرات والمئات."

                            "الجمع والطرح" ->
                                "الجمع يعني إضافة الأعداد، والطرح يعني إنقاص عدد من آخر."

                            "الضرب والقسمة" ->
                                "الضرب هو جمع متكرر، والقسمة هي توزيع العدد إلى مجموعات متساوية."

                            "الكسور" ->
                                "الكسر يمثل جزءاً من كل، مثل النصف والربع."

                            "الهندسة" ->
                                "تعرف على الأشكال الهندسية وأضلاعها وزواياها."

                            "القياس والوقت" ->
                                "تعلم قياس الطول والوزن وقراءة الوقت والتقويم."

                            "النقود" ->
                                "تعلم الجمع والطرح عند الشراء وحساب الباقي."

                            else ->
                                "استخدم تفكيرك لاكتشاف الأنماط وحل الألغاز."
                        },
                        fontSize = 17.sp,
                        lineHeight = 27.sp
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            Text(
                "⭐ اختبر معلوماتك",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "السؤال ${questionIndex + 1} من ${currentExercises.size}",
                color = MaterialTheme.colorScheme.secondary
            )

            Spacer(Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = {
                    (questionIndex + 1).toFloat() /
                        currentExercises.size.toFloat()
                },
                modifier = Modifier.fillMaxWidth()
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    currentQuestion.question,
                    modifier = Modifier.padding(20.dp),
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            currentQuestion.options.forEach { option ->

                val isSelected = selectedAnswer == option

                OutlinedButton(
                    onClick = {
                        if (!answered) {
                            selectedAnswer = option
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (isSelected) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    )
                ) {
                    Text(
                        option,
                        fontSize = 21.sp
                    )
                }
            }

            if (feedback.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(15.dp)
                    ) {
                        Text(
                            feedback,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )

                        if (answered) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                currentQuestion.explanation,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }

            Button(
                onClick = {
                    if (!answered && selectedAnswer.isNotEmpty()) {
                        answered = true

                        if (selectedAnswer == currentQuestion.answer) {
                            score++
                            feedback = "أحسنت! إجابة صحيحة ⭐"
                        } else {
                            feedback =
                                "حاول مرة أخرى في السؤال القادم."
                        }
                    }
                },
                enabled = selectedAnswer.isNotEmpty() && !answered,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("تحقق من الإجابة")
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    if (questionIndex < currentExercises.lastIndex) {
                        questionIndex++
                    } else {
                        if (section !in completedSections) {
                            completedSections =
                                completedSections + section
                            onLessonCompleted()
                        }

                        questionIndex = 0
                        score = 0
                    }

                    selectedAnswer = ""
                    feedback = ""
                    answered = false
                },
                enabled = answered,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(
                    if (questionIndex == currentExercises.lastIndex) {
                        "إنهاء القسم والبدء من جديد"
                    } else {
                        "السؤال التالي"
                    }
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                "⭐ نقاطك في هذا القسم: $score",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "واصل التعلم حتى تصبح بطل الرياضيات!",
                fontSize = 15.sp
            )

            Text(
                "الأقسام المكتملة: ${completedSections.size} من ${sections.size}",
                fontSize = 16.sp
            )
        }
    }
}
