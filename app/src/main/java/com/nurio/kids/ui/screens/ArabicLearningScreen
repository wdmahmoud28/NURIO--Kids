package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class ArabicLetter(
    val letter: String,
    val word: String,
    val emoji: String
)

private data class ArabicWord(
    val word: String,
    val meaning: String,
    val emoji: String
)

private data class ArabicSentence(
    val words: List<String>
)

@Composable
fun ArabicLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {

    val sections = listOf(
        "الحروف", "الحركات", "الكلمات",
        "الإملاء", "الجمل", "القراءة"
    )

    var section by remember { mutableStateOf("الحروف") }

    val letters = remember {
        listOf(
            ArabicLetter("أ", "أسد", "🦁"),
            ArabicLetter("ب", "باب", "🚪"),
            ArabicLetter("ت", "تفاح", "🍎"),
            ArabicLetter("ث", "ثعلب", "🦊"),
            ArabicLetter("ج", "جمل", "🐪"),
            ArabicLetter("ح", "حصان", "🐎"),
            ArabicLetter("خ", "خبز", "🍞"),
            ArabicLetter("د", "دب", "🐻"),
            ArabicLetter("ذ", "ذرة", "🌽"),
            ArabicLetter("ر", "رمان", "🍎"),
            ArabicLetter("ز", "زهرة", "🌹"),
            ArabicLetter("س", "سمكة", "🐟"),
            ArabicLetter("ش", "شمس", "☀️"),
            ArabicLetter("ص", "صقر", "🦅"),
            ArabicLetter("ض", "ضفدع", "🐸"),
            ArabicLetter("ط", "طائرة", "✈️"),
            ArabicLetter("ظ", "ظرف", "✉️"),
            ArabicLetter("ع", "عنب", "🍇"),
            ArabicLetter("غ", "غزال", "🦌"),
            ArabicLetter("ف", "فيل", "🐘"),
            ArabicLetter("ق", "قلم", "✏️"),
            ArabicLetter("ك", "كتاب", "📚"),
            ArabicLetter("ل", "ليمون", "🍋"),
            ArabicLetter("م", "موز", "🍌"),
            ArabicLetter("ن", "نجمة", "⭐"),
            ArabicLetter("هـ", "هلال", "🌙"),
            ArabicLetter("و", "وردة", "🌷"),
            ArabicLetter("ي", "يد", "✋")
        )
    }

    val words = remember {
        listOf(
            ArabicWord("مدرسة", "مكان نتعلم فيه", "🏫"),
            ArabicWord("قلم", "نكتب به", "✏️"),
            ArabicWord("كتاب", "نقرأ فيه", "📚"),
            ArabicWord("شجرة", "نبات له جذع وأغصان", "🌳"),
            ArabicWord("ماء", "نشربه كل يوم", "💧"),
            ArabicWord("قمر", "يضيء السماء ليلاً", "🌙"),
            ArabicWord("أسرة", "الأب والأم والأبناء", "👨‍👩‍👧"),
            ArabicWord("طائر", "حيوان له جناحان", "🐦"),
            ArabicWord("زهرة", "نبات جميل", "🌺"),
            ArabicWord("حقيبة", "نضع فيها الكتب", "🎒")
        )
    }

    val spellingWords = remember {
        listOf("قلم", "كتاب", "مدرسة", "شجرة", "موز", "أسد")
    }

    val sentences = remember {
        listOf(
            ArabicSentence(listOf("أنا", "أحب", "القراءة")),
            ArabicSentence(listOf("ذهب", "الولد", "إلى", "المدرسة")),
            ArabicSentence(listOf("الشمس", "مشرقة")),
            ArabicSentence(listOf("أمي", "تطبخ", "الطعام")),
            ArabicSentence(listOf("الطفل", "يلعب", "بالكرة"))
        )
    }

    var selectedLetter by remember { mutableStateOf(letters[0]) }
    var wordIndex by remember { mutableIntStateOf(0) }

    var spellingIndex by remember { mutableIntStateOf(0) }
    var spellingAnswer by remember { mutableStateOf("") }
    var spellingMessage by remember { mutableStateOf("") }

    var sentenceIndex by remember { mutableIntStateOf(0) }
    var sentenceChoices by remember {
        mutableStateOf(sentences[0].words.shuffled())
    }
    var sentenceAnswer by remember { mutableStateOf(listOf<String>()) }
    var sentenceMessage by remember { mutableStateOf("") }

    var readingIndex by remember { mutableIntStateOf(0) }
    var readingAnswer by remember { mutableStateOf("") }
    var readingMessage by remember { mutableStateOf("") }

    val readings = listOf(
        Triple(
            "أحمد والكتاب",
            "ذهب أحمد إلى المكتبة. اختار كتاباً جميلاً، ثم جلس يقرأه. تعلم أحمد أشياء جديدة من الكتاب.",
            "المكتبة"
        ),
        Triple(
            "النظافة",
            "يحرص سامر على نظافة جسمه وملابسه. يغسل يديه قبل الطعام وبعده. النظافة تحافظ على الصحة.",
            "النظافة"
        ),
        Triple(
            "الطبيعة",
            "في الصباح تشرق الشمس، وتغرد الطيور فوق الأشجار. يذهب الأطفال إلى الحديقة ويلعبون بسعادة.",
            "الحديقة"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            "📚 مدرستي العربية",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "نتعلم لغتنا العربية خطوة بخطوة",
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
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

        Spacer(Modifier.height(12.dp))

        when (section) {

            "الحروف" -> {
                Text("تعرف على الحروف الهجائية", fontSize = 19.sp)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(selectedLetter.letter, fontSize = 75.sp)
                        Text(
                            "${selectedLetter.emoji} ${selectedLetter.word}",
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "حرف ${selectedLetter.letter}",
                            fontSize = 18.sp
                        )
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    items(letters) { item ->
                        Button(
                            onClick = { selectedLetter = item },
                            modifier = Modifier.height(58.dp),
                            contentPadding = PaddingValues(2.dp)
                        ) {
                            Text(item.letter, fontSize = 25.sp)
                        }
                    }
                }
            }

            "الحركات" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text("الحركات والتشكيل", fontSize = 22.sp)

                    val movements = listOf(
                        Triple("الفتحة", "بَ", "صوت الفتحة: بَ"),
                        Triple("الضمة", "بُ", "صوت الضمة: بُ"),
                        Triple("الكسرة", "بِ", "صوت الكسرة: بِ"),
                        Triple("السكون", "بْ", "الحرف الساكن"),
                        Triple("الشدة", "بّ", "الحرف المشدد"),
                        Triple("تنوين الفتح", "بًا", "مثل: كتابًا"),
                        Triple("تنوين الضم", "بٌ", "مثل: كتابٌ"),
                        Triple("تنوين الكسر", "بٍ", "مثل: كتابٍ")
                    )

                    movements.forEach { movement ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    movement.second,
                                    fontSize = 35.sp
                                )
                                Spacer(Modifier.width(18.dp))
                                Column {
                                    Text(
                                        movement.first,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(movement.third)
                                }
                            }
                        }
                    }

                    Text(
                        "تذكر: الحركات تساعدنا على نطق الكلمات بصورة صحيحة.",
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            "الكلمات" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text("تعلم كلمات جديدة", fontSize = 22.sp)

                    val currentWord = words[wordIndex]

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 14.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(currentWord.emoji, fontSize = 55.sp)
                            Text(
                                currentWord.word,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                currentWord.meaning,
                                fontSize = 18.sp
                            )
                            Text(
                                "الكلمة ${wordIndex + 1} من ${words.size}",
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }

                    Button(
                        onClick = {
                            wordIndex = (wordIndex + 1) % words.size
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("الكلمة التالية")
                    }
                }
            }

            "الإملاء" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text("✍️ اختبر إملاءك", fontSize = 22.sp)

                    val target = spellingWords[spellingIndex]

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 14.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("اكتب الكلمة التالية:", fontSize = 18.sp)
                            Text(target, fontSize = 35.sp)
                            Text(
                                "انظر إلى الكلمة واكتبها في المربع.",
                                fontSize = 14.sp
                            )
                        }
                    }

                    OutlinedTextField(
                        value = spellingAnswer,
                        onValueChange = {
                            spellingAnswer = it
                            spellingMessage = ""
                        },
                        label = { Text("اكتب الكلمة هنا") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Button(
                        onClick = {
                            val correct = spellingAnswer.trim() == target

                            if (correct) {
                                if (spellingMessage != "ممتاز! إجابة صحيحة ⭐") {
                                    onLessonCompleted()
                                }
                                spellingMessage = "ممتاز! إجابة صحيحة ⭐"
                            } else {
                                spellingMessage = "حاول مرة أخرى، ركز في الحروف."
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        Text("تحقق من الإجابة")
                    }

                    Text(
                        spellingMessage,
                        modifier = Modifier.padding(12.dp),
                        fontSize = 18.sp
                    )

                    OutlinedButton(
                        onClick = {
                            spellingIndex =
                                (spellingIndex + 1) % spellingWords.size
                            spellingAnswer = ""
                            spellingMessage = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("كلمة جديدة")
                    }
                }
            }

            "الجمل" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text("📝 رتب الكلمات لتكوين جملة", fontSize = 21.sp)

                    val correctWords = sentences[sentenceIndex].words

                    Text(
                        "اضغط الكلمات بالترتيب الصحيح:",
                        modifier = Modifier.padding(vertical = 12.dp)
                    )

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Text(
                            if (sentenceAnswer.isEmpty()) {
                                "اختر الكلمات بالترتيب"
                            } else {
                                sentenceAnswer.joinToString(" ")
                            },
                            modifier = Modifier.padding(18.dp),
                            fontSize = 23.sp
                        )
                    }

                    sentenceChoices.forEach { word ->
                        val alreadySelected =
                            sentenceAnswer.count { it == word } >=
                                correctWords.count { it == word }

                        if (!alreadySelected) {
                            OutlinedButton(
                                onClick = {
                                    sentenceAnswer = sentenceAnswer + word
                                    sentenceMessage = ""
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                            ) {
                                Text(word, fontSize = 20.sp)
                            }
                        }
                    }

                    Button(
                        onClick = {
                            val correct = sentenceAnswer == correctWords

                            if (correct) {
                                if (sentenceMessage != "أحسنت! جملة صحيحة ⭐") {
                                    onLessonCompleted()
                                }
                                sentenceMessage = "أحسنت! جملة صحيحة ⭐"
                            } else {
                                sentenceMessage =
                                    "ليس الترتيب الصحيح بعد، حاول مجدداً."
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        Text("تحقق من الجملة")
                    }

                    Text(
                        sentenceMessage,
                        modifier = Modifier.padding(10.dp),
                        fontSize = 17.sp
                    )

                    OutlinedButton(
                        onClick = {
                            sentenceAnswer = emptyList()
                            sentenceMessage = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("إعادة المحاولة")
                    }

                    OutlinedButton(
                        onClick = {
                            sentenceIndex =
                                (sentenceIndex + 1) % sentences.size
                            sentenceChoices =
                                sentences[sentenceIndex].words.shuffled()
                            sentenceAnswer = emptyList()
                            sentenceMessage = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("جملة جديدة")
                    }
                }
            }

            "القراءة" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    val story = readings[readingIndex]

                    Text("📖 اقرأ وافهم", fontSize = 22.sp)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text(
                                story.first,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(
                                story.second,
                                fontSize = 20.sp,
                                lineHeight = 32.sp
                            )
                        }
                    }

                    Text(
                        "ما المكان المذكور في القصة؟",
                        fontSize = 17.sp
                    )

                    OutlinedTextField(
                        value = readingAnswer,
                        onValueChange = {
                            readingAnswer = it
                            readingMessage = ""
                        },
                        label = { Text("اكتب إجابتك") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            val correct = readingAnswer.trim() == story.third

                            if (correct) {
                                if (readingMessage != "إجابة صحيحة! أحسنت ⭐") {
                                    onLessonCompleted()
                                }
                                readingMessage = "إجابة صحيحة! أحسنت ⭐"
                            } else {
                                readingMessage =
                                    "حاول مرة أخرى، اقرأ النص جيداً."
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        Text("تحقق من الإجابة")
                    }

                    Text(
                        readingMessage,
                        modifier = Modifier.padding(10.dp)
                    )

                    OutlinedButton(
                        onClick = {
                            readingIndex = (readingIndex + 1) % readings.size
                            readingAnswer = ""
                            readingMessage = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("قصة أخرى")
                    }
                }
            }
        }
    }
}
