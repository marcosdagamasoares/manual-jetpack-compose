package com.example.capitulos

// Imports de layout, lista preguiçosa, Material 3, corrotinas e Room (DAO direto)
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dados.MetaEntity
import com.example.dados.MetaFocoDatabase
import com.example.ui.theme.ManualComposeTheme
import kotlinx.coroutines.launch

@Composable
fun Cap13RoomBancoLocal() {
    if (LocalInspectionMode.current) {
        val amostra = listOf(MetaEntity(1, "Exemplo no Room", "Estudos", true))
        ConteudoRoomBasicoUi(metas = amostra, aoAdicionar = {}, aoAlternar = {}, aoRemover = {})
        return
    }

    val context = LocalContext.current
    // Obtém o DAO direto do singleton apenas neste primeiro contato (no Cap. 14 isolaremos via Repository e ViewModel)
    val dao = remember { MetaFocoDatabase.obter(context).metaDao() }
    val escopo = rememberCoroutineScope()
    val metas by dao.observarTodas().collectAsStateWithLifecycle(initialValue = emptyList())

    ConteudoRoomBasicoUi(
        metas = metas,
        aoAdicionar = { titulo ->
            escopo.launch { dao.inserir(MetaEntity(titulo = titulo.trim(), categoria = "Estudos")) }
        },
        aoAlternar = { meta ->
            escopo.launch { dao.atualizar(meta.copy(feita = !meta.feita)) }
        },
        aoRemover = { id ->
            escopo.launch { dao.excluirPorId(id) }
        }
    )
}

@Composable
private fun ConteudoRoomBasicoUi(
    metas: List<MetaEntity>,
    aoAdicionar: (String) -> Unit,
    aoAlternar: (MetaEntity) -> Unit,
    aoRemover: (Int) -> Unit
) {
    var texto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Gravar no Room") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = {
                    if (texto.isNotBlank()) {
                        aoAdicionar(texto)
                        texto = ""
                    }
                },
                enabled = texto.isNotBlank()
            ) {
                Text("Salvar")
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth().height(250.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items = metas, key = { it.id }) { meta ->
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    ListItem(
                        headlineContent = { Text(meta.titulo) },
                        supportingContent = { Text("ID #${meta.id} • ${meta.categoria}") },
                        leadingContent = {
                            Checkbox(checked = meta.feita, onCheckedChange = { aoAlternar(meta) })
                        },
                        trailingContent = {
                            IconButton(onClick = { aoRemover(meta.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Excluir")
                            }
                        }
                    )
                }
            }
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap13Preview() {
    ManualComposeTheme {
        Cap13RoomBancoLocal()
    }
}
