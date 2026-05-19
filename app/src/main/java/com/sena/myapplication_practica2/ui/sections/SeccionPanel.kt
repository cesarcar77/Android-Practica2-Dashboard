package com.sena.myapplication_practica2.ui.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProgressSection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White, shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        CourseItem(icon = "🎓", title = "Curso actual", detail = "Desarrollo Android con Compose")
        Spacer(modifier = Modifier.height(16.dp))
        CourseItem(icon = "📅", title = "Próxima clase", detail = "Martes, 21 de mayo - 10:00 AM")
        Spacer(modifier = Modifier.height(16.dp))
        CourseItem(icon = "📈", title = "Calificación actual", detail = "9.2 / 10")
    }
}
@Composable
fun CourseItem(icon: String, title: String, detail: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Color(0xFFF5F5F5), shape = RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = icon, fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontSize = 14.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
            Text(text = detail, fontSize = 15.sp, color = Color.Black, fontWeight = FontWeight.Bold)
        }

        Text(text = "❯", color = Color.LightGray, fontSize = 16.sp)
    }
}