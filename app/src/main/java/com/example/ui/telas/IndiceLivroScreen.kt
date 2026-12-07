// Declara o pacote das telas principais do navegador do livro
package com.example.ui.telas
// Importa clickable para tornar o cartão do capítulo interativo
import androidx.compose.foundation.clickable
// Importa Arrangement para espaçar cartões e filtros
import androidx.compose.foundation.layout.Arrangement
// Importa Box para alinhar elementos e centralizar conteúdo adaptativo
import androidx.compose.foundation.layout.Box
// Importa Column para empilhar cabeçalho, filtros e textos dos cartões
import androidx.compose.foundation.layout.Column
// Importa ExperimentalLayoutApi para usar FlowRow nas tags dos componentes
import androidx.compose.foundation.layout.ExperimentalLayoutApi
// Importa FlowRow para quebrar tags de componentes em várias linhas
import androidx.compose.foundation.layout.FlowRow
// Importa PaddingValues para respiro nas bordas da LazyColumn
import androidx.compose.foundation.layout.PaddingValues
// Importa Row para alinhar número, título e seta dentro de cada cartão
import androidx.compose.foundation.layout.Row
// Importa Spacer para separação horizontal
import androidx.compose.foundation.layout.Spacer
// Importa WindowInsets para respeitar entalhes e barras do sistema
import androidx.compose.foundation.layout.WindowInsets
// Importa fillMaxSize para preencher toda a área da tela
import androidx.compose.foundation.layout.fillMaxSize
// Importa fillMaxWidth para esticar cartões dentro da largura máxima
import androidx.compose.foundation.layout.fillMaxWidth
// Importa padding para margens internas e externas
import androidx.compose.foundation.layout.padding
// Importa safeDrawing para evitar cortes por câmera ou gestos do sistema
import androidx.compose.foundation.layout.safeDrawing
// Importa size para definir o tamanho do selo numérico do capítulo
import androidx.compose.foundation.layout.size
// Importa width para espaçamento horizontal fixo
import androidx.compose.foundation.layout.width
// Importa widthIn para limitar largura máxima em tablets e dobráveis
import androidx.compose.foundation.layout.widthIn
// Importa LazyColumn para listar todos os capítulos com rolagem suave
import androidx.compose.foundation.lazy.LazyColumn
// Importa LazyRow para rolar os chips de filtro em telas estreitas
import androidx.compose.foundation.lazy.LazyRow
// Importa items para iterar sobre a lista filtrada de capítulos
import androidx.compose.foundation.lazy.items
// Importa o catálogo padrão de ícones
import androidx.compose.material.icons.Icons
// Importa o ícone de seta para indicar navegação ao capítulo
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
// Importa o ícone de livro para o cabeçalho editorial
import androidx.compose.material.icons.filled.AutoStories
// Importa ElevatedCard para os cartões dos capítulos
import androidx.compose.material3.ElevatedCard
// Importa FilterChip para filtrar capítulos por nível
import androidx.compose.material3.FilterChip
// Importa Icon para exibir os ícones vetoriais
import androidx.compose.material3.Icon
// Importa MaterialTheme para acessar cores, tipografia e formas
import androidx.compose.material3.MaterialTheme
// Importa Scaffold para estrutura segura com insets da tela
import androidx.compose.material3.Scaffold
// Importa SuggestionChip para exibir o nome do arquivo Kotlin
import androidx.compose.material3.Surface
// Importa Text para títulos, resumos e etiquetas
import androidx.compose.material3.Text
// Importa Composable para funções de interface
import androidx.compose.runtime.Composable
// Importa getValue para leitura de estado com 'by'
import androidx.compose.runtime.getValue
// Importa mutableStateOf para armazenar o filtro de nível selecionado
import androidx.compose.runtime.mutableStateOf
// Importa remember para manter o filtro selecionado
import androidx.compose.runtime.remember
// Importa setValue para alterar o filtro ativo
import androidx.compose.runtime.setValue
// Importa Alignment para alinhar itens horizontal e verticalmente
import androidx.compose.ui.Alignment
// Importa Modifier para estilo, largura adaptativa e tags
import androidx.compose.ui.Modifier
// Importa testTag para testes automatizados
import androidx.compose.ui.platform.testTag
// Importa stringResource para ler textos do arquivo strings.xml
import androidx.compose.ui.res.stringResource
// Importa FontWeight para destacar números e títulos
import androidx.compose.ui.text.font.FontWeight
// Importa dp para unidades de medida
import androidx.compose.ui.unit.dp
// Importa a classe R gerada a partir dos recursos XML
import com.example.R
// Importa o modelo de dados dos capítulos
import com.example.modelo.CapituloInfo
// Importa o catálogo completo dos 18 capítulos
import com.example.modelo.CatalogoCapitulos
// Importa o enum de níveis (Júnior, Pleno, Avançado)
import com.example.modelo.NivelCapitulo
// Habilita o uso do FlowRow para exibir etiquetas de componentes
@OptIn(ExperimentalLayoutApi::class)
// Marca a função como Composable da tela inicial do manual
@Composable
// Tela de índice interativo que lista os capítulos sem apagar código anterior
fun IndiceLivroScreen(
    // Callback disparado quando o leitor toca em um capítulo da lista
    aoSelecionarCapitulo: (Int) -> Unit
// Abre o corpo de IndiceLivroScreen
) {
    // Armazena o filtro de nível ativo (null significa exibir todos os níveis)
    var filtroNivel by remember { mutableStateOf<NivelCapitulo?>(null) }
    // Filtra dinamicamente os capítulos conforme o chip selecionado
    val capitulosFiltrados = remember(filtroNivel) {
        // Verifica se há um filtro específico selecionado
        if (filtroNivel == null) {
            // Retorna todos os 18 capítulos quando 'Todos' está ativo
            CatalogoCapitulos.todos
        // Caso um nível esteja selecionado
        } else {
            // Mantém apenas os capítulos que pertencem ao nível escolhido
            CatalogoCapitulos.todos.filter { it.nivel == filtroNivel }
        // Fecha o bloco if/else
        }
    // Fecha o remember de capitulosFiltrados
    }
    // Usa Scaffold configurando contentWindowInsets para respeitar notch e gestos
    Scaffold(
        // Garante que o conteúdo nunca fique escondido sob barras do sistema
        contentWindowInsets = WindowInsets.safeDrawing
    // Abre o conteúdo do Scaffold recebendo o innerPadding seguro
    ) { innerPadding ->
        // Centraliza o conteúdo horizontalmente para ficar elegante também em tablets
        Box(
            // Ocupa toda a tela respeitando o padding seguro do Scaffold
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            // Alinha o bloco principal no topo central
            contentAlignment = Alignment.TopCenter
        // Abre o conteúdo da Box
        ) {
            // Lista rolável contendo cabeçalho, filtros e cartões dos capítulos
            LazyColumn(
                // Limita a largura máxima a 600dp para boa leitura em telas grandes
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                // Define espaçamento nas bordas da lista
                contentPadding = PaddingValues(16.dp),
                // Define distância vertical de 12dp entre os cartões
                verticalArrangement = Arrangement.spacedBy(12.dp)
            // Abre o bloco de itens da LazyColumn
            ) {
                // Primeiro item: cabeçalho editorial do manual
                item(key = "cabecalho_manual") {
                    // Renderiza cartão de boas-vindas com resumo do projeto
                    CabecalhoManual()
                // Fecha o item do cabeçalho
                }
                // Segundo item: barra horizontal de filtros por nível
                item(key = "filtros_nivel") {
                    // Lista horizontal permitindo filtrar entre Todos, Júnior, Pleno e Avançado
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        // Primeiro chip para exibir todos os capítulos
                        item {
                            // Chip selecionável para limpar filtro
                            FilterChip(
                                // Fica marcado quando filtroNivel é nulo
                                selected = (filtroNivel == null),
                                // Limpa o filtro ao tocar
                                onClick = { filtroNivel = null },
                                // Exibe rótulo 'Todos' vindo de strings.xml
                                label = { Text(stringResource(R.string.filtro_todos)) },
                                // Adiciona tag de teste
                                modifier = Modifier.testTag("filtro_todos")
                            // Fecha o FilterChip Todos
                            )
                        // Fecha o item Todos
                        }
                        // Cria um FilterChip para cada valor do enum NivelCapitulo
                        items(NivelCapitulo.entries) { nivel ->
                            // Chip selecionável para o nível específico
                            FilterChip(
                                // Fica marcado quando o filtro atual coincide com este nível
                                selected = (filtroNivel == nivel),
                                // Alterna entre ativar o nível ou voltar para Todos
                                onClick = {
                                    // Se já estava selecionado, volta para null; senão ativa
                                    filtroNivel = if (filtroNivel == nivel) null else nivel
                                // Fecha onClick
                                },
                                // Exibe o rótulo amigável do nível (Júnior, Pleno ou Avançado)
                                label = { Text(nivel.rotulo) },
                                // Adiciona tag de teste com o nome do nível
                                modifier = Modifier.testTag("filtro_${nivel.name.lowercase()}")
                            // Fecha o FilterChip do nível
                            )
                        // Fecha o loop items
                        }
                    // Fecha a LazyRow de filtros
                    }
                // Fecha o item de filtros
                }
                // Lista cada capítulo filtrado usando o número como chave estável
                items(items = capitulosFiltrados, key = { it.numero }) { capitulo ->
                    // Renderiza o cartão interativo do capítulo
                    CartaoCapitulo(
                        // Passa os dados do capítulo atual
                        capitulo = capitulo,
                        // Navega para o capítulo ao clicar no cartão
                        aoClicar = { aoSelecionarCapitulo(capitulo.numero) }
                    // Fecha a chamada CartaoCapitulo
                    )
                // Fecha o loop items dos capítulos
                }
            // Fecha a LazyColumn
            }
        // Fecha a Box centralizadora
        }
    // Fecha o Scaffold
    }
