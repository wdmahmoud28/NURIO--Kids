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

data class ComputerQuestion(
    val question: String,
    val options: List<String>,
    val answer: Int,
    val explanation: String
)

data class ComputerLesson(
    val title: String,
    val description: String,
    val questions: List<ComputerQuestion>
)

private val computerLessons = listOf(
    ComputerLesson(
        "مكونات الحاسوب",
        "الحاسوب جهاز إلكتروني يستقبل البيانات ويعالجها ويخرج النتائج. يتكون من أجزاء مادية وبرامج.",
        listOf(
            ComputerQuestion("ما الجزء الذي يعالج البيانات؟",
                listOf("المعالج CPU", "الشاشة", "الفأرة", "السماعة"), 0,
                "المعالج ينفذ التعليمات ويعالج البيانات."),
            ComputerQuestion("ما وظيفة الشاشة؟",
                listOf("إدخال الصوت", "عرض المعلومات", "طباعة الأوراق", "تخزين الملفات"), 1,
                "الشاشة تعرض النصوص والصور والفيديو."),
            ComputerQuestion("ما الأداة المستخدمة لتحريك المؤشر؟",
                listOf("الطابعة", "الفأرة", "السماعة", "الشاحن"), 1,
                "الفأرة تساعد على تحريك المؤشر واختيار العناصر."),
            ComputerQuestion("أي جهاز يستخدم لإدخال النصوص؟",
                listOf("الشاشة", "لوحة المفاتيح", "السماعة", "الطابعة"), 1,
                "لوحة المفاتيح تستخدم لكتابة الحروف والأرقام.")
        )
    ),
    ComputerLesson(
        "البرامج وأنظمة التشغيل",
        "البرامج هي تعليمات تجعل الحاسوب ينفذ مهاماً. نظام التشغيل يدير الجهاز ويساعد على تشغيل التطبيقات.",
        listOf(
            ComputerQuestion("ما نظام التشغيل؟",
                listOf("برنامج يدير الجهاز", "قطعة من الشاشة", "سلك كهربائي", "نوع من الورق"), 0,
                "نظام التشغيل يدير موارد الجهاز والتطبيقات."),
            ComputerQuestion("أي مما يلي نظام تشغيل؟",
                listOf("Windows", "لوحة المفاتيح", "الفأرة", "الشاشة"), 0,
                "Windows نظام تشغيل للحواسيب."),
            ComputerQuestion("ما التطبيق؟",
                listOf("برنامج يؤدي مهمة", "مسمار", "كابل", "بطارية فقط"), 0,
                "التطبيق برنامج يساعد المستخدم على أداء مهمة."),
            ComputerQuestion("لماذا نحدّث البرامج؟",
                listOf("لإصلاح الأخطاء وتحسين الأمان", "لإتلاف الجهاز", "لمسح الكهرباء", "لتغيير لون الحاسوب فقط"), 0,
                "التحديثات قد تصلح الأخطاء وتحسن الحماية والأداء.")
        )
    ),
    ComputerLesson(
        "الإنترنت",
        "الإنترنت شبكة عالمية تربط الأجهزة وتسمح بتبادل المعلومات والتواصل والتعلم.",
        listOf(
            ComputerQuestion("ما الإنترنت؟",
                listOf("شبكة تربط الأجهزة", "نوع من الطعام", "جهاز طباعة", "لعبة واحدة"), 0,
                "الإنترنت شبكة عالمية من الأجهزة والشبكات."),
            ComputerQuestion("ماذا نستخدم لفتح المواقع؟",
                listOf("متصفح الإنترنت", "الآلة الحاسبة فقط", "المكبر الصوتي", "الطابعة"), 0,
                "المتصفح مثل Chrome يساعد على زيارة المواقع."),
            ComputerQuestion("ماذا يعني تنزيل ملف؟",
                listOf("نقل ملف إلى جهازك", "إطفاء الجهاز", "حذف الشاشة", "رفع الصوت"), 0,
                "التنزيل يعني الحصول على ملف من الإنترنت إلى جهازك."),
            ComputerQuestion("ما فائدة محرك البحث؟",
                listOf("العثور على المعلومات", "تنظيف الشاشة", "شحن الهاتف", "طباعة الصور فقط"), 0,
                "محرك البحث يساعدنا على العثور على صفحات ومعلومات.")
        )
    ),
    ComputerLesson(
        "السلامة الرقمية",
        "السلامة الرقمية تعني حماية نفسك ومعلوماتك عند استخدام الأجهزة والإنترنت. لا تشارك كلمات المرور أو بياناتك الخاصة.",
        listOf(
            ComputerQuestion("هل نشارك كلمة المرور مع الغرباء؟",
                listOf("نعم دائماً", "لا", "ننشرها للجميع", "نكتبها في التعليقات"), 1,
                "كلمة المرور سرية ولا ينبغي مشاركتها مع الغرباء."),
            ComputerQuestion("ماذا تفعل إذا أزعجك شخص عبر الإنترنت؟",
                listOf("أخبر شخصاً بالغاً موثوقاً", "أرسل معلوماتك له", "أقابله وحدي", "أتجاهل الخطر دائماً"), 0,
                "أخبر والديك أو شخصاً بالغاً موثوقاً واطلب المساعدة."),
            ComputerQuestion("هل نفتح رابطاً مجهولاً؟",
                listOf("نعم دون تفكير", "لا، نتحقق أولاً", "نرسله للجميع", "ندخل كلمة المرور"), 1,
                "قد تحتوي الروابط المجهولة على خداع أو ملفات ضارة."),
            ComputerQuestion("أي كلمة مرور أقوى؟",
                listOf("123456", "اسمك فقط", "مزيج طويل وفريد", "password"), 2,
                "استخدم كلمة مرور طويلة وفريدة بمساعدة ولي أمرك.")
        )
    ),
    ComputerLesson(
        "التفكير المنطقي والخوارزميات",
        "الخوارزمية مجموعة خطوات مرتبة لحل مشكلة. التفكير المنطقي يساعدنا على تقسيم المشكلة إلى خطوات واضحة.",
        listOf(
            ComputerQuestion("ما الخوارزمية؟",
                listOf("خطوات مرتبة لحل مشكلة", "صورة فقط", "صوت", "قطعة إلكترونية"), 0,
                "الخوارزمية تحدد خطوات تنفيذ مهمة أو حل مشكلة."),
            ComputerQuestion("إذا أردنا إعداد كوب ماء، ماذا نفعل أولاً؟",
                listOf("نحضر الكوب", "نشرب قبل التحضير", "نغلق المطبخ", "نرمي الكوب"), 0,
                "نرتب خطوات العمل بداية من تجهيز الأدوات."),
            ComputerQuestion("ماذا يعني التكرار في البرمجة؟",
                listOf("تنفيذ خطوة عدة مرات", "حذف البرنامج", "إطفاء الجهاز", "تغيير الشاشة"), 0,
                "التكرار يسمح بتنفيذ مجموعة تعليمات أكثر من مرة."),
            ComputerQuestion("ما فائدة تقسيم المشكلة؟",
                listOf("تسهيل حلها", "جعلها أصعب دائماً", "إخفاؤها", "منع التعلم"), 0,
                "تقسيم المشكلة إلى أجزاء صغيرة يجعل حلها أسهل.")
        )
    ),
    ComputerLesson(
        "مقدمة في البرمجة",
        "البرمجة هي كتابة تعليمات للحاسوب. يمكن استخدام الأوامر والمتغيرات والشروط والتكرار لبناء البرامج والألعاب.",
        listOf(
            ComputerQuestion("ما البرمجة؟",
                listOf("كتابة تعليمات للحاسوب", "الرسم بالقلم فقط", "تشغيل التلفاز", "تنظيف لوحة المفاتيح"), 0,
                "البرمجة تعطي الحاسوب تعليمات لتنفيذ مهام."),
            ComputerQuestion("ما المتغير؟",
                listOf("مكان لتخزين قيمة", "نوع من الشاشة", "سلك كهربائي", "زر الصوت"), 0,
                "المتغير يحتفظ بقيمة يمكن للبرنامج استخدامها."),
            ComputerQuestion("ماذا يفعل الشرط في البرنامج؟",
                listOf("يختار ما ينفذ حسب حالة معينة", "يطبع الورق دائماً", "يشحن الهاتف", "يحذف كل الملفات"), 0,
                "الشرط يسمح للبرنامج باتخاذ قرار حسب نتيجة الاختبار."),
            ComputerQuestion("أي لغة تستخدم في تعلم البرمجة؟",
                listOf("Python", "لغة الإشارات فقط", "لغة الطابعة", "لا توجد لغات"), 0,
                "Python لغة برمجة مناسبة للتعلم وبناء البرامج.")
        )
    )
)

@Composable
fun ComputerLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {
    var selectedLesson by remember { mutableIntStateOf(-1) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var totalStars by remember { mutableIntStateOf(0) }

    val lesson = if (selectedLesson >= 0) computerLessons[selectedLesson] else null

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("💻 الحاسوب والتكنولوجيا", fontSize = 26.sp)
        Spacer(Modifier.height(8.dp))
        Text("تعلم التقنية واكتشف عالم البرمجة!", fontSize = 16.sp)

        Spacer(Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("⭐ نجومي: $totalStars", fontSize = 20.sp)
                Text("📚 عدد الدروس: ${computerLessons.size}")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (lesson == null) {
            computerLessons.forEachIndexed { index, item ->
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
                            listOf("🖥️", "⚙️", "🌐", "🔐", "🧠", "👨‍💻")[index],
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
                    Text("العودة إلى دروس الحاسوب")
                }
            }
        }
    }
}
