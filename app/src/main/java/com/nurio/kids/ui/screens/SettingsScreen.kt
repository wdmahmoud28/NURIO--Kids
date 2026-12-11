package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen() {

    var soundEnabled by remember { mutableStateOf(true) }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var safeModeEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "⚙️ إعدادات NURIO",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        SettingItem(
            title = "الأصوات",
            description = "تشغيل أو إيقاف الأصوات",
            checked = soundEnabled,
            onCheckedChange = { soundEnabled = it }
        )

        SettingItem(
            title = "الإشعارات",
            description = "استقبال التنبيهات",
            checked = notificationsEnabled,
            onCheckedChange = { notificationsEnabled = it }
        )

        SettingItem(
            title = "الوضع الآمن",
            description = "تفعيل واجهة الأطفال الآمنة",
            checked = safeModeEnabled,
            onCheckedChange = { safeModeEnabled = it }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "NURIO Kids",
                    fontSize = 20.sp
                )

                Text("الإصدار 1.0.0")
                Text("صنع بحب للأطفال ❤️")
            }
        }
    }
}

@Composable
private fun SettingItem(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 17.sp)
            Text(description, fontSize = 13.sp)
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}