// Fecha a função IndiceLivroScreen
}
// Marca o cabeçalho editorial como Composable privado
@Composable
// Desenha o cartão introdutório do livro no topo do índice
private fun CabecalhoManual() {
    // Usa Surface com container primário suave para destacar o topo
    Surface(
        // Ocupa toda a largura disponível
        modifier = Modifier.fillMaxWidth(),
        // Aplica cantos arredondados grandes do tema
        shape = MaterialTheme.shapes.large,
        // Usa cor primária suave do Design System
        color = MaterialTheme.colorScheme.primaryContainer
    // Abre conteúdo da Surface
    ) {
        // Organiza ícone, título e explicação didática em coluna
        Column(modifier = Modifier.padding(20.dp)) {
            // Alinha o ícone de livro ao lado da etiqueta do projeto
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Exibe ícone representando um livro técnico
                Icon(
                    // Seleciona o ícone de livro aberto
                    imageVector = Icons.Default.AutoStories,
                    // Sem descrição extra pois o texto ao lado já identifica
                    contentDescription = null,
                    // Pinta com cor legível sobre o container primário
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                // Fecha o Icon
                )
                // Espaço horizontal entre ícone e rótulo
                Spacer(modifier = Modifier.width(8.dp))
                // Exibe o subtítulo de progressão vindo de strings.xml
                Text(
                    // Texto informando a jornada de 18 capítulos
                    text = stringResource(R.string.indice_subtitulo),
                    // Aplica estilo de etiqueta
                    style = MaterialTheme.typography.labelMedium,
                    // Usa cor contrastante do container primário
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                // Fecha o Text
                )
            // Fecha a Row do topo
            }
            // Exibe o nome principal do manual vindo de strings.xml
            Text(
                // Lê o título do app em strings.xml
                text = stringResource(R.string.app_name),
                // Aplica estilo headlineMedium do tema
                style = MaterialTheme.typography.headlineMedium,
                // Usa cor de contraste do container primário
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                // Adiciona margem superior de 8dp
                modifier = Modifier.padding(top = 8.dp)
            // Fecha o Text do título
            )
            // Exibe explicação sobre a estrutura progressiva em arquivos separados
            Text(
                // Lê a dica didática de strings.xml
                text = stringResource(R.string.dica_arquivos),
                // Usa estilo bodyMedium do tema
                style = MaterialTheme.typography.bodyMedium,
                // Usa cor de contraste do container primário
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                // Adiciona margem superior de 6dp
                modifier = Modifier.padding(top = 6.dp)
            // Fecha o Text da dica
            )
        // Fecha a Column
        }
    // Fecha a Surface
    }
