package com.example.spaceexplorer.ui.screens



import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.spaceexplorer.data.AppDatabase
import com.example.spaceexplorer.data.FavoriteMission

@Composable
fun MissionsScreen() {
    val missions = listOf("Apollo 11", "Voyager 1", "Curiosity Rover", "Artemis I")
    var selectedMission by remember { mutableStateOf<String?>(null) }
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Misiones Espaciales",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Lista de misiones
        missions.forEach { mission ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable {
                        selectedMission = mission
                        showDialog = true
                    },
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Text(
                    text = mission,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }

    // AlertDialog simple
    if (showDialog && selectedMission != null) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                val db = AppDatabase.getDatabase(LocalContext.current)
                val dao = db.favoriteMissionDao()

                LaunchedEffect(selectedMission) {
                    selectedMission?.let {
                        dao.insert(FavoriteMission(name = it))
                    }
                }

                TextButton(onClick = {
                    showDialog = false
                    // Aquí en futuras partes guardaremos en favoritos
                }) {
                    Text("Guardar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            },
            title = { Text("Añadir a favoritos") },
            text = { Text("¿Quieres guardar ${selectedMission} como favorita?") }
        )
    }
}