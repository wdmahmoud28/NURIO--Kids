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

data class ValuesQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String
)

data class ValuesLesson(
    val title: String,
    val description: String,
    val questions: List<ValuesQuestion>
)

private val valuesLessons = listOf(
    ValuesLesson(
        "الصدق",
        "الصدق هو أن نقول الحقيقة دائماً، ولا نخدع الآخرين. الشخص الصادق يحبه الناس ويثقون به.",
        listOf(
            ValuesQuestion("وجدت قلماً ليس ملكك، ماذا تفعل؟",
                listOf("آخذه دون إذن", "أعيده لصاحبه", "أخفيه"),
                1, "إعادة الأشياء لأصحابها من الصدق."),
            ValuesQuestion("إذا كسرت شيئاً بالخطأ، ماذا تقول؟",
                listOf("أقول الحقيقة", "أكذب", "ألوم شخصاً آخر"),
                0, "الاعتراف بالحقيقة شجاعة وصدق."),
            ValuesQuestion("ماذا يحب الناس في الشخص الصادق؟",
                listOf("الكذب", "الثقة", "الخداع"),
                1, "الصدق يجعل الناس يثقون بنا."),
            ValuesQuestion("هل يجوز أن نكذب لنتهرب من الخطأ؟",
                listOf("نعم", "لا", "دائماً"),
                1, "يجب أن نتحمل مسؤولية أخطائنا.")
        )
    ),
    ValuesLesson(
        "الأمانة",
        "الأمانة هي المحافظة على الأشياء التي يأتمننا عليها الآخرون، وإرجاع الحقوق إلى أصحابها.",
        listOf(
            ValuesQuestion("أعطاك صديقك كتاباً، كيف تتعامل معه؟",
                listOf("أحافظ عليه", "أمزقه", "أبيعه"),
                0, "الأمانة تعني المحافظة على ممتلكات الآخرين."),
            ValuesQuestion("وجدت محفظة في المدرسة، ماذا تفعل؟",
                listOf("أحتفظ بها", "أسلمها للمعلم", "أرميها"),
                1, "نسلم الأشياء المفقودة إلى المسؤول."),
            ValuesQuestion("الأمانة تعني:",
                listOf("الخيانة", "حفظ الحقوق", "الإهمال"),
                1, "الأمانة هي حفظ الحقوق وأداء الواجب."),
            ValuesQuestion("هل نحافظ على أسرار الآخرين؟",
                listOf("نعم، ما لم يكن فيها ضرر أو خطر", "لا", "نسخر منها"),
                0, "نحترم خصوصية الآخرين، ونخبر شخصاً بالغاً موثوقاً إذا كان هناك خطر.")
        )
    ),
    ValuesLesson(
        "الاحترام",
        "الاحترام هو التعامل بلطف وتقدير مع الوالدين والمعلمين والأصدقاء وجميع الناس.",
        listOf(
            ValuesQuestion("كيف تتحدث مع معلمك؟",
                listOf("بأدب", "بصراخ", "بسخرية"),
                0, "نتحدث مع الجميع بأدب واحترام."),
            ValuesQuestion("عندما يتحدث شخص، ماذا تفعل؟",
                listOf("أقاطعه", "أستمع إليه", "أضحك عليه"),
                1, "الاستماع من علامات الاحترام."),
            ValuesQuestion("إذا اختلفت مع صديقك، ماذا تفعل؟",
                listOf("أشتمه", "أناقشه بهدوء", "أضربه"),
                1, "نحل الخلاف بالحوار الهادئ."),
            ValuesQuestion("هل نحترم من يختلف عنا؟",
                listOf("نعم", "لا", "نسخر منه"),
                0, "كل إنسان يستحق الاحترام.")
        )
    ),
    ValuesLesson(
        "التعاون",
        "التعاون هو أن نساعد بعضنا لتحقيق هدف مشترك، مثل ترتيب الفصل والعمل الجماعي.",
        listOf(
            ValuesQuestion("طلب منك زميلك المساعدة في ترتيب الفصل، ماذا تفعل؟",
                listOf("أساعده", "أرفض دائماً", "أزيد الفوضى"),
                0, "التعاون يجعل العمل أسهل وأسرع."),
            ValuesQuestion("ما نتيجة التعاون؟",
                listOf("النجاح", "المشاكل دائماً", "الكسل"),
                0, "بالتعاون نحقق أهدافاً مشتركة."),
            ValuesQuestion("في العمل الجماعي يجب أن:",
                listOf("نعمل معاً", "يتوقف الجميع", "نتشاجر"),
                0, "كل فرد يساهم في نجاح الفريق."),
            ValuesQuestion("هل نساعد من يحتاج إلى المساعدة؟",
                listOf("نعم", "لا", "نسخر منه"),
                0, "مساعدة الآخرين سلوك جميل.")
        )
    ),
    ValuesLesson(
        "التسامح",
        "التسامح هو العفو عن الآخرين عندما يخطئون، مع الحفاظ على حقنا في طلب المساعدة إذا تكرر الأذى.",
        listOf(
            ValuesQuestion("اعتذر صديقك عن خطئه، ماذا تفعل؟",
                listOf("أقبل اعتذاره", "أهينه", "أنتقم منه"),
                0, "قبول الاعتذار يساعد على المحبة."),
            ValuesQuestion("إذا اختلفت مع أحد، ماذا تختار؟",
                listOf("الحوار", "العنف", "الشتائم"),
                0, "الحوار يساعدنا على حل الخلافات."),
            ValuesQuestion("التسامح يعني:",
                listOf("الانتقام", "العفو والرفق", "الإيذاء"),
                1, "التسامح خلق جميل."),
            ValuesQuestion("إذا تعرضت للأذى، ماذا تفعل؟",
                listOf("أخبر شخصاً بالغاً موثوقاً", "أرد الأذى", "أصمت دائماً"),
                0, "طلب المساعدة عند الأذى تصرف صحيح.")
        )
    ),
    ValuesLesson(
        "المسؤولية",
        "المسؤولية هي أن نقوم بواجباتنا ونتحمل نتائج أفعالنا، مثل أداء الواجب المدرسي والمحافظة على أغراضنا.",
        listOf(
            ValuesQuestion("من المسؤول عن واجبك المدرسي؟",
                listOf("أنا", "صديقي", "شخص غريب"),
                0, "كل طفل مسؤول عن واجباته."),
            ValuesQuestion("إذا أخطأت، ماذا تفعل؟",
                listOf("أعترف وأحاول الإصلاح", "أهرب", "ألوم الآخرين"),
                0, "المسؤول يتحمل نتيجة أفعاله."),
            ValuesQuestion("كيف تحافظ على وقتك؟",
                listOf("أنظم يومي", "أهمل واجباتي", "أؤجل كل شيء"),
                0, "تنظيم الوقت من المسؤولية."),
            ValuesQuestion("المحافظة على الكتب المدرسية:",
                listOf("مسؤولية الجميع", "ليست مهمة", "مهمة الآخرين فقط"),
                0, "نحافظ على أدواتنا وأدوات المدرسة.")
        )
    ),
    ValuesLesson(
        "آداب الحوار",
        "الحوار الجيد يكون بالاستماع، واختيار الكلمات الطيبة، واحترام الرأي الآخر دون سخرية.",
        listOf(
            ValuesQuestion("عندما تريد المشاركة في الحديث:",
                listOf("أنتظر دوري", "أصرخ", "أقاطع الجميع"),
                0, "ننتظر دورنا في الحديث."),
            ValuesQuestion("إذا لم توافق شخصاً على رأيه:",
                listOf("أحترم رأيه", "أسخر منه", "أغضب وأشتم"),
                0, "يمكن أن نختلف مع احترام الآخرين."),
            ValuesQuestion("من آداب الحوار:",
                listOf("الاستماع", "الصراخ", "السخرية"),
                0, "الاستماع يساعد على فهم الآخرين."),
            ValuesQuestion("ما الكلمات المناسبة؟",
                listOf("من فضلك وشكراً", "اصمت", "ابتعد"),
                0, "الكلمات الطيبة تجعل الحوار أفضل.")
        )
    ),
    ValuesLesson(
        "بر الوالدين واحترام المعلم",
        "نحسن التعامل مع والدينا، ونساعدهما، ونحترم معلمينا ونستفيد من علمهم.",
        listOf(
            ValuesQuestion("كيف تساعد والديك؟",
                listOf("أساعدهما في الأمور المناسبة لعمري", "أزعجهما", "أرفض دائماً"),
                0, "مساعدة الوالدين من حسن الخلق."),
            ValuesQuestion("كيف تتعامل مع معلمك؟",
                listOf("أحترمه وأستمع إليه", "أسخر منه", "أقاطع شرحه"),
                0, "احترام المعلم يساعد على التعلم."),
            ValuesQuestion("إذا طلب منك والداك ترتيب غرفتك:",
                listOf("أرتبها", "أزيد الفوضى", "أتجاهلهما دائماً"),
                0, "نشارك في مسؤوليات البيت المناسبة لعمرنا."),
            ValuesQuestion("عندما تتعلم شيئاً جديداً من معلمك:",
                listOf("أشكره", "أهينه", "أتجاهله"),
                0, "نشكر من يعلمنا ويساعدنا.")
        )
    ),
    ValuesLesson(
        "المحافظة على الممتلكات العامة",
        "الممتلكات العامة مثل المدارس والحدائق والمكتبات ملك للجميع، لذلك نحافظ عليها نظيفة وسليمة.",
        listOf(
            ValuesQuestion("كيف تتعامل مع مقاعد المدرسة؟",
                listOf("أحافظ عليها", "أكتب عليها", "أكسرها"),
                0, "مقاعد المدرسة يستفيد منها الجميع."),
            ValuesQuestion("أين نضع النفايات؟",
                listOf("في سلة المهملات", "في الشارع", "في الحديقة"),
                0, "نحافظ على نظافة المكان."),
            ValuesQuestion("الحديقة العامة ملك:",
                listOf("للجميع", "لشخص واحد", "لا أحد"),
                0, "المرافق العامة يستفيد منها المجتمع."),
            ValuesQuestion("إذا رأيت صنبور ماء مفتوحاً دون حاجة:",
                listOf("أغلقه إذا كان ذلك آمناً", "أتركه", "أعبث به"),
                0, "نحافظ على الماء ومواردنا.")
        )
    ),
    ValuesLesson(
        "مساعدة الآخرين",
        "مساعدة الآخرين تكون بالكلمة الطيبة، والمشاركة، وتقديم العون المناسب دون تعريض أنفسنا للخطر.",
        listOf(
            ValuesQuestion("رأيت زميلاً حزيناً، ماذا تفعل؟",
                listOf("أواسيه", "أسخر منه", "أتجاهله دائماً"),
                0, "الكلمة الطيبة قد تسعد الآخرين."),
            ValuesQuestion("شخص كبير يحتاج إلى مساعدة بسيطة:",
                listOf("أساعده أو أطلب مساعدة بالغ", "أضحك عليه", "أؤذيه"),
                0, "نساعد الآخرين بطريقة آمنة."),
            ValuesQuestion("إذا رأيت شخصاً مصاباً:",
                listOf("أخبر شخصاً بالغاً فوراً", "أتركه دون إخبار أحد", "أجرب علاجاً لا أعرفه"),
                0, "يجب طلب مساعدة شخص بالغ عند الإصابة."),
            ValuesQuestion("من السلوك الجميل:",
                listOf("مشاركة الخير", "الأنانية", "الإيذاء"),
                0, "مساعدة الآخرين تنشر المحبة.")
        )
    )
)

