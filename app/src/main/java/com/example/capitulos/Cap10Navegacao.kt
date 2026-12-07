package com.example.capitulos

// Imports de layout, barra inferior Material 3 e Navigation Compose
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.theme.ManualComposeTheme

// Centraliza os nomes das rotas para evitar strings soltas e erros de digitação
private object Rotas {
    const val METAS = "metas"
    const val PAINEL = "painel"
}

@Composable
fun Cap10Navegacao() {
    val navController = rememberNavController()
    // Observa diretamente a pilha do NavHost para saber a aba selecionada sem estado paralelo
    val entradaAtual by navController.currentBackStackEntryAsState()
    val destinoAtual = entradaAtual?.destination?.route ?: Rotas.METAS

    // Surface apenas emoldura a demonstração na vitrine; em tela dedicada use Scaffold diretamente
    Surface(
        modifier = Modifier.fillMaxWidth().height(320.dp).padding(16.dp),
        shadowElevation = 3.dp
    ) {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = (destinoAtual == Rotas.METAS),
                        onClick = {
                            navController.navigate(Rotas.METAS) {
                                // Volta até o destino inicial preservando o estado da aba e sem duplicar na pilha
                                popUpTo(Rotas.METAS) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Metas") },
                        label = { Text("Metas") }
                    )
                    NavigationBarItem(
                        selected = (destinoAtual == Rotas.PAINEL),
                        onClick = {
                            navController.navigate(Rotas.PAINEL) {
                                popUpTo(Rotas.METAS) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Default.GridView, contentDescription = "Painel") },
                        label = { Text("Painel") }
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Rotas.METAS,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Rotas.METAS) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Tela 1: Lista de Metas", style = MaterialTheme.typography.titleMedium)
                    }
                }
                composable(Rotas.PAINEL) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Tela 2: Painel de Conquistas", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap10Preview() {
    ManualComposeTheme {
        Cap10Navegacao()
    }
}
