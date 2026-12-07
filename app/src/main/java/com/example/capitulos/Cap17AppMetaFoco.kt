package com.example.capitulos

// Imports de Android, animações, layouts e listas preguiçosas (LazyColumn e LazyVerticalGrid)
import android.app.Application
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import kotlin.math.roundToInt

// Imports do Material 3, ícones, estado Compose e corrotinas
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Imports de ViewModel, Lifecycle, Navigation Compose, dados (Room/DataStore) e tema
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dados.MetaEntity
import com.example.dados.MetaFocoDatabase
import com.example.dados.MetaRepository
import com.example.dados.PreferenciasMetaFoco
import com.example.ui.theme.ManualComposeTheme

// Centraliza as rotas da barra inferior para evitar strings soltas repetidas pelo código
private object RotasMetaFoco {
    const val METAS = "metas"
    const val PAINEL = "painel"
}

// ViewModel final que integra persistência Room e preferências DataStore
class MetaFocoFinalViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = MetaRepository(MetaFocoDatabase.obter(app).metaDao())

    // Converte o Flow do SQLite em StateFlow observado pela tela
    val metas: StateFlow<List<MetaEntity>> = repo.metas.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Inicia como null enquanto o DataStore lê o disco para evitar salto visual no Slider
    val minutosDiarios: StateFlow<Int?> = PreferenciasMetaFoco.observarMinutos(app).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    // Insere metas iniciais apenas quando o banco abre vazio pela primeira vez
    init {
        viewModelScope.launch { repo.semearSeVazio() }
    }

    fun adicionar(titulo: String, cat: String) {
        viewModelScope.launch { repo.adicionar(titulo, cat) }
    }

    fun alternar(meta: MetaEntity) {
        viewModelScope.launch { repo.alternar(meta) }
    }

    // Usado no Capítulo 18 para salvar o caminho do comprovante fotográfico no SQLite
    fun anexarFoto(meta: MetaEntity, caminho: String) {
        viewModelScope.launch { repo.anexarFoto(meta, caminho) }
    }

    fun remover(id: Int) {
        viewModelScope.launch { repo.remover(id) }
    }

    fun salvarMinutos(min: Int) {
        viewModelScope.launch { PreferenciasMetaFoco.salvarMinutos(getApplication(), min) }
    }
}

@Composable
fun Cap17AppMetaFoco() {
    // No @Preview do editor, usa dados de exemplo em memória sem abrir Room nem DataStore
    if (LocalInspectionMode.current) {
        val amostra = listOf(
            MetaEntity(1, "Ler manual Compose", "Estudos", true),
            MetaEntity(2, "Caminhar 20 min", "Saúde")
        )
        ConteudoFinalMetaFoco(
            metas = amostra,
            minutosDiarios = 30,
            aoAdicionar = { _, _ -> },
            aoAlternar = {},
            aoRemover = {},
            aoSalvarMinutos = {}
        )
        return
    }

    val vm: MetaFocoFinalViewModel = viewModel()
    val metas by vm.metas.collectAsStateWithLifecycle()
    val minutosSalvos by vm.minutosDiarios.collectAsStateWithLifecycle()
    // Aguarda a leitura inicial do DataStore (alguns ms) antes de desenhar o Slider
    val minutosDiarios = minutosSalvos ?: return

    ConteudoFinalMetaFoco(
        metas = metas,
        minutosDiarios = minutosDiarios,
        aoAdicionar = { titulo, cat -> vm.adicionar(titulo, cat) },
        aoAlternar = { vm.alternar(it) },
        aoRemover = { vm.remover(it) },
        aoSalvarMinutos = { vm.salvarMinutos(it) }
    )
}

