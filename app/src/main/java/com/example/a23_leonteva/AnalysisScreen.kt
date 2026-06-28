package com.example.a23_leonteva

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Модели данных
data class TestItem(
    val id: Int,
    val name: String,
    val days: String,
    val price: String,
    val category: String
)

data class PromoItem(
    val title: String,
    val description: String,
    val price: String,
    val backgroundColor: Color
)

@Composable
fun AnalysisScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Популярные", "Covid", "Комплексные")

    val allTests = remember {
        listOf(
            TestItem(1, "ПЦР-тест на определение РНК коронавируса стандартный", "2 дня", "1800 ₽", "Популярные"),
            TestItem(2, "Клинический анализ крови с лейкоцитарной формулировкой", "1 день", "690 ₽", "Популярные"),
            TestItem(3, "Биохимический анализ крови, базовый", "1 день", "2440 ₽", "Популярные"),
            TestItem(4, "СОЭ (венозная кровь)", "1 день", "500 ₽", "Популярные"),
            TestItem(5, "Тест на антитела к COVID-19 (IgG)", "2 дня", "1200 ₽", "Covid"),
            TestItem(6, "Мазок ПЦР на COVID-19", "1 день", "1500 ₽", "Covid"),
            TestItem(7, "Комплекс: Щитовидная железа", "3 дня", "2900 ₽", "Комплексные"),
            TestItem(8, "Гормональный профиль (базовый)", "2 дня", "1900 ₽", "Комплексные")
        )
    }

    val promotions = remember {
        listOf(
            PromoItem("Чек-ап для мужчин", "9 исследований", "8000 ₽", Color(0xFF5EAFF5)),
            PromoItem("Подготовка к вакцинации", "Комплексный скрининг", "4000 ₽", Color(0xFF6ACABB))
        )
    }

    val currentTabCategory = tabs[selectedTabIndex]
    val filteredByTab = allTests.filter { it.category == currentTabCategory }
    val finalFilteredItems = if (searchQuery.isBlank()) {
        filteredByTab
    } else {
        filteredByTab.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Панель поиска
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Поиск", tint = Color.Gray) },
            placeholder = { Text("Искать анализы", color = Color.Gray) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = Color.Transparent,
                unfocusedContainerColor = Color(0xFFF5F5F5),
                focusedContainerColor = Color(0xFFF5F5F5)
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Блок "Акции и новости" (Горизонтальный скролл)
        Text("Акции и новости", color = Color.Gray, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(promotions) { promo ->
                PromoCard(promo)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Блок "Каталог анализов" (Вкладки + вертикальный скролл)
        Text("Каталог анализов", color = Color.Gray, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(12.dp))

        // Вкладки (Табы)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tabs.forEachIndexed { index, title ->
                val isSelected = selectedTabIndex == index
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) BluePrimary else Color(0xFFF5F5F5))
                        .clickable { selectedTabIndex = index }
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = title,
                        color = if (isSelected) Color.White else Color.Black,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(finalFilteredItems) { test ->
                TestCard(test)
            }
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun TestCard(item: TestItem) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(item.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(item.days, color = Color.Gray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(item.price, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.Black)
                Button(
                    onClick = { /* Добавить в корзину */ },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                ) {
                    Text("Добавить", color = Color.White, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun PromoCard(promo: PromoItem) {
    Box(
        modifier = Modifier
            .width(200.dp)
            .height(120.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(promo.backgroundColor)
            .padding(16.dp)
    ) {
        Column {
            Text(promo.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(promo.description, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
            Spacer(modifier = Modifier.weight(1f))
            Text(promo.price, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
    }
}