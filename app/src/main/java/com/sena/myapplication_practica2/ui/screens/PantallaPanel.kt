package com.sena.myapplication_practica2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sena.myapplication_practica2.ui.components.TarjetasMetricas
import com.sena.myapplication_practica2.ui.sections.ProgressSection
import com.sena.myapplication_practica2.ui.theme.AzulAccion
import com.sena.myapplication_practica2.ui.theme.FondoClaro

@Composable
fun PantallaPanel() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = FondoClaro
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, shape = RoundedCornerShape(12.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "🔔", fontSize = 20.sp)
                Text(text = "Dashboard Estudiantil", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(text = "👤", fontSize = 20.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "¡Hola, Estudiante! 👋", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Aquí tienes un resumen de tu progreso.", fontSize = 14.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TarjetasMetricas(icon = "📘", value = "12", label = "Cursos", modifier = Modifier.weight(1f))
                TarjetasMetricas(icon = "✅", value = "85%", label = "Progreso", modifier = Modifier.weight(1f))
                TarjetasMetricas(icon = "⭐", value = "3", label = "Logros", modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(24.dp))


            ProgressSection()
            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, AzulAccion)
                ) {
                    Text(text = "Ver detalles", color = AzulAccion)
                }

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = AzulAccion),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "Continuar", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE3F2FD), shape = RoundedCornerShape(8.dp))
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "ℹ️ Sigue practicando y construye grandes aplicaciones con Compose.",
                    color = Color(0xFF0D47A1),
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showSystemUi = true)
@Composable
fun PantallaPanelPreview() {
    PantallaPanel()
}


