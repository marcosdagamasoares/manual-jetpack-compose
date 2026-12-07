package com.example.capitulos

// Imports de layout, janelas modais (AlertDialog e ModalBottomSheet) e estado
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ManualComposeTheme

// Autoriza ModalBottomSheet no Material 3 (VERIFICAR: status experimental na versão do BOM usada)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Cap09DialogModalSheet() {
    // No Compose declarativo, modais entram e saem da tela conforme variáveis booleanas
    var abrirDialogo by remember { mutableStateOf(false) }
    var abrirSheet by remember { mutableStateOf(false) }
    var tituloInput by remember { mutableStateOf("") }
    var ultimaAcao by remember { mutableStateOf("Escolha um dos modais acima.") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = { abrirDialogo = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Nova Meta (AlertDialog)")
        }
        FilledTonalButton(onClick = { abrirSheet = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Opções da Meta (ModalBottomSheet)")
        }
        Text(text = ultimaAcao, style = MaterialTheme.typography.bodyLarge)
    }

    if (abrirDialogo) {
        AlertDialog(
            onDismissRequest = {
                tituloInput = ""
                abrirDialogo = false
            },
            title = { Text("Criar nova meta") },
            text = {
                OutlinedTextField(
                    value = tituloInput,
                    onValueChange = { tituloInput = it },
                    label = { Text("Título") },
                    singleLine = true
                )
            },
            confirmButton = {
                // Só habilita 'Adicionar' quando existe texto válido digitado
                TextButton(
                    onClick = {
                        ultimaAcao = "Meta criada: ${tituloInput.trim()}"
                        tituloInput = ""
                        abrirDialogo = false
                    },
                    enabled = tituloInput.isNotBlank()
                ) {
                    Text("Adicionar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tituloInput = ""
                        abrirDialogo = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }

    if (abrirSheet) {
        ModalBottomSheet(onDismissRequest = { abrirSheet = false }) {
            // navigationBarsPadding() evita que o último botão encoste na barra de gestos do Android
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Ações rápidas", style = MaterialTheme.typography.titleMedium)
                Button(
                    onClick = {
                        ultimaAcao = "Ação: Meta concluída!"
                        abrirSheet = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Marcar como Concluída")
                }
                OutlinedButton(
                    onClick = { abrirSheet = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Fechar Menu")
                }
            }
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap09Preview() {
    ManualComposeTheme {
        Cap09DialogModalSheet()
    }
}
