package com.example.capitulos

// Imports de layout, lista preguiçosa, Material 3, AndroidViewModel, StateFlow e camada de dados
import android.app.Application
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dados.MetaEntity
import com.example.dados.MetaFocoDatabase
import com.example.dados.MetaRepository
import com.example.ui.theme.ManualComposeTheme
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// AndroidViewModel fornece 'app' para obter o singleton do banco sem guardar referência à Activity
class Cap14MetaViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = MetaRepository(MetaFocoDatabase.obter(app).metaDao())

    // stateIn converte o Flow do Repository em StateFlow; WhileSubscribed(5000) mantém ativo por 5s após saída da tela
    val metas: StateFlow<List<MetaEntity>> = repo.metas.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        viewModelScope.launch { repo.semearSeVazio() }
    }

    fun adicionar(titulo: String) {
        viewModelScope.launch { repo.adicionar(titulo, "Estudos") }
    }

    fun alternar(meta: MetaEntity) {
        viewModelScope.launch { repo.alternar(meta) }
    }

    fun remover(id: Int) {
        viewModelScope.launch { repo.remover(id) }
    }
}

@Composable
fun Cap14RepositoryViewModel() {
    if (LocalInspectionMode.current) {
        val amostra = listOf(MetaEntity(1, "Exemplo via Repository", "Estudos", true))
        ConteudoRepositoryUi(metas = amostra, aoAdicionar = {}, aoAlternar = {}, aoRemover = {})
        return
    }

    val vm: Cap14MetaViewModel = viewModel()
    val metas by vm.metas.collectAsStateWithLifecycle()

    ConteudoRepositoryUi(
        metas = metas,
        aoAdicionar = { vm.adicionar(it) },
        aoAlternar = { vm.alternar(it) },
        aoRemover = { vm.remover(it) }
    )
}

@Composable
private fun ConteudoRepositoryUi(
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
                label = { Text("Nova meta via Repository") },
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

        // height(250.dp) delimita a lista na vitrine rolável; em tela dedicada use Modifier.weight(1f)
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
private fun Cap14Preview() {
    ManualComposeTheme {
        Cap14RepositoryViewModel()
    }
}
