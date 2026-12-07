package com.example.capitulos

// Imports de layout, botões Material 3, ícones e estado reativo
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ManualComposeTheme

@Composable
fun Cap03BotaoIcone() {
    // remember mantém o valor entre recomposições; mutableIntStateOf avisa o Compose quando muda
    var concluidas by remember { mutableIntStateOf(0) }

    // spacedBy(12.dp) aplica espaçamento uniforme entre todos os filhos sem precisar de vários Spacers
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Metas concluídas hoje: $concluidas", style = MaterialTheme.typography.titleMedium)

        // Button preenchido representa a ação principal da tela
        Button(
            onClick = { concluidas++ },
            modifier = Modifier.fillMaxWidth()
        ) {
            // contentDescription = null porque o texto ao lado já descreve a ação para leitores de tela
            Icon(Icons.Default.Check, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Concluir Meta")
        }

        // OutlinedButton representa uma ação secundária e só fica ativo quando há metas concluídas
        OutlinedButton(
            onClick = { concluidas = 0 },
            enabled = concluidas > 0,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reiniciar Dia")
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap03Preview() {
    ManualComposeTheme {
        Cap03BotaoIcone()
    }
}
