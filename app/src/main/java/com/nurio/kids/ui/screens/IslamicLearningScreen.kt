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

data class IslamicQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String
)

data class IslamicLesson(
    val title: String,
    val description: String,
    val questions: List<IslamicQuestion>
)

private val islamicLessons = listOf(
    IslamicLesson(
        "أركان الإسلام",
        "أركان الإسلام خمسة: الشهادتان، وإقامة الصلاة، وإيتاء الزكاة، وصوم رمضان، وحج البيت لمن استطاع إليه سبيلاً.",
        listOf(
            IslamicQuestion("كم عدد أركان الإسلام؟",
                listOf("ثلاثة", "خمسة", "سبعة"), 1,
                "أركان الإسلام خمسة."),
            IslamicQuestion("ما الركن الأول من أركان الإسلام؟",
                listOf("الصلاة", "الشهادتان", "الصيام"), 1,
                "الشهادتان هما الركن الأول."),
            IslamicQuestion("في أي شهر يصوم المسلمون؟",
                listOf("رمضان", "شوال", "محرم"), 0,
                "يصوم المسلمون شهر رمضان."),
            IslamicQuestion("أين يحج المسلمون؟",
                listOf("المدينة فقط", "مكة المكرمة", "القدس"), 1,
                "الحج إلى بيت الله الحرام في مكة.")
        )
    ),
    IslamicLesson(
        "أركان الإيمان",
        "أركان الإيمان ستة: الإيمان بالله، وملائكته، وكتبه، ورسله، واليوم الآخر، والقدر خيره وشره.",
        listOf(
            IslamicQuestion("كم عدد أركان الإيمان؟",
                listOf("خمسة", "ستة", "أربعة"), 1,
                "أركان الإيمان ستة."),
            IslamicQuestion("بمن نؤمن من الملائكة؟",
                listOf("بجميع ملائكة الله", "ببعض البشر", "بالحيوانات"), 0,
                "نؤمن بملائكة الله جميعاً."),
            IslamicQuestion("من خاتم الأنبياء والمرسلين؟",
                listOf("موسى عليه السلام", "عيسى عليه السلام", "محمد ﷺ"), 2,
                "محمد ﷺ خاتم الأنبياء والمرسلين."),
            IslamicQuestion("ما اليوم الآخر؟",
                listOf("يوم العيد", "يوم القيامة", "يوم الجمعة"), 1,
                "اليوم الآخر هو يوم القيامة والحساب.")
        )
    ),
    IslamicLesson(
        "القرآن الكريم",
        "القرآن الكريم كتاب الله تعالى، أنزله على النبي محمد ﷺ بواسطة جبريل عليه السلام، وهو هداية للمسلمين.",
        listOf(
            IslamicQuestion("على من نزل القرآن الكريم؟",
                listOf("النبي محمد ﷺ", "النبي موسى", "النبي نوح"), 0,
                "أنزل الله القرآن على النبي محمد ﷺ."),
            IslamicQuestion("من المَلَك الذي نزل بالوحي؟",
                listOf("ميكائيل", "جبريل", "إسرافيل"), 1,
                "جبريل عليه السلام هو المَلَك الذي نزل بالوحي."),
            IslamicQuestion("ما أول سورة في المصحف؟",
                listOf("البقرة", "الفاتحة", "الإخلاص"), 1,
                "سورة الفاتحة هي أول سورة في المصحف."),
            IslamicQuestion("كيف نتعامل مع القرآن؟",
                listOf("نحترمه ونتعلمه", "نرميه", "نهمله"), 0,
                "نحترم القرآن ونتلوه ونتعلم معانيه.")
        )
    ),
    IslamicLesson(
        "الطهارة والوضوء",
        "الطهارة هي النظافة، والوضوء عبادة نتطهر بها للصلاة، وله خطوات معروفة نتعلمها ونطبقها.",
        listOf(
            IslamicQuestion("لماذا نتوضأ؟",
                listOf("للاستعداد للصلاة", "للعب فقط", "للنوم"), 0,
                "الوضوء طهارة واستعداد للصلاة."),
            IslamicQuestion("بماذا نبدأ الوضوء؟",
                listOf("بغسل الوجه", "بالنية والتسمية", "بغسل القدمين"), 1,
                "نبدأ بالنية والتسمية، ثم نغسل الكفين."),
            IslamicQuestion("كم مرة نغسل الوجه في الوضوء؟",
                listOf("مرة واحدة فقط واجبة", "ثلاث مرات واجبة", "خمس مرات"), 0,
                "غسل الوجه مرة واحدة فرض، ويجوز تكراره ثلاثاً."),
            IslamicQuestion("ماذا نفعل بعد الوضوء؟",
                listOf("نحافظ على طهارتنا", "نعبث بالماء", "نتعمد إفساده"), 0,
                "نحافظ على الوضوء والطهارة.")
        )
    ),
    IslamicLesson(
        "الصلاة",
        "الصلاة عبادة عظيمة، وهي الركن الثاني من أركان الإسلام. يصلي المسلم خمس صلوات في اليوم والليلة.",
        listOf(
            IslamicQuestion("كم صلاة مفروضة في اليوم والليلة؟",
                listOf("ثلاث", "خمس", "سبع"), 1,
                "الصلوات المفروضة خمس."),
            IslamicQuestion("ما أول صلاة في اليوم؟",
                listOf("الفجر", "الظهر", "العشاء"), 0,
                "صلاة الفجر هي أول الصلوات في اليوم."),
            IslamicQuestion("إلى أي جهة يتجه المسلم في الصلاة؟",
                listOf("الشمال دائماً", "القبلة", "الشرق دائماً"), 1,
                "يتجه المسلم إلى الكعبة المشرفة."),
            IslamicQuestion("ماذا نقول في بداية الصلاة؟",
                listOf("الله أكبر", "الحمد لله فقط", "السلام عليكم"), 0,
                "تبدأ الصلاة بتكبيرة الإحرام: الله أكبر.")
        )
    ),
    IslamicLesson(
        "الأنبياء والرسل",
        "أرسل الله الأنبياء والرسل لهداية الناس إلى عبادة الله وحده، وتعليمهم الخير والحق.",
        listOf(
            IslamicQuestion("من أول الأنبياء؟",
                listOf("آدم عليه السلام", "إبراهيم عليه السلام", "موسى عليه السلام"), 0,
                "آدم عليه السلام أول الأنبياء."),
            IslamicQuestion("من النبي الذي بنى السفينة؟",
                listOf("يوسف", "نوح", "يونس"), 1,
                "النبي نوح عليه السلام بنى السفينة بأمر الله."),
            IslamicQuestion("من النبي الذي ابتلعه الحوت؟",
                listOf("يونس عليه السلام", "موسى عليه السلام", "داود عليه السلام"), 0,
                "يونس عليه السلام التقمه الحوت ثم نجاه الله."),
            IslamicQuestion("من النبي الذي كلمه الله؟",
                listOf("موسى عليه السلام", "إسماعيل عليه السلام", "لوط عليه السلام"), 0,
                "كلم الله موسى عليه السلام.")
        )
    ),
    IslamicLesson(
        "السيرة النبوية",
        "نتعلم من سيرة النبي محمد ﷺ الرحمة والصبر والصدق والأمانة وحسن التعامل مع الناس.",
        listOf(
            IslamicQuestion("أين ولد النبي محمد ﷺ؟",
                listOf("مكة المكرمة", "المدينة المنورة", "الطائف"), 0,
                "ولد النبي ﷺ في مكة المكرمة."),
            IslamicQuestion("بماذا كان يُلقب النبي قبل البعثة؟",
                listOf("الصادق الأمين", "القوي فقط", "الشاعر"), 0,
                "كان معروفاً بالصادق الأمين."),
            IslamicQuestion("إلى أين هاجر النبي ﷺ؟",
                listOf("مصر", "المدينة المنورة", "اليمن"), 1,
                "هاجر النبي ﷺ من مكة إلى المدينة."),
            IslamicQuestion("ما الخلق الذي نتعلمه من النبي ﷺ؟",
                listOf("الرحمة", "الظلم", "الكذب"), 0,
                "كان النبي ﷺ رحيماً وصادقاً وحسن الخلق.")
        )
    ),
    IslamicLesson(
        "الأذكار والدعاء",
        "الذكر هو تذكر الله بالكلمات الطيبة، والدعاء هو سؤال الله الخير. نذكر الله في أوقات مختلفة من يومنا.",
        listOf(
            IslamicQuestion("ماذا نقول قبل الطعام؟",
                listOf("بسم الله", "تصبحون على خير", "إلى اللقاء"), 0,
                "نقول بسم الله قبل الطعام."),
            IslamicQuestion("ماذا نقول بعد الطعام؟",
                listOf("الحمد لله", "السلام عليكم", "صباح الخير"), 0,
                "نحمد الله بعد الطعام."),
            IslamicQuestion("لمن نتوجه بالدعاء؟",
                listOf("لله تعالى", "للأشياء", "للنجوم"), 0,
                "الدعاء عبادة نتوجه بها إلى الله."),
            IslamicQuestion("متى نذكر الله؟",
                listOf("في أوقات كثيرة", "في يوم واحد فقط", "لا نذكره"), 0,
                "نذكر الله في الصباح والمساء وسائر الأوقات.")
        )
    ),
    IslamicLesson(
        "الأخلاق الإسلامية",
        "الإسلام يدعونا إلى الصدق والرحمة والأمانة وبر الوالدين واحترام الجار ومساعدة المحتاج.",
        listOf(
            IslamicQuestion("أي صفة يحبها الله؟",
                listOf("الصدق", "الكذب", "الخيانة"), 0,
                "الصدق من الأخلاق الحسنة."),
            IslamicQuestion("كيف نتعامل مع الجار؟",
                listOf("نحسن إليه", "نؤذيه", "نتجاهله دائماً"), 0,
                "الإحسان إلى الجار من الأخلاق الإسلامية."),
            IslamicQuestion("كيف نعامل الصغير؟",
                listOf("بالرحمة", "بالقسوة", "بالسخرية"), 0,
                "نرحم الصغير ونحترم الكبير."),
            IslamicQuestion("ماذا نفعل إذا أخطأنا؟",
                listOf("نتوب ونعتذر ونصلح الخطأ", "نكابر", "نكرر الخطأ عمداً"), 0,
                "المسلم يرجع عن الخطأ ويحاول إصلاحه.")
        )
    ),
    IslamicLesson(
        "المسجد والجمعة",
        "المسجد بيت من بيوت الله، نتعلم فيه الصلاة والذكر، ويوم الجمعة يوم مبارك يجتمع فيه المسلمون للصلاة.",
        listOf(
            IslamicQuestion("أين يؤدي المسلمون الصلاة جماعة؟",
                listOf("المسجد", "السوق", "الملعب"), 0,
                "المسجد مكان للصلاة والعبادة."),
            IslamicQuestion("ما اسم صلاة يوم الجمعة؟",
                listOf("صلاة الجمعة", "صلاة العيد", "صلاة الاستسقاء"), 0,
                "يصلي المسلمون صلاة الجمعة يوم الجمعة."),
            IslamicQuestion("كيف نحافظ على نظافة المسجد؟",
                listOf("لا نرمي النفايات", "نترك الأوساخ", "نعبث بالممتلكات"), 0,
                "نحافظ على نظافة المسجد واحترامه."),
            IslamicQuestion("كيف نتصرف داخل المسجد؟",
                listOf("بهدوء وأدب", "بالصراخ واللعب المزعج", "بإزعاج المصلين"), 0,
                "نحترم المسجد والمصلين.")
        )
    )
)

@Composable
fun IslamicLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {
    var selectedLesson by remember { mutableStateOf<Int?>(null) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var completed by remember { mutableStateOf(false) }

    val lesson = selectedLesson?.let { islamicLessons[it] }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("🕌 التربية الإسلامية", fontSize = 26.sp)
        Text(
            "نتعلم ديننا وقيمنا الإسلامية بطريقة سهلة وممتعة.",
            fontSize = 16.sp
        )

        if (lesson == null) {
            Text("اختر درساً لتبدأ التعلم", fontSize = 19.sp)

            islamicLessons.forEachIndexed { index, item ->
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
                        Text("📖", fontSize = 22.sp)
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
                        Text(option, fontSize = 16.sp)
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
                Text("⭐ حصلت على $score إجابات صحيحة")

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
