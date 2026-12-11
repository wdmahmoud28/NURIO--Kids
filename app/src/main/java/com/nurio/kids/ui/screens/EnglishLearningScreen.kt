package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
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

private data class EnglishLetter(
    val upper: String,
    val lower: String,
    val word: String,
    val translation: String,
    val emoji: String
)

private data class EnglishWord(
    val word: String,
    val translation: String,
    val emoji: String
)

private data class EnglishGrammarQuestion(
    val sentence: String,
    val answer: String,
    val translation: String
)

private data class EnglishSentence(
    val words: List<String>,
    val sentence: String,
    val translation: String
)

private data class EnglishStory(
    val title: String,
    val text: String,
    val firstSentence: String,
    val translation: String
)

@Composable
fun EnglishLearningScreen(
    onLessonCompleted: () -> Unit = {}
) {
    val sections = listOf(
        "الحروف", "الأصوات", "الكلمات",
        "الإملاء", "القواعد", "الجمل",
        "القراءة", "المحادثة"
    )

    var section by remember { mutableStateOf("الحروف") }

    val letters = remember {
        listOf(
            EnglishLetter("A", "a", "Apple", "تفاحة", "🍎"),
            EnglishLetter("B", "b", "Ball", "كرة", "⚽"),
            EnglishLetter("C", "c", "Cat", "قطة", "🐱"),
            EnglishLetter("D", "d", "Dog", "كلب", "🐶"),
            EnglishLetter("E", "e", "Egg", "بيضة", "🥚"),
            EnglishLetter("F", "f", "Fish", "سمكة", "🐟"),
            EnglishLetter("G", "g", "Girl", "بنت", "👧"),
            EnglishLetter("H", "h", "House", "منزل", "🏠"),
            EnglishLetter("I", "i", "Ice", "ثلج", "🧊"),
            EnglishLetter("J", "j", "Juice", "عصير", "🧃"),
            EnglishLetter("K", "k", "Kite", "طائرة ورقية", "🪁"),
            EnglishLetter("L", "l", "Lion", "أسد", "🦁"),
            EnglishLetter("M", "m", "Moon", "قمر", "🌙"),
            EnglishLetter("N", "n", "Nest", "عش", "🪺"),
            EnglishLetter("O", "o", "Orange", "برتقال", "🍊"),
            EnglishLetter("P", "p", "Pen", "قلم", "🖊️"),
            EnglishLetter("Q", "q", "Queen", "ملكة", "👑"),
            EnglishLetter("R", "r", "Rabbit", "أرنب", "🐰"),
            EnglishLetter("S", "s", "Sun", "شمس", "☀️"),
            EnglishLetter("T", "t", "Tree", "شجرة", "🌳"),
            EnglishLetter("U", "u", "Umbrella", "مظلة", "☂️"),
            EnglishLetter("V", "v", "Van", "سيارة نقل", "🚐"),
            EnglishLetter("W", "w", "Water", "ماء", "💧"),
            EnglishLetter("X", "x", "X-ray", "أشعة سينية", "🩻"),
            EnglishLetter("Y", "y", "Yellow", "أصفر", "💛"),
            EnglishLetter("Z", "z", "Zebra", "حمار وحشي", "🦓")
        )
    }

    val words = remember {
        listOf(
            EnglishWord("Apple", "تفاحة", "🍎"),
            EnglishWord("Book", "كتاب", "📚"),
            EnglishWord("School", "مدرسة", "🏫"),
            EnglishWord("Water", "ماء", "💧"),
            EnglishWord("Mother", "أم", "👩"),
            EnglishWord("Father", "أب", "👨"),
            EnglishWord("Friend", "صديق", "🤝"),
            EnglishWord("House", "منزل", "🏠"),
            EnglishWord("Beautiful", "جميل", "🌸"),
            EnglishWord("Happy", "سعيد", "😊"),
            EnglishWord("Teacher", "معلم", "👩‍🏫"),
            EnglishWord("Computer", "حاسوب", "💻")
        )
    }

    val spellingWords = listOf(
        EnglishWord("Apple", "تفاحة", "🍎"),
        EnglishWord("Book", "كتاب", "📚"),
        EnglishWord("School", "مدرسة", "🏫"),
        EnglishWord("Cat", "قطة", "🐱"),
        EnglishWord("Water", "ماء", "💧")
    )

    var selectedLetter by remember { mutableStateOf(letters[0]) }
    var wordIndex by remember { mutableIntStateOf(0) }

    var spellingIndex by remember { mutableIntStateOf(0) }
    var spellingAnswer by remember { mutableStateOf("") }
    var spellingMessage by remember { mutableStateOf("") }

    var grammarIndex by remember { mutableIntStateOf(0) }
    var grammarAnswer by remember { mutableStateOf("") }
    var grammarMessage by remember { mutableStateOf("") }

    val grammarQuestions = listOf(
        EnglishGrammarQuestion("I ___ a student.", "am", "أنا طالب."),
        EnglishGrammarQuestion("She ___ happy.", "is", "هي سعيدة."),
        EnglishGrammarQuestion("They ___ friends.", "are", "هم أصدقاء."),
        EnglishGrammarQuestion("He ___ a book.", "has", "هو لديه كتاب."),
        EnglishGrammarQuestion("We ___ football.", "play", "نحن نلعب كرة القدم.")
    )

    val sentences = listOf(
        EnglishSentence(
            listOf("I", "love", "my", "school"),
            "I love my school.",
            "أنا أحب مدرستي."
        ),
        EnglishSentence(
            listOf("This", "is", "a", "book"),
            "This is a book.",
            "هذا كتاب."
        ),
        EnglishSentence(
            listOf("She", "is", "my", "friend"),
            "She is my friend.",
            "هي صديقتي."
        )
    )

    var sentenceIndex by remember { mutableIntStateOf(0) }
    var sentenceChoices by remember {
        mutableStateOf(sentences[0].words.shuffled())
    }
    var sentenceAnswer by remember { mutableStateOf(listOf<String>()) }
    var sentenceMessage by remember { mutableStateOf("") }

    val stories = listOf(
        EnglishStory(
            "My Family",
            "I have a small family. I love my father and mother. I have one brother. We are happy.",
            "I have a small family.",
            "أنا أحب أبي وأمي."
        ),
        EnglishStory(
            "My School",
            "I go to school every morning. I meet my friends. I read books and learn English.",
            "I go to school every morning.",
            "أذهب إلى المدرسة كل صباح."
        ),
        EnglishStory(
            "My Cat",
            "I have a cat. It is small and white. It likes milk. I love my cat.",
            "I have a cat.",
            "لدي قطة."
        )
    )

    var storyIndex by remember { mutableIntStateOf(0) }
    var storyAnswer by remember { mutableStateOf("") }
    var storyMessage by remember { mutableStateOf("") }

    val conversations = listOf(
        Triple(
            "Hello! How are you?",
            "I am fine, thank you.",
            "مرحباً! كيف حالك؟ أنا بخير، شكراً لك."
        ),
        Triple(
            "What is your name?",
            "My name is Ali.",
            "ما اسمك؟ اسمي علي."
        ),
        Triple(
            "Good morning!",
            "Good morning!",
            "صباح الخير! صباح الخير!"
        ),
        Triple(
            "How old are you?",
            "I am eight years old.",
            "كم عمرك؟ عمري ثماني سنوات."
        ),
        Triple(
            "Thank you!",
            "You are welcome!",
            "شكراً لك! على الرحب والسعة!"
        )
    )

    var conversationIndex by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "🇬🇧 English School",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "تعلم اللغة الإنجليزية من الصفر",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(Modifier.height(12.dp))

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

        Spacer(Modifier.height(12.dp))

        when (section) {
            "الحروف" -> {
                Text("English Alphabet", fontSize = 20.sp)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "${selectedLetter.upper} ${selectedLetter.lower}",
                            fontSize = 65.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "${selectedLetter.emoji} ${selectedLetter.word}",
                            fontSize = 27.sp
                        )
                        Text(
                            selectedLetter.translation,
                            fontSize = 20.sp
                        )
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(letters) { letter ->
                        Button(
                            onClick = { selectedLetter = letter },
                            modifier = Modifier.height(55.dp),
                            contentPadding = PaddingValues(2.dp)
                        ) {
                            Text(letter.upper, fontSize = 22.sp)
                        }
                    }
                }
            }

            "الأصوات" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text("English Sounds", fontSize = 22.sp)

                    Text(
                        "الحروف المتحركة Vowels",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text("A - E - I - O - U", fontSize = 27.sp)

                    Text(
                        "بقية الحروف تسمى الحروف الساكنة Consonants.",
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    val sounds = listOf(
                        "A" to "Apple - تفاحة",
                        "E" to "Egg - بيضة",
                        "I" to "Ink - حبر",
                        "O" to "Orange - برتقال",
                        "U" to "Umbrella - مظلة"
                    )

                    sounds.forEach {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(15.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(it.first, fontSize = 28.sp)
                                Spacer(Modifier.width(15.dp))
                                Text(it.second, fontSize = 18.sp)
                            }
                        }
                    }

                    Text(
                        "ملاحظة: للحرف الإنجليزي أكثر من صوت أحياناً. هذه أمثلة مبسطة للمبتدئين."
                    )
                }
            }

            "الكلمات" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    val word = words[wordIndex]

                    Text("Vocabulary - المفردات", fontSize = 22.sp)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 15.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(25.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(word.emoji, fontSize = 55.sp)
                            Text(
                                word.word,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(word.translation, fontSize = 22.sp)
                            Text("${wordIndex + 1} / ${words.size}")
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
                    val word = spellingWords[spellingIndex]

                    Text("Spelling - الإملاء", fontSize = 22.sp)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(word.emoji, fontSize = 45.sp)
                            Text(word.translation, fontSize = 22.sp)
                            Text("اكتب الكلمة باللغة الإنجليزية")
                        }
                    }

                    OutlinedTextField(
                        value = spellingAnswer,
                        onValueChange = {
                            spellingAnswer = it
                            spellingMessage = ""
                        },
                        label = { Text("Write the word") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Button(
                        onClick = {
                            val correct = spellingAnswer.trim()
                                .equals(word.word, true)

                            spellingMessage = if (correct) {
                                if (spellingMessage != "Excellent! إجابة صحيحة ⭐") {
                                    onLessonCompleted()
                                }
                                "Excellent! إجابة صحيحة ⭐"
                            } else {
                                "Try again! حاول مرة أخرى."
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        Text("Check - تحقق")
                    }

                    Text(spellingMessage, fontSize = 18.sp)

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

            "القواعد" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text("Grammar - القواعد", fontSize = 22.sp)

                    Text(
                        "اختر الكلمة الصحيحة لإكمال الجملة.",
                        modifier = Modifier.padding(vertical = 10.dp)
                    )

                    val question = grammarQuestions[grammarIndex]

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp)
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text(question.sentence, fontSize = 25.sp)
                            Text(question.translation, fontSize = 18.sp)
                        }
                    }

                    val options = when (grammarIndex) {
                        0 -> listOf("am", "is", "are")
                        1 -> listOf("am", "is", "are")
                        2 -> listOf("am", "is", "are")
                        3 -> listOf("have", "has", "are")
                        else -> listOf("play", "plays", "playing")
                    }

                    options.forEach { option ->
                        OutlinedButton(
                            onClick = {
                                if (grammarAnswer != question.answer) {
                                    grammarAnswer = option
                                    grammarMessage =
                                        if (option == question.answer) {
                                            if (grammarMessage != "Correct! إجابة صحيحة ⭐") {
                                                onLessonCompleted()
                                            }
                                            "Correct! إجابة صحيحة ⭐"
                                        } else {
                                            "Try again! حاول مرة أخرى."
                                        }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                        ) {
                            Text(option, fontSize = 19.sp)
                        }
                    }

                    Text(grammarMessage, fontSize = 18.sp)

                    Button(
                        onClick = {
                            grammarIndex =
                                (grammarIndex + 1) % grammarQuestions.size
                            grammarAnswer = ""
                            grammarMessage = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("السؤال التالي")
                    }
                }
            }

            "الجمل" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    val sentence = sentences[sentenceIndex]

                    Text("Sentence Building - تكوين الجمل", fontSize = 21.sp)

                    Text(
                        sentence.translation,
                        modifier = Modifier.padding(vertical = 10.dp),
                        fontSize = 18.sp
                    )

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Text(
                            sentenceAnswer.joinToString(" ").ifEmpty {
                                "Choose the words"
                            },
                            modifier = Modifier.padding(18.dp),
                            fontSize = 23.sp
                        )
                    }

                    sentenceChoices.forEach { word ->
                        val countSelected =
                            sentenceAnswer.count { it == word }
                        val countAvailable =
                            sentence.words.count { it == word }

                        if (countSelected < countAvailable) {
                            OutlinedButton(
                                onClick = {
                                    sentenceAnswer = sentenceAnswer + word
                                    sentenceMessage = ""
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                            ) {
                                Text(word)
                            }
                        }
                    }

                    Button(
                        onClick = {
                            val correct = sentenceAnswer == sentence.words

                            sentenceMessage = if (correct) {
                                if (sentenceMessage != "Excellent! جملة صحيحة ⭐") {
                                    onLessonCompleted()
                                }
                                "Excellent! جملة صحيحة ⭐"
                            } else {
                                "Try again! حاول مرة أخرى."
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("تحقق من الجملة")
                    }

                    Text(sentenceMessage)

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

                    OutlinedButton(
                        onClick = {
                            sentenceAnswer = emptyList()
                            sentenceMessage = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("إعادة المحاولة")
                    }
                }
            }

            "القراءة" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    val story = stories[storyIndex]

                    Text("Reading - القراءة", fontSize = 22.sp)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text(
                                story.title,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(story.text, fontSize = 19.sp)
                            Spacer(Modifier.height(12.dp))
                            Text(
                                "الترجمة: ${story.translation}",
                                fontSize = 17.sp
                            )
                        }
                    }

                    Text(
                        "What is the first sentence?",
                        fontSize = 17.sp
                    )

                    OutlinedTextField(
                        value = storyAnswer,
                        onValueChange = {
                            storyAnswer = it
                            storyMessage = ""
                        },
                        label = { Text("Write your answer") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            val correct = storyAnswer.trim()
                                .equals(story.firstSentence, true)

                            storyMessage = if (correct) {
                                if (storyMessage != "Well done! أحسنت ⭐") {
                                    onLessonCompleted()
                                }
                                "Well done! أحسنت ⭐"
                            } else {
                                "Read again! اقرأ القصة مرة أخرى."
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        Text("Check answer")
                    }

                    Text(storyMessage)

                    OutlinedButton(
                        onClick = {
                            storyIndex = (storyIndex + 1) % stories.size
                            storyAnswer = ""
                            storyMessage = ""
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("قصة جديدة")
                    }
                }
            }

            "المحادثة" -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    val conversation = conversations[conversationIndex]

                    Text("Conversation - المحادثة", fontSize = 22.sp)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text("👦 ${conversation.first}", fontSize = 22.sp)
                            Spacer(Modifier.height(15.dp))
                            Text("🧒 ${conversation.second}", fontSize = 22.sp)
                            Spacer(Modifier.height(15.dp))
                            Text(
                                "الترجمة: ${conversation.third}",
                                fontSize = 18.sp
                            )
                        }
                    }

                    Button(
                        onClick = {
                            conversationIndex =
                                (conversationIndex + 1) % conversations.size
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("محادثة أخرى")
                    }
                }
            }
        }
    }
}
