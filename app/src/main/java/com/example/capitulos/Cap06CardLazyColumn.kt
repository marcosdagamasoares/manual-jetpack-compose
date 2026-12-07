package com.example.capitulos

// Imports de lista preguiçosa (LazyColumn/items), cartões Material 3 e estado reativo
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ListItem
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

// Modelo imutável com 'id' único usado como chave da LazyColumn
private data class MetaSimples(val id: Int, val titulo: String, val feita: Boolean)

@Composable
fun Cap06CardLazyColumn() {
    // Lista imutável em estado: para alterar um item, geramos uma nova lista com map/copy
    var metas by remember {
        mutableStateOf(
            listOf(
                MetaSimples(1, "Ler capítulo de LazyColumn", true),
                MetaSimples(2, "Beber 2 litros de água", false),
                MetaSimples(3, "Praticar Kotlin por 30 min", false),
                MetaSimples(4, "Revisar código no Android Studio", false)
            )
        )
    }

    // height(290.dp) limita a amostra na tela hospedeira; contentPadding evita cortar a sombra dos cartões ao rolar
    LazyColumn(
        modifier = Modifier.fillMaxWidth().height(290.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // key = { it.id } identifica cada item de forma única para preservar o estado e recompor apenas o cartão alterado
        items(items = metas, key = { it.id }) { meta ->
            // Tornar o cartão clicável facilita o toque sem exigir precisão milimétrica no Checkbox
            ElevatedCard(
                onClick = {
                    metas = metas.map { if (it.id == meta.id) it.copy(feita = !meta.feita) else it }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                ListItem(
                    headlineContent = { Text(meta.titulo) },
                    supportingContent = { Text(if (meta.feita) "Concluída" else "Em aberto") },
                    trailingContent = {
                        Checkbox(
                            checked = meta.feita,
                            onCheckedChange = { marcada ->
                                metas = metas.map { if (it.id == meta.id) it.copy(feita = marcada) else it }
                            }
                        )
                    }
                )
            }
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap06Preview() {
    ManualComposeTheme {
        Cap06CardLazyColumn()
    }
}
