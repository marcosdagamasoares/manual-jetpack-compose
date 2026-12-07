package com.example.capitulos

// Imports de layout, campo de texto Material 3 e gerenciamento de estado em String
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ManualComposeTheme

@Composable
fun Cap04CampoTexto() {
    // Guarda o que o usuário está digitando no momento e a última meta confirmada
    var novaMeta by remember { mutableStateOf("") }
    var metaSalva by remember { mutableStateOf("Nenhuma meta salva ainda.") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Campo de texto controlado pelo estado: exibe 'novaMeta' e atualiza a cada tecla em onValueChange
        OutlinedTextField(
            value = novaMeta,
            onValueChange = { novaMeta = it },
            label = { Text("Nova meta do dia") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // enabled = novaMeta.isNotBlank() bloqueia o botão se o campo estiver vazio ou só com espaços
        Button(
            onClick = {
                metaSalva = "Meta salva: ${novaMeta.trim()}"
                novaMeta = ""
            },
            enabled = novaMeta.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar Meta")
        }

        Text(text = metaSalva, style = MaterialTheme.typography.bodyLarge)
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap04Preview() {
    ManualComposeTheme {
        Cap04CampoTexto()
    }
}
