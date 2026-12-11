package com.nurio.kids

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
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

    val preferencesManager = remember {
        PreferencesManager(context)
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

    BackHandler(
        enabled = currentScreen != AppScreen.HOME
    ) {
        currentScreen = AppScreen.HOME
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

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

                    AppScreen.HOME -> {
                        HomeScreen(
                            profile = profile,
                            onNavigate = { screen ->
                                currentScreen =
                                    AppScreen.values().firstOrNull {
                                        it.name == screen
                                    } ?: AppScreen.HOME
                            }
                        )
                    }

                    AppScreen.PROFILE -> {
                        ProfileScreen(
                            profile = profile,
                            onSave = { newProfile ->
                                updateProfile(newProfile)
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }

                    AppScreen.LEARNING -> {
                        LearningScreen(
                            onLessonCompleted = {
                                updateProfile(
                                    profile.copy(
                                        completedLessons =
                                            profile.completedLessons + 1,
                                        stars = profile.stars + 1
                                    )
                                )
                            }
                        )
                    }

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
