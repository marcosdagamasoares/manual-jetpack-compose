// Declara o pacote onde o catálogo central dos capítulos é mantido
package com.example.modelo
// Importa todos os 18 exemplos progressivos do pacote capitulos
import com.example.capitulos.*
// Objeto singleton que registra os capítulos sem precisar apagar o MainActivity
object CatalogoCapitulos {
    // Lista ordenada com os 18 capítulos que constroem o aplicativo MetaFoco
    val todos: List<CapituloInfo> = listOf(
        CapituloInfo(1, "Parte I • Base Visual", "Primeiro Composable e Text", "Exibe a primeira meta diária usando @Composable, Text e @Preview.", "Cap01Texto.kt", listOf("@Composable", "Text", "@Preview"), NivelCapitulo.JUNIOR) { Cap01Texto() },
        CapituloInfo(2, "Parte I • Base Visual", "Cartão com Column, Row e Spacer", "Alinha título, ícone e horário da meta em linhas e colunas.", "Cap02ColumnRow.kt", listOf("Column", "Row", "Spacer", "Icon"), NivelCapitulo.JUNIOR) { Cap02ColumnRow() },
        CapituloInfo(3, "Parte I • Base Visual", "Ações com Button e OutlinedButton", "Adiciona botões com ícones para concluir e reiniciar metas.", "Cap03BotaoIcone.kt", listOf("Button", "OutlinedButton", "Icon", "Modifier"), NivelCapitulo.JUNIOR) { Cap03BotaoIcone() },
        CapituloInfo(4, "Parte I • Base Visual", "Entrada com OutlinedTextField", "Captura texto digitado usando remember e mutableStateOf.", "Cap04CampoTexto.kt", listOf("OutlinedTextField", "remember", "mutableStateOf"), NivelCapitulo.JUNIOR) { Cap04CampoTexto() },
        CapituloInfo(5, "Parte II • Componentes", "Checkbox, Switch e FilterChip", "Classifica metas por conclusão, prioridade urgente e categoria.", "Cap05SwitchCheckbox.kt", listOf("Checkbox", "Switch", "FilterChip"), NivelCapitulo.PLENO) { Cap05SwitchCheckbox() },
        CapituloInfo(6, "Parte II • Componentes", "Lista com LazyColumn e Card", "Exibe lista rolável de metas usando ElevatedCard e ListItem.", "Cap06CardLazyColumn.kt", listOf("LazyColumn", "ElevatedCard", "ListItem"), NivelCapitulo.PLENO) { Cap06CardLazyColumn() },
        CapituloInfo(7, "Parte II • Componentes", "Grade com LazyVerticalGrid", "Organiza categorias de metas em um painel de 2 colunas.", "Cap07LazyVerticalGrid.kt", listOf("LazyVerticalGrid", "GridCells.Fixed", "Card"), NivelCapitulo.PLENO) { Cap07LazyVerticalGrid() },
        CapituloInfo(8, "Parte II • Componentes", "Estrutura Scaffold, TopAppBar e FAB", "Integra barra superior, botão flutuante e SnackbarHost.", "Cap08ScaffoldBarra.kt", listOf("Scaffold", "TopAppBar", "FAB", "Snackbar"), NivelCapitulo.PLENO) { Cap08ScaffoldBarra() },
        CapituloInfo(9, "Parte II • Componentes", "AlertDialog e ModalBottomSheet", "Cria metas em diálogo e exibe ações rápidas em folha inferior.", "Cap09DialogModalSheet.kt", listOf("AlertDialog", "ModalBottomSheet", "TextButton"), NivelCapitulo.PLENO) { Cap09DialogModalSheet() },
        CapituloInfo(10, "Parte II • Componentes", "Navegação com NavHost", "Alterna entre as abas Metas e Painel com NavigationBar.", "Cap10Navegacao.kt", listOf("NavHost", "NavigationBar", "NavController"), NivelCapitulo.PLENO) { Cap10Navegacao() },
        CapituloInfo(11, "Parte III • Arquitetura", "ViewModel e StateFlow", "Separa regras de negócio da UI usando StateFlow reativo.", "Cap11ViewModelEstado.kt", listOf("ViewModel", "StateFlow", "collectAsStateWithLifecycle"), NivelCapitulo.AVANCADO) { Cap11ViewModelEstado() },
        CapituloInfo(12, "Parte III • Arquitetura", "Preferências com DataStore", "Salva meta diária e lembretes de forma persistente no aparelho.", "Cap12DataStorePrefs.kt", listOf("DataStore", "Preferences", "Slider", "Switch"), NivelCapitulo.AVANCADO) { Cap12DataStorePrefs() },
        CapituloInfo(13, "Parte III • Arquitetura", "Room: Entidade, DAO e Banco", "Cria tabela, DAO com Flow, banco SQLite local e teste em memória.", "Cap13RoomBancoLocal.kt", listOf("Room", "@Entity", "@Dao", "@Database"), NivelCapitulo.AVANCADO) { Cap13RoomBancoLocal() },
        CapituloInfo(14, "Parte III • Arquitetura", "Repository e ViewModel com Flow", "Isola o DAO no MetaRepository e usa stateIn com WhileSubscribed.", "Cap14RepositoryViewModel.kt", listOf("Repository", "AndroidViewModel", "stateIn", "WhileSubscribed"), NivelCapitulo.AVANCADO) { Cap14RepositoryViewModel() },
        CapituloInfo(15, "Parte III • Arquitetura", "Animações e Progresso", "Anima o avanço das metas com LinearProgressIndicator e AnimatedVisibility.", "Cap15AnimacaoProgresso.kt", listOf("animateFloatAsState", "AnimatedVisibility", "LinearProgressIndicator"), NivelCapitulo.AVANCADO) { Cap15AnimacaoProgresso() },
        CapituloInfo(16, "Parte IV • Recursos Nativos e Projeto Final", "Câmera Nativa com CameraX", "Solicita permissão CAMERA, exibe PreviewView e captura foto.", "Cap16CameraXComprovante.kt", listOf("CameraX", "AndroidView", "Permission", "Coil"), NivelCapitulo.AVANCADO) { Cap16CameraXComprovante() },
        CapituloInfo(17, "Parte IV • Recursos Nativos e Projeto Final", "Projeto Final (Parte 1): MetaFoco", "App em tela cheia unindo Room, DataStore, NavHost, Grade, Lista e Modais.", "Cap17AppMetaFoco.kt", listOf("Room", "DataStore", "NavHost", "LazyVerticalGrid", "ModalBottomSheet"), NivelCapitulo.AVANCADO) { Cap17AppMetaFoco() },
        CapituloInfo(18, "Parte IV • Recursos Nativos e Projeto Final", "Projeto Final (Parte 2): Com Câmera", "Integra captura CameraX ao fluxo de metas via anexarFoto e Coil.", "Cap18MetaFocoComCamera.kt", listOf("CameraX", "Dialog", "AsyncImage", "anexarFoto"), NivelCapitulo.AVANCADO) { Cap18MetaFocoComCamera() }
    )
    // Busca um capítulo pelo número ou retorna o primeiro como padrão
    fun buscarPorNumero(numero: Int): CapituloInfo {
        return todos.find { it.numero == numero } ?: todos.first()
    }
}