// Autoriza TopAppBar, ModalBottomSheet (Material 3) e FlowRow (Foundation) nesta versão do BOM (VERIFICAR)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ConteudoFinalMetaFoco(
    metas: List<MetaEntity>,
    minutosDiarios: Int,
    aoAdicionar: (String, String) -> Unit,
    aoAlternar: (MetaEntity) -> Unit,
    aoRemover: (Int) -> Unit,
    aoSalvarMinutos: (Int) -> Unit,
    // Slot opcional para o Capítulo 18 adicionar foto/câmera dentro do ModalBottomSheet sem duplicar a tela
    conteudoExtraMeta: @Composable (MetaEntity, () -> Unit) -> Unit = { _, _ -> }
) {
    val navController = rememberNavController()
    // Observa a rota real da pilha para manter a barra inferior sincronizada até com o botão Voltar
    val entradaAtual by navController.currentBackStackEntryAsState()
    val abaAtiva = entradaAtual?.destination?.route ?: RotasMetaFoco.METAS

    val snackbarState = remember { SnackbarHostState() }
    val escopo = rememberCoroutineScope()

    val categorias = listOf("Estudos", "Saúde", "Trabalho")
    var filtroCat by remember { mutableStateOf<String?>(null) }
    var abrirDialogo by remember { mutableStateOf(false) }
    var metaSelecionada by remember { mutableStateOf<MetaEntity?>(null) }
    var novoTitulo by remember { mutableStateOf("") }
    var novaCategoria by remember { mutableStateOf("Estudos") }

    val taxa = if (metas.isEmpty()) 0f else metas.count { it.feita }.toFloat() / metas.size
    val progresso by animateFloatAsState(targetValue = taxa, label = "progresso_app")
    val visiveis = remember(metas, filtroCat) {
        if (filtroCat == null) metas else metas.filter { it.categoria == filtroCat }
    }

    // Scaffold em tela cheia (fillMaxSize) funciona diretamente na MainActivity e no @Preview
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text("MetaFoco • ${(progresso * 100).roundToInt()}%") }) },
        snackbarHost = { SnackbarHost(snackbarState) },
        floatingActionButton = {
            if (abaAtiva == RotasMetaFoco.METAS) {
                FloatingActionButton(onClick = { abrirDialogo = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Nova meta")
                }
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = (abaAtiva == RotasMetaFoco.METAS),
                    onClick = {
                        navController.navigate(RotasMetaFoco.METAS) {
                            popUpTo(RotasMetaFoco.METAS) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(Icons.Default.CheckCircle, contentDescription = null) },
                    label = { Text("Metas") }
                )
                NavigationBarItem(
                    selected = (abaAtiva == RotasMetaFoco.PAINEL),
                    onClick = {
                        navController.navigate(RotasMetaFoco.PAINEL) {
                            popUpTo(RotasMetaFoco.METAS) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(Icons.Default.GridView, contentDescription = null) },
                    label = { Text("Painel") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = RotasMetaFoco.METAS,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(RotasMetaFoco.METAS) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LinearProgressIndicator(
                        progress = { progresso },
                        modifier = Modifier.fillMaxWidth().height(8.dp)
                    )

                    // Verificação booleana exata evita depender de comparações aproximadas de Float
                    AnimatedVisibility(visible = metas.isNotEmpty() && metas.all { it.feita }) {
                        Text(
                            text = "Todas as metas concluídas!",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // FlowRow quebra para a próxima linha em telas estreitas sem cortar chips
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = (filtroCat == null),
                            onClick = { filtroCat = null },
                            label = { Text("Todas") }
                        )
                        categorias.forEach { cat ->
                            FilterChip(
                                selected = (filtroCat == cat),
                                onClick = { filtroCat = if (filtroCat == cat) null else cat },
                                label = { Text(cat) }
                            )
                        }
                    }

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        items(items = visiveis, key = { it.id }) { meta ->
                            ElevatedCard(
                                onClick = { metaSelecionada = meta },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                ListItem(
                                    headlineContent = { Text(meta.titulo) },
                                    supportingContent = {
                                        val legenda = if (meta.caminhoFoto != null) {
                                            "${meta.categoria} • Com foto"
                                        } else {
                                            meta.categoria
                                        }
                                        Text(legenda)
                                    },
                                    leadingContent = {
                                        Checkbox(
                                            checked = meta.feita,
                                            onCheckedChange = { aoAlternar(meta) }
                                        )
                                    },
                                    trailingContent = {
                                        IconButton(onClick = { metaSelecionada = meta }) {
                                            Icon(Icons.Default.MoreVert, contentDescription = "Ações")
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }

            composable(RotasMetaFoco.PAINEL) {
                // Estado local garante fluidez ao arrastar o Slider e grava no DataStore apenas ao soltar
                var valorSlider by remember(minutosDiarios) {
                    mutableFloatStateOf(minutosDiarios.toFloat())
                }

                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Resumo por Categoria", style = MaterialTheme.typography.titleMedium)

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        items(items = categorias, key = { it }) { cat ->
                            val totalCat = metas.count { it.categoria == cat }
                            val feitasCat = metas.count { it.categoria == cat && it.feita }
                            Card {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(cat, style = MaterialTheme.typography.titleMedium)
                                    Text("$feitasCat de $totalCat feitas", style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                        // Quarto cartão completa a grade 2x2 exibindo o consolidado geral
                        item(key = "total_geral") {
                            val feitasGeral = metas.count { it.feita }
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text("Total Geral", style = MaterialTheme.typography.titleMedium)
                                    Text("$feitasGeral de ${metas.size} feitas", style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }

                    Text(
                        text = "Foco diário (DataStore): ${valorSlider.roundToInt()} min",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Slider(
                        value = valorSlider,
                        onValueChange = { valorSlider = it },
                        onValueChangeFinished = { aoSalvarMinutos(valorSlider.roundToInt()) },
                        valueRange = 10f..90f
                    )
                }
            }
        }
    }

    if (abrirDialogo) {
        AlertDialog(
            onDismissRequest = {
                novoTitulo = ""
                abrirDialogo = false
            },
            title = { Text("Nova Meta") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = novoTitulo,
                        onValueChange = { novoTitulo = it },
                        label = { Text("Descrição") },
                        singleLine = true
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        categorias.forEach { cat ->
                            FilterChip(
                                selected = (novaCategoria == cat),
                                onClick = { novaCategoria = cat },
                                label = { Text(cat) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (novoTitulo.isNotBlank()) {
                            aoAdicionar(novoTitulo, novaCategoria)
                            escopo.launch { snackbarState.showSnackbar("Meta adicionada!") }
                            novoTitulo = ""
                            abrirDialogo = false
                        }
                    },
                    enabled = novoTitulo.isNotBlank()
                ) {
                    Text("Salvar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        novoTitulo = ""
                        abrirDialogo = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }

    metaSelecionada?.let { meta ->
        ModalBottomSheet(onDismissRequest = { metaSelecionada = null }) {
            // navigationBarsPadding evita que os botões fiquem atrás da barra de gestos do sistema
            Column(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(meta.titulo, style = MaterialTheme.typography.titleMedium)
                // Área de extensão onde o Capítulo 18 exibe a miniatura da foto e o botão de câmera
                conteudoExtraMeta(meta) { metaSelecionada = null }
                Button(
                    onClick = {
                        aoAlternar(meta)
                        metaSelecionada = null
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (meta.feita) "Reabrir Meta" else "Concluir Meta")
                }
                OutlinedButton(
                    onClick = {
                        aoRemover(meta.id)
                        metaSelecionada = null
                        escopo.launch { snackbarState.showSnackbar("Meta excluída!") }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Excluir Meta")
                }
            }
        }
    }
}

// Preview em tela cheia (showSystemUi = true) para visualizar TopAppBar e NavigationBar juntos
@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Cap17Preview() {
    ManualComposeTheme {
        Cap17AppMetaFoco()
    }
}
