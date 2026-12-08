package com.example.navost

// IMPORTANTE: conserva la primera línea "package ..." que tenga TU proyecto.
// Borra todo lo demás de tu MainActivity.kt y pega este código debajo de tu línea package.

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "inicio") {

        // Pantalla 1: envía nombre y edad
        composable("inicio") {
            PantallaInicio { nombre, edad ->
                navController.navigate("perfil/$nombre/$edad")
            }
        }

        // Pantalla 2: recibe nombre (String) y edad (Int)
        composable(
            route = "perfil/{nombre}/{edad}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("edad") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val edad = backStackEntry.arguments?.getInt("edad") ?: 0
            PantallaPerfil(
                nombre = nombre,
                edad = edad,
                onRegresar = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun PantallaInicio(onIrAPerfil: (String, Int) -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    val edadNumero = edad.toIntOrNull()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pantalla de Inicio", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it.filter { c -> c.isLetter() } },
            label = { Text("Nombre (una palabra)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = edad,
            onValueChange = { edad = it.filter { c -> c.isDigit() } },
            label = { Text("Edad") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { onIrAPerfil(nombre, edadNumero ?: 0) },
            enabled = nombre.isNotBlank() && edadNumero != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ir al perfil")
        }
    }
}

@Composable
fun PantallaPerfil(nombre: String, edad: Int, onRegresar: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pantalla de Perfil", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        Text("Nombre recibido: $nombre", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text("Edad recibida: $edad años", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onRegresar) {
            Text("Regresar")
        }
    }
}