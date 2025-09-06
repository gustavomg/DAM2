package com.example.spaceexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun DataScreenMock() {
    var launchName by remember { mutableStateOf("Cargando...") }
    var launchDate by remember { mutableStateOf("") }
    var launchDetails by remember { mutableStateOf("") }

    // Simulamos la carga de datos con un pequeño delay
    LaunchedEffect(Unit) {
        delay(1000) // 1 segundo para simular petición
        launchName = "Artemis I"
        launchDate = "2025-12-03T12:00:00Z"
        launchDetails = "Primera misión tripulada del programa Artemis hacia la Luna."
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(" Último lanzamiento (Simulado)", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Text("Nombre: $launchName", fontSize = 18.sp)
        Text("Fecha: $launchDate", fontSize = 18.sp)
        Text("Detalles: $launchDetails", fontSize = 16.sp)
    }
}