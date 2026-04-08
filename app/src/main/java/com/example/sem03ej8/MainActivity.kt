package com.example.sem03ej8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sem03ej8.ui.theme.Sem03ej8Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(modifier = Modifier.fillMaxSize()) {
                BusinessCard()
        }
    }
}

@Composable
fun InfoPersona(nombre: String, titulo: String, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        val imagen = painterResource(R.drawable.sonic)
        Image(
            painter = imagen,
            contentDescription = null,
            modifier = Modifier.size(100.dp).background(Color(0xFF073042))
        )
        Text(
            text = nombre,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp)
        )
        Text(
            text = titulo,
            color = Color(0xFF3DDC84),
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun LineaContacto(icono: ImageVector, texto: String) {
    Row(
        modifier = Modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = Color(0xFF3DDC84),
            modifier = Modifier.padding(end = 16.dp)
        )
        Text(text = texto)
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD2E8D4)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        InfoPersona(
            nombre = "Ultimate Lifeform",
            titulo = "Ingenieria de Software"
        )
        Column(modifier = Modifier.padding(bottom = 32.dp)) {
            LineaContacto(Icons.Default.Phone, "+51 123 456 789")
            LineaContacto(Icons.Default.Share, "@UltimateShadow")
            LineaContacto(Icons.Default.Email, "ShadHeg@tecsup.edu.pe")
        }
    }
}

@Preview(showBackground = true)
@Composable
    fun GreetingPreview() {
        Sem03ej8Theme {
            BusinessCard()
        }
    }
}