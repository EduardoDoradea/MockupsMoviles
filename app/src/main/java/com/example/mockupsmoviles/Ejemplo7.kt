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
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.ui.AbsoluteAlignment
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

class Ejemplo7 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pantalla7()
        }
    }
}


@Preview
@Composable
fun Pantalla7(

) {
    val GradienteFondo = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF6B6B),
            Color(0xFFFF9A44),
            Color(0xFFFFCE44)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GradienteFondo)
            .padding(18.dp)
    ) {

        Text(
            "Food Delivery",
            fontSize = 24.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Recomendaciones("Popular")
            Recomendaciones("Pizza")
            Recomendaciones("Sushi")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column {
            menu("\uD83C\uDF55", "Pizza", 29.99)
            menu("\uD83C\uDF63", "Sushi", 34.99)
            menu("\uD83C\uDF54", "Hamburguesa", 19.99)
        }
    }
}

@Composable
fun Recomendaciones(comidas: String) {
    Card(
        modifier = Modifier
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.3f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            comidas,
            fontSize = 16.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun menu(emoji: String, titulo: String, precio: Double) {

    Card(
        modifier = Modifier
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(12.dp)
    ){

        Row(
            modifier = Modifier
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){

            Box(
                modifier = Modifier
                    .size(150.dp, 100.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    emoji,
                    fontWeight = FontWeight.Bold,
                    fontSize = 42.sp
                )
            }

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = AbsoluteAlignment.Right
            ){
                Text(titulo,
                    fontSize = 16.sp,
                    color = Color.LightGray)

                Spacer(modifier = Modifier.height(16.dp))

                Text("$" + precio.toString())
            }

        }
    }
}