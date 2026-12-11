package com.nurio.kids.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nurio.kids.data.models.KidProfile
import com.nurio.kids.ui.theme.*

@Composable
fun HomeScreen(
    profile: KidProfile,
    onNavigate: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NurioBackground)
            .padding(20.dp)
    ) {
        Text(
            text = "مرحباً ${profile.name} 👋",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = NurioDark
        )

        Text(
            text = "أهلاً بك في عالم NURIO!",
            fontSize = 16.sp,
            color = NurioGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = NurioPurple),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "${profile.avatar} ${profile.name}",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "العمر: ${profile.age} سنة",
                    color = Color.White,
                    fontSize = 16.sp
                )

                Text(
                    text = "⭐ ${profile.stars} نجمة",
                    color = Color.White,
                    fontSize = 17.sp
                )

                Text(
                    text = "📚 ${profile.completedLessons} درس مكتمل",
                    color = Color.White,
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        HomeMenuButton("👤 ملف الطفل", "PROFILE", onNavigate)
        HomeMenuButton("📚 التعليم", "LEARNING", onNavigate)
        HomeMenuButton("🎮 الألعاب", "GAMES", onNavigate)
        HomeMenuButton("📱 التطبيقات", "APPS", onNavigate)
        HomeMenuButton("⏱️ وقت الشاشة", "SCREEN_TIME", onNavigate)
        HomeMenuButton("👨‍👩‍👧 لوحة الوالدين", "PARENT", onNavigate)
        HomeMenuButton("⚙️ الإعدادات", "SETTINGS", onNavigate)
    }
}

@Composable
private fun HomeMenuButton(
    title: String,
    screen: String,
    onNavigate: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        onClick = { onNavigate(screen) }
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = NurioDark
            )
        }
    }
}