@Composable
fun ValuesLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {
    var selectedLesson by remember { mutableStateOf<Int?>(null) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var completed by remember { mutableStateOf(false) }

    val lesson = selectedLesson?.let { valuesLessons[it] }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("🌟 القيم والأخلاق", fontSize = 26.sp)
        Text(
            "نتعلم كيف نكون أشخاصاً صادقين ومتعاونين ومحترمين.",
            fontSize = 16.sp
        )

        if (lesson == null) {
            Text("اختر درساً لتبدأ التعلم", fontSize = 19.sp)

            valuesLessons.forEachIndexed { index, item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        selectedLesson = index
                        questionIndex = 0
                        selectedAnswer = -1
                        score = 0
                        completed = false
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("⭐", fontSize = 22.sp)
                        Spacer(Modifier.width(12.dp))
                        Text(item.title, fontSize = 18.sp)
                    }
                }
            }
        } else {
            TextButton(onClick = {
                selectedLesson = null
                completed = false
            }) {
                Text("← جميع الدروس")
            }

            Text(lesson.title, fontSize = 23.sp)
            Text(lesson.description, fontSize = 17.sp)

            if (!completed) {
                val question = lesson.questions[questionIndex]

                LinearProgressIndicator(
                    progress = (questionIndex + 1).toFloat() /
                        lesson.questions.size,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    "السؤال ${questionIndex + 1} من ${lesson.questions.size}",
                    fontSize = 16.sp
                )
                Text(question.question, fontSize = 19.sp)

                question.options.forEachIndexed { index, option ->
                    val isSelected = selectedAnswer == index

                    OutlinedButton(
                        onClick = {
                            if (selectedAnswer == -1) {
                                selectedAnswer = index
                                if (index == question.correctAnswer) {
                                    score++
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = selectedAnswer == -1
                    ) {
                        Text(
                            option,
                            fontSize = 16.sp
                        )
                    }
                }

                if (selectedAnswer != -1) {
                    val correct = selectedAnswer == question.correctAnswer

                    Text(
                        if (correct) "✅ إجابة صحيحة!"
                        else "❌ الإجابة الصحيحة: ${question.options[question.correctAnswer]}",
                        fontSize = 17.sp,
                        color = if (correct)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.error
                    )

                    Text(question.explanation, fontSize = 15.sp)

                    Button(
                        onClick = {
                            if (questionIndex < lesson.questions.lastIndex) {
                                questionIndex++
                                selectedAnswer = -1
                            } else {
                                completed = true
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
                Text("🎉 أحسنت! أكملت الدرس", fontSize = 23.sp)
                Text("نتيجتك: $score من ${lesson.questions.size}", fontSize = 19.sp)
                Text("⭐ حصلت على ${score} إجابات صحيحة")

                Button(
                    onClick = {
                        selectedLesson = null
                        completed = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("العودة للدروس")
                }
            }
        }
    }
}
