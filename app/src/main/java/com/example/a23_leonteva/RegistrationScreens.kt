package com.example.a23_leonteva

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun CreatePasswordScreen(navController: NavController) {
    var pin by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = { navController.navigate("create_card") }) {
                Text("Пропустить", color = BluePrimary)
            }
        }
        Spacer(modifier = Modifier.height(40.dp))
        Text("Создайте пароль", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Для защиты ваших персональных данных", color = GrayText, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            repeat(4) { index ->
                val isFilled = index < pin.length
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(
                            color = if (isFilled) BluePrimary else Color(0xFFE0E0E0),
                            shape = CircleShape
                        )
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        val keys = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "", "0", "⌫")
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            keys.chunked(3).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    row.forEach { key ->
                        if (key == "⌫") {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .background(Color(0xFFF5F5F5), CircleShape)
                                    .clickable { if (pin.isNotEmpty()) pin = pin.dropLast(1) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text("⌫", fontSize = 28.sp, color = Color.Black)
                            }
                        } else if (key.isNotEmpty()) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .background(if (pin.length == 3 && key == "4") BluePrimary else Color(0xFFF5F5F5), CircleShape)
                                    .clickable {
                                        if (pin.length < 4) {
                                            pin += key
                                            if (pin.length == 4) {
                                                navController.navigate("create_card")
                                            }
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(key, fontSize = 24.sp, fontWeight = FontWeight.Medium)
                            }
                        } else {
                            Spacer(modifier = Modifier.size(64.dp))
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun CreateCardScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var patronymic by remember { mutableStateOf("") }
    var surname by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }

    val isFormFilled = name.isNotBlank() && patronymic.isNotBlank() && surname.isNotBlank() && gender.isNotBlank()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Создание карты\nпациента", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            // ✅ ИЗМЕНЕНИЕ 1: Добавлен переход на главный экран по кнопке "Пропустить"
            TextButton(onClick = { navController.navigate("main") }) { Text("Пропустить", color = BluePrimary) }
        }
        Text("Без карты пациента вы не сможете заказать анализы.", color = GrayText, fontSize = 12.sp)
        Text("В картах пациентов будут храниться результаты...", color = GrayText, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(24.dp))

        listOf("Имя", "Отчество", "Фамилия", "Дата рождения").forEach { label ->
            OutlinedTextField(
                value = when(label) {
                    "Имя" -> name
                    "Отчество" -> patronymic
                    "Фамилия" -> surname
                    else -> birthDate
                },
                onValueChange = {
                    when(label) {
                        "Имя" -> name = it
                        "Отчество" -> patronymic = it
                        "Фамилия" -> surname = it
                        else -> birthDate = it
                    }
                },
                label = { Text(label) },
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                shape = RoundedCornerShape(12.dp)
            )
        }

        // Кнопки для выбора пола (вместо DropdownMenu)
        Text("Пол", fontSize = 14.sp, color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf("Мужской", "Женский").forEach { option ->
                val isSelected = gender == option
                Button(
                    onClick = { gender = option },
                    enabled = true,
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) BluePrimary else BlueLight,
                        contentColor = if (isSelected) Color.White else Color.Black
                    )
                ) {
                    Text(option, fontSize = 14.sp)
                }
            }
        }

        // ✅ ИЗМЕНЕНИЕ 2: Добавлен переход на главный экран по кнопке "Создать"
        Button(
            onClick = { navController.navigate("main") },
            enabled = isFormFilled,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isFormFilled) BluePrimary else BlueLight
            )
        ) {
            Text("Создать", color = Color.White)
        }
    }
}