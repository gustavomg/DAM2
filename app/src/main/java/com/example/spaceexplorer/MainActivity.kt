package com.example.spaceexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spaceexplorer.ui.screens.DataScreen
import com.example.spaceexplorer.ui.screens.DataScreenMock
import com.example.spaceexplorer.ui.screens.FavoritesScreen
import com.example.spaceexplorer.ui.screens.MissionsScreen
import com.example.spaceexplorer.ui.screens.SensorsScreen
import com.example.spaceexplorer.ui.theme.SpaceExplorerTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                NavHost(
                    navController = navController,
                    startDestination = "menu"
                ) {
                    composable("menu") { MainMenu(navController) }
                    composable("missions") { MissionsScreen() }
                    composable("sensors") { SensorsScreen() }
                    composable("data") { DataScreen() }
                    composable("favorites") { FavoritesScreen() }
                }
            }
        }
    }
}


@Composable

fun MainMenu(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = " Space Explorer",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { navController.navigate("missions") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Text(" Misiones Espaciales")
        }

        Button(
            onClick = { navController.navigate("sensors") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Text(" Sensores de Navegación")
        }

        Button(
            onClick = { navController.navigate("data") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Text(" Datos desde Internet")
        }

        Button(
            onClick = { navController.navigate("favorites") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Text(" Misiones Favoritas")
        }
    }
}