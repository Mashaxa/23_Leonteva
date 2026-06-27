package com.example.a23_leonteva

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun LoginScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    val isFilled = email.isNotBlank()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text("👋 Добро пожаловать!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Войдите, чтобы пользоваться функциями приложения", color = GrayText, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Вход по E-mail") },
                placeholder = { Text("example@mail.ru") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BluePrimary,
                    unfocusedBorderColor = Color.LightGray
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { navController.navigate("email_code") },
                enabled = isFilled,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFilled) BluePrimary else BlueLight
                )
            ) {
                Text("Далее", color = Color.White)
            }
        }

        OutlinedButton(
            onClick = { /* Логика Яндекса */ },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp)
        ) {
            Text("Войти с Яндекс", color = Color.Black)
        }
    }
}

@Composable
fun EmailCodeScreen(navController: NavController) {
    var code by remember { mutableStateOf("") }
    var timeLeft by remember { mutableIntStateOf(59) }
    val correctCode = "1234"

    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.Start).background(Color(0xFFF5F5F5), CircleShape)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад", tint = Color.Gray)
        }
        Spacer(modifier = Modifier.height(60.dp))
        Text("Введите код из E-mail", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(4) { index ->
                val char = if (index < code.length) code[index].toString() else ""
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    BasicTextField(
                        value = char,
                        onValueChange = {
                            if (it.length <= 1) {
                                val chars = code.toCharArray() + CharArray(4) { ' ' }
                                chars[index] = it.firstOrNull() ?: ' '
                                code = chars.concatToString().trim()
                            }
                        },
                        modifier = Modifier.fillMaxSize().padding(8.dp),
                        textStyle = TextStyle(fontSize = 24.sp, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = if (timeLeft > 0) "Отправить код повторно можно\nбудет через $timeLeft секунд" else "Отправить повторно",
            textAlign = TextAlign.Center,
            color = GrayText
        )

        if (code.length == 4) {
            LaunchedEffect(code) {
                if (code == correctCode) {
                    navController.navigate("create_password")
                }
            }
        }
    }
}