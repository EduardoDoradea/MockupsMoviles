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

class Ejemplo6 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pantalla6()
        }
    }
}

@Preview
@Composable
fun Pantalla6(

) {
    val GradienteFondo = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF2D3561),
            Color(0xFF1A472A)
        )
    )

    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GradienteFondo)
            .padding(12.dp)
    ) {
        Text(
            "Mi Banco",
            fontSize = 24.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier
                .padding(18.dp)
                .fillMaxWidth()
                .height(150.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ){
                Text("Saldo disponible",
                    fontSize = 16.sp,
                    color = Color.White.copy(alpha = 0.7f))

                Spacer(modifier = Modifier.height(12.dp))

                Text("$ 7,777.77",
                    fontSize = 32.sp,
                    color = Color.White.copy(alpha = 0.9f))

                Spacer(modifier = Modifier.height(12.dp))

                Text("**** **** **** 6378",
                    fontSize = 16.sp,
                    color = Color.White.copy(alpha = 0.7f))
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text("Ultimas transacciones",
            fontSize = 18.sp,
            color = Color.White)

        Spacer(modifier = Modifier.height(14.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ){
            transaccion("Compra", "Hoy", "+$120.00")
            transaccion("Deposito", "Ayer", "-$80.00")
            transaccion("Pago de servicios", "5 Dias", "+$100.00")
        }

    }
}

@Composable
fun transaccion(tipoTran: String, fecha: String, monto: String){
    Card(
        modifier = Modifier
            .padding(18.dp)
            .fillMaxWidth()
            .height(75.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.2f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween

        ){
            Column{
                Text(tipoTran,
                    fontSize = 20.sp,
                    color = Color.White)

                Text(fecha,
                    fontSize = 16.sp,
                    color = Color.Gray)
            }

            Text(monto,
                color = if(monto.contains("+")) Color(0xFF66ff33)
                else Color(0xFF000000),
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp)
        }
    }
}
