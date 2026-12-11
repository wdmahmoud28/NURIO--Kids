package com.nurio.kids

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.delay
import com.nurio.kids.data.local.PreferencesManager
import com.nurio.kids.data.models.KidProfile
import com.nurio.kids.navigation.AppScreen
import com.nurio.kids.ui.screens.*
import com.nurio.kids.ui.theme.NurioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NurioTheme {
                NurioKidsApp()
            }
        }
    }
}

@Composable
fun NurioKidsApp() {
    val context = LocalContext.current
    val preferencesManager = remember { PreferencesManager(context) }

    var showSplash by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(5000)
        showSplash = false
    }

    var profile by remember {
        mutableStateOf(preferencesManager.getProfile())
    }

    var currentScreen by remember {
        mutableStateOf(AppScreen.HOME)
    }

    fun updateProfile(newProfile: KidProfile) {
        profile = newProfile
        preferencesManager.saveProfile(newProfile)
    }

    fun completeLesson() {
        updateProfile(
            profile.copy(
                completedLessons = profile.completedLessons + 1,
                stars = profile.stars + 1
            )
        )
    }

    BackHandler(enabled = !showSplash && currentScreen != AppScreen.HOME) {
        currentScreen = AppScreen.HOME
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = if (showSplash) Color.White
        else MaterialTheme.colorScheme.background
    ) {
        if (showSplash) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher),
                    contentDescription = "NURIO Logo",
                    modifier = Modifier.size(150.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "NURIO",
                    fontSize = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF54258A)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "مرحباً بك في عالم NURIO Kids",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFB58A35)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "نتعلم، نكتشف، ونبدع",
                    fontSize = 16.sp,
                    color = Color.DarkGray
                )
            }
        } else {
            Column(modifier = Modifier.fillMaxSize()) {

                if (currentScreen != AppScreen.HOME) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = {
                                currentScreen = AppScreen.HOME
                            }
                        ) {
                            Text("← الرئيسية")
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = currentScreen.title,
                            fontSize = 20.sp
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                ) {
                    when (currentScreen) {

                        AppScreen.HOME -> HomeScreen(
                            profile = profile,
                            onNavigate = { screen ->
                                currentScreen =
                                    AppScreen.values().firstOrNull {
                                        it.name == screen
                                    } ?: AppScreen.HOME
                            }
                        )

                        AppScreen.PROFILE -> ProfileScreen(
                            profile = profile,
                            onSave = { newProfile ->
                                updateProfile(newProfile)
                                currentScreen = AppScreen.HOME
                            }
                        )

                        AppScreen.LEARNING -> LearningScreen(
                            onNavigate = { screen ->
                                currentScreen =
                                    AppScreen.values().firstOrNull {
                                        it.name == screen
                                    } ?: AppScreen.LEARNING
                            },
                            onLessonCompleted = {
                                completeLesson()
                            }
                        )

                        AppScreen.ARABIC -> ArabicLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.ENGLISH -> EnglishLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.MATH -> MathLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.SCIENCE -> ScienceLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.GEOGRAPHY -> GeographyLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.COMPUTER -> ComputerLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.LIFE_SKILLS -> LifeSkillsScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.ARTS -> ArtsLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.VALUES -> ValuesLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.ISLAMIC -> IslamicLearningScreen(
                            onLessonCompleted = { completeLesson() }
                        )

                        AppScreen.GAMES -> GamesScreen()

                        AppScreen.APPS -> AppsScreen()

                        AppScreen.SCREEN_TIME -> ScreenTimeScreen()

                        AppScreen.PARENT -> ParentScreen()

                        AppScreen.SETTINGS -> SettingsScreen()
                    }
                }
            }
        }
    }
}