// Fecha a função CabecalhoManual
}
// Habilita FlowRow para organizar as tags de componentes no cartão
@OptIn(ExperimentalLayoutApi::class)
// Marca o cartão de capítulo como Composable privado
@Composable
// Renderiza o cartão individual de um capítulo clicável no índice
private fun CartaoCapitulo(
    // Dados do capítulo exibido neste cartão
    capitulo: CapituloInfo,
    // Ação disparada ao tocar no cartão
    aoClicar: () -> Unit
// Abre o corpo de CartaoCapitulo
) {
    // Define cor semântica do selo de nível conforme Júnior, Pleno ou Avançado
    val corNivel = when (capitulo.nivel) {
        // Nível Júnior usa container primário suave
        NivelCapitulo.JUNIOR -> MaterialTheme.colorScheme.primaryContainer
        // Nível Pleno usa container secundário suave
        NivelCapitulo.PLENO -> MaterialTheme.colorScheme.secondaryContainer
        // Nível Avançado usa container terciário quente
        NivelCapitulo.AVANCADO -> MaterialTheme.colorScheme.tertiaryContainer
    // Fecha o when de cores
    }
    // Define cor de texto contrastante para o selo de nível
    val corTextoNivel = when (capitulo.nivel) {
        // Texto sobre container primário
        NivelCapitulo.JUNIOR -> MaterialTheme.colorScheme.onPrimaryContainer
        // Texto sobre container secundário e terciário
        NivelCapitulo.PLENO, NivelCapitulo.AVANCADO -> MaterialTheme.colorScheme.onSurface
    // Fecha o when de cor de texto
    }
    // Cria cartão elevado clicável com tag única para testes
    ElevatedCard(
        // Ocupa toda a largura, aplica clique com ripple e identifica com testTag
        modifier = Modifier
            // Estica o cartão na largura do container
            .fillMaxWidth()
            // Garante clique com feedback ripple em todo o cartão
            .clickable(onClick = aoClicar)
            // Define identificador único para automação
            .testTag("card_capitulo_${capitulo.numero}")
    // Abre o conteúdo do ElevatedCard
    ) {
        // Organiza cabeçalho, resumo e tags em coluna com padding de 16dp
        Column(modifier = Modifier.padding(16.dp)) {
            // Alinha número do capítulo, título/nível e seta indicativa
            Row(
                // Ocupa largura total
                modifier = Modifier.fillMaxWidth(),
                // Centraliza os itens na vertical
                verticalAlignment = Alignment.CenterVertically
            // Abre a Row superior
            ) {
                // Exibe um quadrado arredondado com o número formatado (01..18)
                Surface(
                    // Define tamanho fixo de 44dp para o selo numérico
                    modifier = Modifier.size(44.dp),
                    // Aplica cantos arredondados pequenos
                    shape = MaterialTheme.shapes.small,
                    // Pinta com a cor correspondente ao nível do capítulo
                    color = corNivel
                // Abre conteúdo do selo numérico
                ) {
                    // Centraliza os dois dígitos dentro do quadrado
                    Box(contentAlignment = Alignment.Center) {
                        // Formata números menores que 10 com zero à esquerda
                        Text(
                            // Formata número com dois dígitos (ex.: 01, 02, 18)
                            text = capitulo.numero.toString().padStart(2, '0'),
                            // Usa negrito para destaque
                            fontWeight = FontWeight.Bold,
                            // Usa cor contrastante
                            color = corTextoNivel
                        // Fecha o Text do número
                        )
                    // Fecha a Box
                    }
                // Fecha a Surface do número
                }
                // Espaço horizontal de 12dp entre o selo e o título
                Spacer(modifier = Modifier.width(12.dp))
                // Coluna central com título e etiqueta de nível + arquivo
                Column(modifier = Modifier.weight(1f)) {
                    // Exibe o título do capítulo
                    Text(
                        // Mostra o título cadastrado no catálogo
                        text = capitulo.titulo,
                        // Aplica estilo titleMedium
                        style = MaterialTheme.typography.titleMedium
                    // Fecha o Text do título
                    )
                    // Exibe a parte, nível e nome do arquivo Kotlin correspondente
                    Text(
                        // Formata parte, nível e nome do arquivo .kt
                        text = "${capitulo.parte} (${capitulo.nivel.rotulo}) • ${capitulo.nomeArquivo}",
                        // Aplica estilo labelMedium
                        style = MaterialTheme.typography.labelMedium,
                        // Usa cor primária para destacar a referência do arquivo
                        color = MaterialTheme.colorScheme.primary
                    // Fecha o Text de metadados
                    )
                // Fecha a Column central
                }
                // Exibe seta à direita indicando que o cartão abre o exemplo
                Icon(
                    // Seleciona ícone de seta para a direita
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    // Lê descrição acessível de strings.xml
                    contentDescription = stringResource(R.string.cd_abrir_capitulo)
                // Fecha o Icon
                )
            // Fecha a Row superior
            }
            // Exibe o resumo didático dos tópicos abordados no capítulo
            Text(
                // Mostra a descrição resumida do capítulo
                text = capitulo.resumo,
                // Aplica estilo bodyMedium
                style = MaterialTheme.typography.bodyMedium,
                // Usa cor suave para texto de apoio
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                // Adiciona margem superior de 10dp
                modifier = Modifier.padding(top = 10.dp)
            // Fecha o Text do resumo
            )
            // Exibe pílulas com os principais componentes ensinados neste capítulo
            FlowRow(
                // Adiciona margem superior de 10dp
                modifier = Modifier.padding(top = 10.dp),
                // Separa as pílulas horizontalmente em 6dp
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                // Separa linhas de pílulas verticalmente em 6dp
                verticalArrangement = Arrangement.spacedBy(6.dp)
            // Abre o bloco da FlowRow
            ) {
                // Cria uma pequena etiqueta para cada componente listado
                capitulo.componentes.forEach { componente ->
                    // Desenha pílula discreta usando surfaceVariant
                    Surface(
                        // Aplica cantos pequenos
                        shape = MaterialTheme.shapes.small,
                        // Usa cor variante suave do tema
                        color = MaterialTheme.colorScheme.surfaceVariant
                    // Abre conteúdo da pílula
                    ) {
                        // Exibe o nome do componente com padding compacto
                        Text(
                            // Nome do componente (ex.: LazyColumn, Scaffold)
                            text = componente,
                            // Aplica estilo labelMedium
                            style = MaterialTheme.typography.labelMedium,
                            // Adiciona margem interna horizontal e vertical
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        // Fecha o Text da pílula
                        )
                    // Fecha a Surface da pílula
                    }
                // Fecha o loop forEach
                }
            // Fecha a FlowRow
            }
        // Fecha a Column do cartão
        }
    // Fecha o ElevatedCard
    }
// Fecha a função CartaoCapitulo
}
