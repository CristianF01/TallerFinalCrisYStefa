package com.example.tallerfinal.ui

import com.example.tallerfinal.network.RetrofitHelper
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import com.example.tallerfinal.ui.about.AboutActivity
import com.example.tallerfinal.utils.leerJsonDesdeAssets
import com.example.tallerfinal.utils.EntradaJson

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.tallerfinal.data.EntradaDiarioEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    viewModel: EntradaViewModel = viewModel()
) {
    val context = LocalContext.current

    val entradas by viewModel.entradas.collectAsState()
    var mostrandoFormulario by remember { mutableStateOf(false) }

    // 🌤 Clima: ciudad, texto e ícono
    var ciudad by remember { mutableStateOf("Bogota") }
    var climaTexto by remember { mutableStateOf("Clima no consultado") }
    var iconoClimaUrl by remember { mutableStateOf("") }
    var consultarClima by remember { mutableStateOf(false) }

    // 📂 Entradas JSON
    val entradasJson = remember { mutableStateOf(emptyList<EntradaJson>()) }

    if (consultarClima) {
        LaunchedEffect(ciudad) {
            try {
                val apiKey = "be9fb8e85b792e44701641cbbe40ebbb"
                val response = RetrofitHelper.instancia.obtenerClima(ciudad, apiKey)

                climaTexto = "Clima en ${response.name}: ${response.main.temp}°C"

                if (!response.weather.isNullOrEmpty()) {
                    val iconCode = response.weather.first().icon
                    iconoClimaUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"
                } else {
                    iconoClimaUrl = ""
                }

            } catch (e: Exception) {
                climaTexto = "Error: ${e.message}"
                iconoClimaUrl = ""
            }
            consultarClima = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Diario Digital") },
                actions = {
                    IconButton(onClick = onToggleTheme) {
                        Text(if (isDarkTheme) "☀️" else "🌙")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrandoFormulario = !mostrandoFormulario }) {
                Text(if (mostrandoFormulario) "-" else "+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            // 🌆 Campo de ciudad
            OutlinedTextField(
                value = ciudad,
                onValueChange = { ciudad = it },
                label = { Text("Ciudad") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ☁️ Botón clima
            Button(onClick = { consultarClima = true }) {
                Text("Consultar clima")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 🌡 Texto del clima
            Text(climaTexto)

            // 🖼️ Icono del clima
            if (iconoClimaUrl.isNotEmpty()) {
                AsyncImage(
                    model = iconoClimaUrl,
                    contentDescription = "Icono del clima",
                    modifier = Modifier
                        .size(64.dp)
                        .padding(top = 8.dp)
                )
            }

            // ✍️ Formulario
            if (mostrandoFormulario) {
                AddEntryScreen { nuevaEntrada ->
                    viewModel.insertarEntrada(nuevaEntrada)
                    mostrandoFormulario = false
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Intent: abrir AboutActivity
            Button(onClick = {
                val intent = Intent(context, AboutActivity::class.java)
                context.startActivity(intent)
            }) {
                Text("Abrir pantalla About (Intent)")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 🔹 JSON: cargar archivo desde assets
            Button(onClick = {
                entradasJson.value = leerJsonDesdeAssets(context)
            }) {
                Text("Cargar entradas desde JSON")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 🔹 Mostrar entradas del JSON
            if (entradasJson.value.isNotEmpty()) {
                Text("Entradas desde JSON:", style = MaterialTheme.typography.headlineSmall)
                LazyColumn {
                    items(entradasJson.value) { entrada ->
                        Card(modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth()) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(entrada.titulo, style = MaterialTheme.typography.titleMedium)
                                Text(entrada.fecha, style = MaterialTheme.typography.bodySmall)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(entrada.contenido, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 📋 Entradas desde la base de datos
            Text("Entradas guardadas", style = MaterialTheme.typography.headlineSmall)
            LazyColumn {
                items(entradas) { entrada ->
                    Card(modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(entrada.titulo, style = MaterialTheme.typography.titleMedium)
                            Text(entrada.fecha, style = MaterialTheme.typography.bodySmall)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(entrada.contenido, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
