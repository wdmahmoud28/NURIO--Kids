package com.nurio.kids.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ParentScreen() {

    var pin by remember { mutableStateOf("") }
    var isUnlocked by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    val parentPin = "1234"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        if (!isUnlocked) {

            Text(
                text = "👨‍👩‍👧 لوحة الوالدين",
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("أدخل الرقم السري للدخول")

            OutlinedTextField(
                value = pin,
                onValueChange = {
                    if (it.length <= 4 && it.all { char -> char.isDigit() }) {
                        pin = it
                    }
                },
                label = { Text("الرقم السري") },
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    if (pin == parentPin) {
                        isUnlocked = true
                        message = ""
                    } else {
                        message = "الرقم السري غير صحيح"
                    }
                }
            ) {
                Text("دخول")
            }

            Text(
                text = message,
                color = MaterialTheme.colorScheme.error
            )

        } else {

            Text(
                text = "مرحباً بك في لوحة الوالدين",
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text("🛡️ إعدادات حماية الطفل")
                    Text("إدارة وقت الشاشة")
                    Text("متابعة الدروس والأنشطة")
                    Text("إدارة التطبيقات")
                    Text("إعدادات الخصوصية")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    isUnlocked = false
                    pin = ""
                }
            ) {
                Text("تسجيل الخروج")
            }
        }
    }
}
