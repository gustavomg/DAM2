package com.example.spaceexplorer.ui.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.example.spaceexplorer.data.AppDatabase
import com.example.spaceexplorer.data.FavoriteMission
import kotlinx.coroutines.launch

@Composable
fun FavoritesScreen() {
    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val dao = db.favoriteMissionDao()

    var missions by remember { mutableStateOf(listOf<FavoriteMission>()) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {
            missions = dao.getAll()
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Misiones Favoritas", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(missions) { mission ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Text(mission.name, modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}
