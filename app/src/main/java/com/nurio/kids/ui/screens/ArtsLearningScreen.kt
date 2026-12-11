package com.nurio.kids.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ArtsQuestion(
    val question: String,
    val options: List<String>,
    val answer: Int,
    val explanation: String
)

data class ArtsLesson(
    val title: String,
    val description: String,
    val questions: List<ArtsQuestion>
)

private val artsLessons = listOf(
    ArtsLesson(
        "الألوان الأساسية",
        "الألوان الأساسية في الرسم التقليدي هي الأحمر والأصفر والأزرق. يمكن مزجها للحصول على ألوان أخرى.",
        listOf(
            ArtsQuestion("ما الألوان الأساسية في الرسم التقليدي؟",
                listOf("الأحمر والأصفر والأزرق", "الأخضر والوردي والأسود", "الأبيض والرمادي والبني", "البرتقالي والبنفسجي"), 0,
                "الألوان الأساسية التقليدية هي الأحمر والأصفر والأزرق."),
            ArtsQuestion("ماذا ينتج من مزج الأصفر والأزرق؟",
                listOf("الأخضر", "الأحمر", "الأسود", "الوردي"), 0,
                "مزج الأصفر والأزرق يعطي اللون الأخضر في الرسم."),
            ArtsQuestion("ماذا ينتج من مزج الأحمر والأصفر؟",
                listOf("البنفسجي", "البرتقالي", "الأزرق", "الأبيض"), 1,
                "مزج الأحمر والأصفر يعطي اللون البرتقالي."),
            ArtsQuestion("ما اللون الذي نحصل عليه من مزج الأحمر والأزرق؟",
                listOf("الأخضر", "الأصفر", "البنفسجي", "البرتقالي"), 2,
                "مزج الأحمر والأزرق يعطي البنفسجي في الرسم.")
        )
    ),
    ArtsLesson(
        "الأشكال والخطوط",
        "نستخدم الخطوط والأشكال لبناء الرسومات. من الأشكال الأساسية الدائرة والمربع والمثلث والمستطيل.",
        listOf(
            ArtsQuestion("كم ضلعاً للمثلث؟",
                listOf("2", "3", "4", "5"), 1,
                "المثلث له ثلاثة أضلاع."),
            ArtsQuestion("أي شكل له أربعة أضلاع متساوية وزوايا قائمة؟",
                listOf("الدائرة", "المثلث", "المربع", "البيضاوي"), 2,
                "المربع له أربعة أضلاع متساوية وأربع زوايا قائمة."),
            ArtsQuestion("ما الشكل الذي لا يحتوي على أضلاع؟",
                listOf("المربع", "المثلث", "الدائرة", "المستطيل"), 2,
                "الدائرة شكل منحني ليس له أضلاع مستقيمة."),
            ArtsQuestion("ماذا نستخدم لرسم خط مستقيم؟",
                listOf("المسطرة", "الملعقة", "الكوب", "الكرة"), 0,
                "المسطرة تساعد على رسم خطوط مستقيمة.")
        )
    ),
    ArtsLesson(
        "الرسم والتلوين",
        "الرسم طريقة للتعبير عن الأفكار والمشاعر. يمكن استخدام الأقلام والألوان والورق لرسم الطبيعة والأشخاص والأشياء.",
        listOf(
            ArtsQuestion("ما الأداة المناسبة للتلوين؟",
                listOf("الألوان", "المطرقة", "المسمار", "المفتاح"), 0,
                "الأقلام الملونة والألوان المائية أدوات للرسم والتلوين."),
            ArtsQuestion("ماذا نرسم باستخدام الخيال؟",
                listOf("أفكاراً وصوراً مبتكرة", "الأرقام فقط", "لا شيء", "الأصوات"), 0,
                "الخيال يساعدنا على ابتكار رسومات جديدة."),
            ArtsQuestion("ما الذي يساعد على إبراز الضوء والظل؟",
                listOf("تدرجات الألوان", "تمزيق الورق", "إغلاق الدفتر", "إخفاء الرسم"), 0,
                "تدرجات الألوان تساعد على إظهار العمق والضوء والظل."),
            ArtsQuestion("هل توجد طريقة واحدة صحيحة لكل الرسومات؟",
                listOf("نعم دائماً", "لا، توجد طرق وأساليب مختلفة", "يجب نسخ الجميع", "لا يجوز الابتكار"), 1,
                "الفن يسمح بأساليب متنوعة والتعبير الشخصي.")
        )
    ),
    ArtsLesson(
        "الأشغال اليدوية",
        "الأشغال اليدوية تعني صنع أشياء مفيدة أو جميلة باستخدام الورق والكرتون والخامات الآمنة المتاحة.",
        listOf(
            ArtsQuestion("ماذا يمكن أن نصنع من الورق؟",
                listOf("طائرة ورقية", "سيارة حقيقية", "جبل", "نهر"), 0,
                "يمكن طي الورق لصنع أشكال مثل الطائرات الورقية."),
            ArtsQuestion("ما فائدة إعادة استخدام المواد؟",
                listOf("تقليل النفايات", "زيادة القمامة", "تلويث البيئة", "إهدار الموارد"), 0,
                "إعادة الاستخدام تقلل النفايات وتحافظ على الموارد."),
            ArtsQuestion("أي أداة نستخدمها لقص الورق بأمان؟",
                listOf("مقص مناسب للأطفال بإشراف بالغ", "سكين حاد", "شفرة مكشوفة", "منشار"), 0,
                "يستخدم الطفل مقصاً آمناً مناسباً لعمره وتحت إشراف بالغ."),
            ArtsQuestion("ماذا نفعل بعد الانتهاء من العمل؟",
                listOf("ننظف المكان ونعيد الأدوات", "نترك الفوضى", "نرمي الأدوات", "نؤذي الآخرين"), 0,
                "ترتيب الأدوات والمحافظة على النظافة جزء من العمل الجيد.")
        )
    ),
    ArtsLesson(
        "التصميم والإبداع",
        "التصميم هو ترتيب العناصر بطريقة جميلة ومفيدة. الإبداع يعني إيجاد أفكار جديدة وتجربة حلول مختلفة.",
        listOf(
            ArtsQuestion("ما التصميم؟",
                listOf("ترتيب العناصر لتحقيق هدف", "تكسير الأشياء", "نسخ كل شيء", "إخفاء الأفكار"), 0,
                "التصميم يجمع العناصر بطريقة منظمة ومناسبة."),
            ArtsQuestion("ماذا يعني الإبداع؟",
                listOf("ابتكار أفكار جديدة", "رفض كل الأفكار", "تكرار دون تفكير", "عدم التجربة"), 0,
                "الإبداع هو التفكير في أفكار وحلول جديدة."),
            ArtsQuestion("ما الذي يساعد على تحسين التصميم؟",
                listOf("التجربة والمراجعة", "التسرع دائماً", "تجاهل التفاصيل", "عدم التعلم"), 0,
                "التجربة والمراجعة تساعدان على تطوير العمل."),
            ArtsQuestion("هل يمكن تحويل فكرة بسيطة إلى مشروع فني؟",
                listOf("نعم", "لا أبداً", "فقط للكبار", "فقط للرسامين المحترفين"), 0,
                "كل مشروع فني كبير قد يبدأ بفكرة بسيطة.")
        )
    ),
    ArtsLesson(
        "الفن والبيئة",
        "يمكننا التعبير عن حب الطبيعة بالفن، واستخدام خامات معاد تدويرها لصنع أعمال جميلة مع المحافظة على البيئة.",
        listOf(
            ArtsQuestion("كيف نصنع فناً صديقاً للبيئة؟",
                listOf("إعادة استخدام مواد آمنة", "رمي المواد في النهر", "إهدار الورق", "قطع الأشجار"), 0,
                "إعادة استخدام الورق والكرتون بطريقة آمنة تقلل النفايات."),
            ArtsQuestion("ماذا يمكن أن نمثل في لوحة عن الطبيعة؟",
                listOf("الأشجار والأنهار والحيوانات", "القمامة فقط", "الأسلاك المكشوفة", "الدخان فقط"), 0,
                "يمكن للفن أن يعبر عن جمال الطبيعة وأهمية حمايتها."),
            ArtsQuestion("ما أفضل طريقة للتعبير عن فكرة فنية؟",
                listOf("اختيار ألوان وأشكال مناسبة", "منع كل الألوان", "نسخ عمل دون فهم", "إخفاء الفكرة"), 0,
                "اختيار العناصر المناسبة يساعد على إيصال الفكرة."),
            ArtsQuestion("هل نحافظ على أدوات الفن؟",
                listOf("نعم وننظفها بعد الاستخدام", "نرميها دائماً", "نكسرها", "نتركها في الطريق"), 0,
                "المحافظة على الأدوات تجعلها صالحة للاستخدام مرة أخرى.")
        )
    )
)

@Composable
fun ArtsLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {
    var selectedLesson by remember { mutableIntStateOf(-1) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var totalStars by remember { mutableIntStateOf(0) }

    val lesson = if (selectedLesson >= 0) artsLessons[selectedLesson] else null

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🎨 الفنون والإبداع", fontSize = 27.sp)
        Spacer(Modifier.height(8.dp))
        Text("أطلق خيالك وتعلم كيف تصنع أشياء جميلة!", fontSize = 15.sp)

        Spacer(Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("⭐ نجومي: $totalStars", fontSize = 20.sp)
                Text("📚 عدد الدروس: ${artsLessons.size}")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (lesson == null) {
            artsLessons.forEachIndexed { index, item ->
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
                            listOf("🌈", "🔺", "🖍️", "✂️", "💡", "🌳")[index],
                            fontSize = 28.sp
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.title, fontSize = 18.sp)
                            Text("${item.questions.size} أسئلة تعليمية")
                        }
                        Text("ابدأ ←", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        } else {
            Text(lesson.title, fontSize = 23.sp)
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
                Text(question.question, fontSize = 20.sp)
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
                    Text("العودة إلى دروس الفنون")
                }
            }
        }
    }
}
