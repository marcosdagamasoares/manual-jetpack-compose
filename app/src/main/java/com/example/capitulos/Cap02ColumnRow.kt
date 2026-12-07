package com.example.capitulos

// Imports de containers (Column, Row, Spacer), ícones e componentes Material 3
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ManualComposeTheme

@Composable
fun Cap02ColumnRow() {
    // Empilha os elementos da meta de cima para baixo ocupando a largura disponível
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Estudar Jetpack Compose", style = MaterialTheme.typography.titleMedium)

        // Cria respiro vertical fixo de 6dp entre o título e a linha de horário
        Spacer(modifier = Modifier.height(6.dp))

        // Alinha ícone e texto lado a lado e os centraliza na mesma altura
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Schedule,
                contentDescription = "Horário",
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(6.dp))
            // Usa onSurfaceVariant para aplicar o tom secundário suave definido no tema
            Text(
                text = "Hoje • 19:00",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap02Preview() {
    ManualComposeTheme {
        Cap02ColumnRow()
    }
}
