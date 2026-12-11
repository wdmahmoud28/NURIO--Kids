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

data class LifeQuestion(
    val question: String,
    val options: List<String>,
    val answer: Int,
    val explanation: String
)

data class LifeLesson(
    val title: String,
    val description: String,
    val questions: List<LifeQuestion>
)

private val lifeLessons = listOf(
    LifeLesson(
        "النظافة الشخصية",
        "النظافة تحافظ على صحة الجسم. نغسل أيدينا بالماء والصابون، وننظف أسناننا، ونستحم بانتظام، ونحافظ على نظافة ملابسنا.",
        listOf(
            LifeQuestion("متى يجب غسل اليدين؟",
                listOf("قبل الأكل وبعد استخدام الحمام", "مرة في الشهر", "بعد النوم فقط", "لا نحتاج لغسلهما"), 0,
                "غسل اليدين بالماء والصابون يقلل انتقال الجراثيم."),
            LifeQuestion("كم مرة يُنصح بتنظيف الأسنان؟",
                listOf("مرتين يومياً", "مرة في الأسبوع", "مرة في الشهر", "لا ننظفها"), 0,
                "تنظيف الأسنان مرتين يومياً بمعجون يحتوي على الفلورايد يساعد على حمايتها."),
            LifeQuestion("ماذا نستخدم لغسل اليدين؟",
                listOf("الماء والصابون", "التراب", "الزيت فقط", "العطر"), 0,
                "الماء والصابون يساعدان على إزالة الأوساخ والجراثيم."),
            LifeQuestion("لماذا نرتدي ملابس نظيفة؟",
                listOf("للمحافظة على النظافة والصحة", "لزيادة الأوساخ", "لإخفاء اليدين", "لا يوجد سبب"), 0,
                "الملابس النظيفة تساعد على النظافة والراحة.")
        )
    ),
    LifeLesson(
        "الغذاء الصحي",
        "الغذاء الصحي المتنوع يساعد الجسم على النمو ويمنحه الطاقة. نحتاج إلى الخضروات والفواكه والحبوب والبروتينات والماء.",
        listOf(
            LifeQuestion("أي طعام غني بالفيتامينات؟",
                listOf("الفواكه والخضروات", "الحلوى فقط", "المشروبات الغازية", "الحلوى الملونة"), 0,
                "الفواكه والخضروات تمد الجسم بفيتامينات ومعادن مهمة."),
            LifeQuestion("ماذا نشرب بانتظام؟",
                listOf("الماء", "المشروبات الغازية فقط", "الزيت", "الحبر"), 0,
                "الماء ضروري لعمل الجسم بصورة سليمة."),
            LifeQuestion("أي وجبة تساعد على بداية اليوم؟",
                listOf("وجبة إفطار متوازنة", "الحلوى فقط", "عدم تناول الطعام", "المشروبات الغازية"), 0,
                "الإفطار المتوازن يساعد على توفير الطاقة والتركيز."),
            LifeQuestion("لماذا نأكل غذاءً متنوعاً؟",
                listOf("للحصول على عناصر غذائية مختلفة", "لزيادة الملل", "لمنع النمو", "لا فائدة منه"), 0,
                "كل مجموعة غذائية توفر عناصر يحتاجها الجسم.")
        )
    ),
    LifeLesson(
        "النشاط والنوم",
        "الحركة واللعب والنوم الكافي تساعد على صحة الجسم والعقل. يحتاج الطفل إلى وقت للراحة والنشاط والتعلم.",
        listOf(
            LifeQuestion("ما فائدة الرياضة؟",
                listOf("تقوية الجسم", "إضعاف الجسم دائماً", "منع الحركة", "إضاعة الماء"), 0,
                "النشاط البدني المنتظم يدعم صحة العضلات والقلب."),
            LifeQuestion("لماذا نحتاج إلى النوم؟",
                listOf("لراحة الجسم والدماغ", "لمنع التعلم", "لزيادة التعب", "لا نحتاج إليه"), 0,
                "النوم يساعد الجسم والدماغ على الراحة والنمو."),
            LifeQuestion("ماذا نفعل بعد الجلوس طويلاً؟",
                listOf("نقف ونتحرك قليلاً", "نستمر بلا حركة", "نغلق أعيننا طوال اليوم", "نمنع شرب الماء"), 0,
                "أخذ فترات حركة قصيرة مفيد للجسم."),
            LifeQuestion("ما النشاط المفيد في وقت الفراغ؟",
                listOf("اللعب والحركة والقراءة", "الجلوس طوال اليوم", "إهمال النوم", "عدم الحركة"), 0,
                "تنويع الأنشطة يساعد على التعلم والصحة.")
        )
    ),
    LifeLesson(
        "السلامة في المنزل والطريق",
        "نتعلم قواعد السلامة لتجنب الحوادث. لا نلمس الكهرباء أو النار، ونعبر الطريق مع شخص بالغ وفي المكان المخصص.",
        listOf(
            LifeQuestion("ماذا نفعل عند عبور الطريق؟",
                listOf("نعبر مع شخص بالغ ومن ممر المشاة", "نركض بين السيارات", "نلعب في الطريق", "نغمض أعيننا"), 0,
                "عبور الطريق مع شخص بالغ واستخدام ممر المشاة أكثر أماناً."),
            LifeQuestion("هل نلمس الأسلاك الكهربائية المكشوفة؟",
                listOf("لا، ونخبر شخصاً بالغاً", "نعم بأيدٍ مبللة", "نلعب بها", "نشدها"), 0,
                "الأسلاك المكشوفة خطيرة وقد تسبب صعقاً كهربائياً."),
            LifeQuestion("ماذا نفعل إذا شممنا رائحة غاز؟",
                listOf("نبتعد ونخبر شخصاً بالغاً فوراً", "نشعل عود ثقاب", "نشغل مفتاح الكهرباء", "نتجاهل الأمر"), 0,
                "ابتعد عن المكان وأخبر شخصاً بالغاً، ولا تشعل ناراً أو تشغل مفاتيح كهربائية."),
            LifeQuestion("أين نلعب بأمان؟",
                listOf("في مكان مخصص وآمن", "وسط الشارع", "قرب النار", "على سطح مرتفع دون حماية"), 0,
                "اختر مكاناً مناسباً للعب بعيداً عن مصادر الخطر.")
        )
    ),
    LifeLesson(
        "الإسعافات الأولية البسيطة",
        "الإسعافات الأولية مساعدة أولية للمصاب حتى تصل المساعدة المناسبة. يجب إخبار شخص بالغ وعدم تجربة علاج خطير وحدنا.",
        listOf(
            LifeQuestion("ماذا تفعل عند رؤية شخص مصاب؟",
                listOf("أخبر شخصاً بالغاً فوراً", "أخفي الإصابة", "أعطيه دواءً من نفسي", "أتركه وحده"), 0,
                "اطلب مساعدة شخص بالغ موثوق فوراً."),
            LifeQuestion("إذا كان هناك نزيف بسيط، ماذا تفعل؟",
                listOf("أطلب مساعدة بالغ ويضغط على الجرح بقطعة نظيفة", "أضع التراب", "ألمس الدم بلا حماية", "أتجاهل الجرح"), 0,
                "يجب أن يساعد شخص بالغ في الضغط على الجرح بقطعة نظيفة."),
            LifeQuestion("ما رقم الطوارئ الذي نستخدمه؟",
                listOf("رقم الطوارئ المحلي", "رقم عشوائي", "رقم صديق فقط", "لا نطلب المساعدة"), 0,
                "تعرف مع أسرتك على أرقام الطوارئ الصحيحة في منطقتك."),
            LifeQuestion("هل نعطي المصاب دواءً دون إذن بالغ أو مختص؟",
                listOf("لا", "نعم دائماً", "نجرب أي دواء", "نخلط الأدوية"), 0,
                "لا تستخدم الأدوية أو العلاجات دون إشراف بالغ مختص.")
        )
    ),
    LifeLesson(
        "إدارة الوقت والتعاون",
        "تنظيم الوقت يساعدنا على الدراسة واللعب والراحة. التعاون يعني أن نعمل مع الآخرين ونحترم أفكارهم.",
        listOf(
            LifeQuestion("لماذا نضع جدولاً يومياً؟",
                listOf("لتنظيم الوقت", "لنسيان المهام", "لمنع اللعب", "لزيادة الفوضى"), 0,
                "الجدول يساعدنا على توزيع الوقت بين الواجبات والراحة."),
            LifeQuestion("ماذا يعني التعاون؟",
                listOf("مساعدة الآخرين والعمل معهم", "رفض المساعدة", "إزعاج الزملاء", "العمل ضد الجميع"), 0,
                "التعاون يعني مشاركة الجهد لتحقيق هدف مشترك."),
            LifeQuestion("إذا اختلفت مع صديقك، ماذا تفعل؟",
                listOf("أتحدث معه بهدوء واحترام", "أصرخ عليه", "أضربه", "أهينه"), 0,
                "الحوار الهادئ يساعد على حل الخلافات."),
            LifeQuestion("ما أفضل طريقة لإنجاز الواجب؟",
                listOf("أخصص له وقتاً مناسباً", "أؤجله دائماً", "أنسخه دون فهم", "أهمله"), 0,
                "تخصيص وقت للواجب يساعد على إنجازه وفهمه.")
        )
    )
)

@Composable
fun LifeSkillsScreen(
    onLessonCompleted: () -> Unit = {}
) {
    var selectedLesson by remember { mutableIntStateOf(-1) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var totalStars by remember { mutableIntStateOf(0) }

    val lesson = if (selectedLesson >= 0) lifeLessons[selectedLesson] else null

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🌱 المهارات الحياتية والصحة", fontSize = 25.sp)
        Spacer(Modifier.height(8.dp))
        Text("تعلم كيف تعتني بنفسك وتعيش حياة صحية وآمنة!", fontSize = 15.sp)

        Spacer(Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("⭐ نجومي: $totalStars", fontSize = 20.sp)
                Text("📚 عدد الدروس: ${lifeLessons.size}")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (lesson == null) {
            lifeLessons.forEachIndexed { index, item ->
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
                            listOf("🧼", "🥗", "⚽", "🚦", "🩹", "⏰")[index],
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
                    Text("العودة إلى المهارات الحياتية")
                }
            }
        }
    }
}
