package com.example.capitulos

// Imports de grade preguiçosa (LazyVerticalGrid), ícones de categoria e cartões Material 3
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ManualComposeTheme

private data class PainelCategoria(val nome: String, val metas: Int, val icone: ImageVector)

@Composable
fun Cap07LazyVerticalGrid() {
    // Os ícones MenuBook, Work e Timer vêm da biblioteca material-icons-extended configurada no Cap. 0
    val categorias = remember {
        listOf(
            PainelCategoria("Estudos", 4, Icons.Default.MenuBook),
            PainelCategoria("Saúde", 3, Icons.Default.Favorite),
            PainelCategoria("Trabalho", 5, Icons.Default.Work),
            PainelCategoria("Foco", 2, Icons.Default.Timer)
        )
    }
    var selecionada by remember { mutableStateOf("Estudos") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Categoria em foco: $selecionada", style = MaterialTheme.typography.titleMedium)

        // GridCells.Fixed(2) divide a largura igualmente em 2 colunas; height(250.dp) delimita a amostra
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxWidth().height(250.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(items = categorias, key = { it.nome }) { cat ->
                val ativo = (cat.nome == selecionada)
                Card(
                    onClick = { selecionada = cat.nome },
                    // Define containerColor e contentColor juntos para garantir contraste legível no estado ativo
                    colors = CardDefaults.cardColors(
                        containerColor = if (ativo) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                        contentColor = if (ativo) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Ícone decorativo (contentDescription = null), pois Text(cat.nome) logo abaixo já descreve o cartão
                        Icon(
                            imageVector = cat.icone,
                            contentDescription = null,
                            tint = if (ativo) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        )
                        Text(cat.nome, style = MaterialTheme.typography.titleMedium)
                        Text("${cat.metas} metas", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap07Preview() {
    ManualComposeTheme {
        Cap07LazyVerticalGrid()
    }
}
