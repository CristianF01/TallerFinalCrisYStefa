package com.example.tallerfinal.ui.about

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text


class AboutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AboutScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Acerca de la App") })
        }
    ) { padding ->
        Text(
            text = "📖 Mi Diario Digital\n\n" +
                    "Esta app fue desarrollada en Kotlin con Room, Retrofit y Jetpack Compose.\n" +
                    "Aquí mostramos un ejemplo de Intent para navegar entre pantallas.",
            modifier = Modifier.padding(padding).padding(16.dp)
        )
    }
}
