package com.example.kmpnavigationapp

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource

import androidx.compose.foundation.layout.Arrangement

import kmpnavigationapp.composeapp.generated.resources.Res
import kmpnavigationapp.composeapp.generated.resources.compose_multiplatform

sealed class Tela (val route: String) {
    object Listagem : Tela("listagem")
    object Detalhes : Tela("detalhes/{dispositivo}")
}

@Composable
fun App() {
    val navController = rememberNavController()

    MaterialTheme {
        NavHost(
            navController = navController,
            startDestination = "listagem"
        ) {
            composable("listagem") {
                TelaListagem(onNavegar = { nome ->
                    navController.navigate("detalhes/$nome")
                })
            }
            composable("detalhes/{dispositivo}") { backStackEntry ->
                val nome = backStackEntry.arguments?.getString("dispositivo") ?: "Desconhecido"

                TelaDetalhes(
                    nomeCelular = nome,
                    onVoltar = { navController.popBackStack() }
                )
            }
        }
    }
}

//Tela 1!!! listagem

@Composable
fun TelaListagem(onNavegar: (String) -> Unit) {
    val aparelhos = listOf(
        "Galaxy S24",
        "iPhone 15",
        "Pixel 8",
    )
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("Catálogo de Dispositivos", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        //lista itens
        LazyColumn {
            items(aparelhos) { aparelho ->
                Button(
                    onClick = { onNavegar(aparelho) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Text(aparelho)
                }
            }
        }
    }
}

//Tela 2!! detalhes

@Composable
fun TelaDetalhes(nomeCelular: String, onVoltar: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Você selecionou o: ", style = MaterialTheme.typography.titleLarge)

        Text(
            text = nomeCelular,
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}