package com.example.capitulos

// Imports de estrutura Scaffold, TopAppBar, FAB, Snackbar e corrotinas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ManualComposeTheme
import kotlinx.coroutines.launch

// Autoriza TopAppBar no Material 3 (VERIFICAR: status experimental na versão do BOM usada)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Cap08ScaffoldBarra() {
    var totalMetas by remember { mutableIntStateOf(3) }
    // SnackbarHostState controla a fila de mensagens; rememberCoroutineScope dispara showSnackbar sem travar a tela
    val snackbarState = remember { SnackbarHostState() }
    val escopo = rememberCoroutineScope()

    // Surface delimita o exemplo dentro da vitrine; em uma tela própria do app, use Scaffold diretamente em tela cheia
    Surface(
        modifier = Modifier.fillMaxWidth().height(360.dp).padding(16.dp),
        shadowElevation = 3.dp
    ) {
        Scaffold(
            topBar = { TopAppBar(title = { Text("MetaFoco") }) },
            snackbarHost = { SnackbarHost(snackbarState) },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        val proximoTotal = totalMetas + 1
                        totalMetas = proximoTotal
                        escopo.launch { snackbarState.showSnackbar("Meta #$proximoTotal adicionada!") }
                    }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Nova meta")
                }
            }
        ) { innerPadding ->
            // Aplicar innerPadding evita que o conteúdo central fique atrás da TopAppBar ou da Snackbar
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Metas cadastradas: $totalMetas", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap08Preview() {
    ManualComposeTheme {
        Cap08ScaffoldBarra()
    }
}
