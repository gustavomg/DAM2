package com.example.spaceexplorer.ui.screens



import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spaceexplorer.network.RetrofitInstance
import kotlinx.coroutines.launch

@Composable
fun DataScreen() {
    var launchName by remember { mutableStateOf("Cargando...") }
    var launchDate by remember { mutableStateOf("") }
    var launchDetails by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val launch = RetrofitInstance.api.getLatestLaunch()
                launchName = launch.name
                launchDate = launch.date
                launchDetails = launch.details ?: "Sin detalles disponibles"
            } catch (e: Exception) {
                launchName = "Error al cargar"
                launchDetails = e.message ?: "Error desconocido"
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Último lanzamiento SpaceX", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Text("Nombre: $launchName", fontSize = 18.sp)
        Text("Fecha: $launchDate", fontSize = 18.sp)
        Text("Detalles: $launchDetails", fontSize = 16.sp)
    }
}
