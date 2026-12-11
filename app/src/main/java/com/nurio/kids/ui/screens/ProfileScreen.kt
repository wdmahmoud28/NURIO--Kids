package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nurio.kids.data.models.KidProfile

@Composable
fun ProfileScreen(
    profile: KidProfile,
    onSave: (KidProfile) -> Unit
) {
    var name by remember(profile) {
        mutableStateOf(profile.name)
    }

    var age by remember(profile) {
        mutableIntStateOf(profile.age)
    }

    var avatar by remember(profile) {
        mutableStateOf(profile.avatar)
    }

    val avatars = listOf("🧒", "👧", "👦", "🧑", "👸", "🤴", "🦸")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("👤 ملف الطفل", fontSize = 27.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Text(avatar, fontSize = 65.sp)

        Text("اختر صورتك", fontSize = 17.sp)

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            avatars.take(4).forEach {
                FilterChip(
                    selected = avatar == it,
                    onClick = { avatar = it },
                    label = { Text(it, fontSize = 24.sp) }
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            avatars.drop(4).forEach {
                FilterChip(
                    selected = avatar == it,
                    onClick = { avatar = it },
                    label = { Text(it, fontSize = 24.sp) }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("اسم الطفل") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("العمر: $age سنة", fontSize = 18.sp)

        Slider(
            value = age.toFloat(),
            onValueChange = { age = it.toInt() },
            valueRange = 4f..15f,
            steps = 10
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {
                if (name.isNotBlank()) {
                    onSave(
                        profile.copy(
                            name = name.trim(),
                            age = age,
                            avatar = avatar
                        )
                    )
                }
            },
            enabled = name.isNotBlank(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(15.dp)
        ) {
            Text("حفظ الملف الشخصي")
        }
    }
}
