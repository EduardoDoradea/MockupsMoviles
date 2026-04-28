package com.example.mockupsmoviles


import android.graphics.Paint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

class Ejemplo4 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pantalla4()
        }
    }
}

@Preview
@Composable
fun Pantalla4(

) {

    val GradienteFondo = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF5FC982),
            Color(0xFF53B4D8),
            Color(0xFF489BFC)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GradienteFondo)
            .padding(18.dp)
    ){
        Text("Mis Notas",
            fontSize = 32.sp,
            color = Color.White)

        Spacer(modifier = Modifier.height(16.dp))

        Apuntes("Tarea1", "Hacer tarea de programacion...")
        Apuntes("Tarea2", "Hacer tarea de programacion...")
        Apuntes("Tarea3", "Hacer tarea de programacion...")
        Apuntes("Tarea4", "Hacer tarea de programacion...")

    }
}

@Composable
fun Apuntes(titulo: String, nota: String){
    Card(
        modifier = Modifier
            .padding(16.dp)
            .background(Color.White, RoundedCornerShape(12.dp))
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        )
        {
            Text(titulo,
                color = Color.DarkGray,
                fontSize = 18.sp)

            Spacer(modifier = Modifier.height(14.dp))

            Text(nota,
                color = Color.Gray,
                fontSize = 16.sp)
        }
    }
}

