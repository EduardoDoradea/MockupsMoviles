package com.example.mockupsmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

class Ejemplo5 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pantalla5()
        }
    }
}

@Preview
@Composable
fun Pantalla5(

) {
    val GradienteFondo = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFA0B5EB),
            Color(0xFFEA52F8),
            Color(0xFF0066FF)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GradienteFondo),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(75.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            "Eduardo Doradea 4406",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Text(
            "@Azed",
            fontSize = 14.sp,
            color = Color.White
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DataPerfil("1.2K", "Seguidores")
            DataPerfil("342", "Seguidos")
            DataPerfil("89", "Fotos")
        }

        Column(

        ){
            Opciones("Editar perfil.", "✍\uD83C\uDFFB")
            Opciones("Configuraciones.", "⚙\uFE0F")
            Opciones("Notificaciones.", "\uD83D\uDD14")
            Opciones("Cerrar sesion.", "\uD83D\uDEAA")
        }
    }
}

@Composable
fun DataPerfil(numDato: String, subtitulo: String) {

    Card(
        modifier = Modifier
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.2f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                numDato,
                color = Color.White,
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(subtitulo,
                color = Color.White,
                fontSize = 16.sp)
        }
    }
}

@Composable
fun Opciones(texto: String, emoji: String) {

    Card(
        modifier = Modifier
            .padding(16.dp)
            .size(300.dp, 60.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.4f)
        ),
        shape = RoundedCornerShape(12.dp)
    ){
        Box(
            modifier = Modifier
                .padding(16.dp)
        ){
            Text(emoji + texto,
                fontSize = 24.sp,
                color = Color.White,
                textAlign = TextAlign.Center,)
        }
    }
}
