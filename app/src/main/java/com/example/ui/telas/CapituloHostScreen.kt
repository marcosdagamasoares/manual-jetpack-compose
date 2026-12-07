// Declara o pacote das telas principais do navegador do livro
package com.example.ui.telas
// Importa Arrangement para espaçar os botões de capítulo anterior e próximo
import androidx.compose.foundation.layout.Arrangement
// Importa Box para centralizar o conteúdo adaptativo em telas largas
import androidx.compose.foundation.layout.Box
// Importa Column para empilhar a faixa informativa e o exemplo do capítulo
import androidx.compose.foundation.layout.Column
// Importa Row para alinhar botões na barra inferior
import androidx.compose.foundation.layout.Row
// Importa WindowInsets para respeitar entalhes e barras de navegação
import androidx.compose.foundation.layout.WindowInsets
// Importa consumeWindowInsets para evitar espaçamento duplo quando o capítulo usa Scaffold próprio
import androidx.compose.foundation.layout.consumeWindowInsets
// Importa fillMaxSize para ocupar toda a área do Scaffold
import androidx.compose.foundation.layout.fillMaxSize
// Importa fillMaxWidth para esticar faixas e barras na largura total
import androidx.compose.foundation.layout.fillMaxWidth
// Importa navigationBarsPadding para evitar sobreposição com barra gestual
import androidx.compose.foundation.layout.navigationBarsPadding
// Importa padding para margens internas
import androidx.compose.foundation.layout.padding
// Importa safeDrawing para evitar cortes por notch ou barras
import androidx.compose.foundation.layout.safeDrawing
// Importa widthIn para limitar largura máxima em tablets
import androidx.compose.foundation.layout.widthIn
// Importa rememberScrollState para rolar o conteúdo do capítulo se necessário
import androidx.compose.foundation.rememberScrollState
// Importa verticalScroll para permitir rolagem em telas menores
import androidx.compose.foundation.verticalScroll
// Importa o catálogo padrão de ícones
import androidx.compose.material.icons.Icons
// Importa o ícone de seta de retorno que respeita direção RTL/LTR
import androidx.compose.material.icons.automirrored.filled.ArrowBack
// Importa ExperimentalMaterial3Api necessário para TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
// Importa FilledTonalButton para o botão de próximo capítulo
import androidx.compose.material3.FilledTonalButton
// Importa HorizontalDivider para separar barra inferior do exemplo
import androidx.compose.material3.HorizontalDivider
// Importa Icon para o ícone de voltar
import androidx.compose.material3.Icon
// Importa IconButton para o botão de voltar na barra superior
import androidx.compose.material3.IconButton
// Importa MaterialTheme para acessar cores e tipografia
import androidx.compose.material3.MaterialTheme
// Importa OutlinedButton para o botão de capítulo anterior
import androidx.compose.material3.OutlinedButton
// Importa Scaffold para estruturar barra superior, conteúdo e barra inferior
import androidx.compose.material3.Scaffold
// Importa Surface para a faixa identificadora do arquivo Kotlin
import androidx.compose.material3.Surface
// Importa Text para títulos e rótulos
import androidx.compose.material3.Text
// Importa TopAppBar para exibir título do capítulo e botão de retorno
import androidx.compose.material3.TopAppBar
// Importa TopAppBarDefaults para colorir a barra superior conforme o tema
import androidx.compose.material3.TopAppBarDefaults
// Importa Composable para funções visuais
import androidx.compose.runtime.Composable
// Importa Alignment para centralizar o conteúdo em telas largas
import androidx.compose.ui.Alignment
// Importa Modifier para estilo, rolagem e tags de teste
import androidx.compose.ui.Modifier
// Importa testTag para testes automatizados
import androidx.compose.ui.platform.testTag
// Importa stringResource para ler textos do strings.xml
import androidx.compose.ui.res.stringResource
// Importa TextOverflow para evitar quebra feia em títulos longos na barra
import androidx.compose.ui.text.style.TextOverflow
// Importa dp para unidades de dimensão
import androidx.compose.ui.unit.dp
// Importa a classe R gerada pelos recursos XML
import com.example.R
// Importa o catálogo para localizar o capítulo atual e os vizinhos
import com.example.modelo.CatalogoCapitulos
// Habilita o uso da API experimental TopAppBar do Material 3
@OptIn(ExperimentalMaterial3Api::class)
// Marca a função como Composable da tela hospedeira de cada capítulo
@Composable
// Renderiza o exemplo vivo do capítulo selecionado com barra e navegação
fun CapituloHostScreen(
    // Número do capítulo atual recebido pela rota de navegação
    numeroCapitulo: Int,
    // Callback para retornar ao índice geral do livro
    aoVoltar: () -> Unit,
    // Callback para avançar ou recuar diretamente para outro capítulo
    aoTrocarCapitulo: (Int) -> Unit
// Abre o corpo de CapituloHostScreen
) {
    // Recupera os metadados e o Composable do capítulo solicitado
    val capitulo = CatalogoCapitulos.buscarPorNumero(numeroCapitulo)
    // Calcula o total de capítulos cadastrados no catálogo
    val totalCapitulos = CatalogoCapitulos.todos.size
    // Estrutura a tela com TopAppBar, conteúdo rolável e barra inferior
    Scaffold(
        // Garante respeito automático às áreas seguras de sistema
        contentWindowInsets = WindowInsets.safeDrawing,
        // Configura a barra superior com título e botão de voltar
        topBar = {
            // Renderiza TopAppBar do Material 3
            TopAppBar(
                // Exibe número formatado e título do capítulo atual
                title = {
                    // Empilha o título e a etiqueta do nível/arquivo
                    Column {
                        // Exibe número e título com reticências se necessário
                        Text(
                            // Monta texto com número (ex.: Cap. 01 • ...)
                            text = "Cap. ${capitulo.numero.toString().padStart(2, '0')} • ${capitulo.titulo}",
                            // Limita a uma linha para manter altura padrão da barra
                            maxLines = 1,
                            // Usa reticências caso o título exceda a largura
                            overflow = TextOverflow.Ellipsis,
                            // Aplica estilo titleMedium
                            style = MaterialTheme.typography.titleMedium
                        // Fecha o Text do título
                        )
                        // Exibe nível e nome do arquivo Kotlin logo abaixo do título
                        Text(
                            // Mostra nível e nome do arquivo correspondente
                            text = "${capitulo.nivel.rotulo} • ${capitulo.nomeArquivo}",
                            // Aplica estilo labelMedium
                            style = MaterialTheme.typography.labelMedium,
                            // Usa cor primária para destaque
                            color = MaterialTheme.colorScheme.primary
                        // Fecha o Text de subtítulo
                        )
                    // Fecha a Column da barra superior
                    }
                // Fecha o parâmetro title
                },
                // Botão de retorno no canto esquerdo da barra superior
                navigationIcon = {
                    // Renderiza IconButton com tamanho mínimo de toque de 48dp
                    IconButton(
                        // Dispara o retorno ao índice principal
                        onClick = aoVoltar,
                        // Define tag de teste
                        modifier = Modifier.testTag("btn_voltar_indice")
                    // Abre conteúdo do IconButton
                    ) {
                        // Exibe seta apontando para trás com descrição acessível
                        Icon(
                            // Seleciona ícone de retorno automático (LTR/RTL)
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            // Lê descrição acessível de strings.xml
                            contentDescription = stringResource(R.string.cd_voltar)
                        // Fecha o Icon
                        )
                    // Fecha o IconButton
                    }
                // Fecha o parâmetro navigationIcon
                },
                // Usa cor de superfície do tema para visual editorial limpo
                colors = TopAppBarDefaults.topAppBarColors(
                    // Define fundo da barra superior
                    containerColor = MaterialTheme.colorScheme.surface
                // Fecha topAppBarColors
                )
            // Fecha TopAppBar
            )
        // Fecha o parâmetro topBar
        },
        // Configura a barra inferior fixa com botões Anterior e Próximo
        bottomBar = {
            // Cria superfície para a barra inferior respeitando barras do sistema
            Surface(tonalElevation = 2.dp) {
                // Empilha uma linha divisória e os dois botões de navegação
                Column(modifier = Modifier.fillMaxWidth().navigationBarsPadding()) {
                    // Separa visualmente o conteúdo da barra de ações
                    HorizontalDivider()
                    // Alinha os botões Anterior e Próximo lado a lado
                    Row(
                        // Ocupa toda a largura com padding confortável
                        modifier = Modifier
                            // Ocupa largura total
                            .fillMaxWidth()
                            // Aplica preenchimento interno horizontal e vertical
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        // Separa os botões com 12dp
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    // Abre o conteúdo da Row
                    ) {
                        // Botão para abrir o capítulo anterior
                        OutlinedButton(
                            // Navega para o número anterior
                            onClick = { aoTrocarCapitulo(capitulo.numero - 1) },
                            // Fica desabilitado quando já está no Capítulo 1
                            enabled = (capitulo.numero > 1),
                            // Ocupa metade da largura e define tag de teste
                            modifier = Modifier.weight(1f).testTag("btn_capitulo_anterior")
                        // Abre conteúdo do botão
                        ) {
                            // Lê rótulo 'Anterior' de strings.xml
                            Text(stringResource(R.string.btn_anterior))
                        // Fecha OutlinedButton
                        }
                        // Botão para avançar diretamente ao próximo capítulo
                        FilledTonalButton(
                            // Navega para o próximo número
                            onClick = { aoTrocarCapitulo(capitulo.numero + 1) },
                            // Fica desabilitado quando está no último capítulo
                            enabled = (capitulo.numero < totalCapitulos),
                            // Ocupa a outra metade da largura e define tag de teste
                            modifier = Modifier.weight(1f).testTag("btn_capitulo_proximo")
                        // Abre conteúdo do botão
                        ) {
                            // Lê rótulo 'Próximo' de strings.xml
                            Text(stringResource(R.string.btn_proximo))
                        // Fecha FilledTonalButton
                        }
                    // Fecha a Row de botões
                    }
                // Fecha a Column da barra inferior
                }
            // Fecha a Surface
            }
        // Fecha o parâmetro bottomBar
        }
    // Abre a área principal do Scaffold recebendo o innerPadding seguro
    ) { innerPadding ->
        // Centraliza o exemplo em telas largas mantendo alinhamento limpo
        Box(
            // Respeita o innerPadding superior e inferior do Scaffold e consome esses insets para Scaffolds internos
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            // Alinha o conteúdo no topo central
            contentAlignment = Alignment.TopCenter
        // Abre o conteúdo da Box
        ) {
            // Capítulos de projeto final (>= 17) usam Scaffold em tela cheia e listas internas com altura limitada
            if (capitulo.numero >= 17) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 600.dp)
                ) {
                    capitulo.telaExemplo()
                }
            } else {
                // Permite rolagem vertical caso a tela do aparelho seja pequena
                Column(
                    // Limita a largura máxima a 600dp e habilita rolagem vertical
                    modifier = Modifier
                        // Ocupa a largura disponível até 600dp
                        .fillMaxWidth()
                        // Evita esticamento excessivo em tablets
                        .widthIn(max = 600.dp)
                        // Habilita rolagem vertical segura
                        .verticalScroll(rememberScrollState())
                // Abre o conteúdo da Column
                ) {
                    // Exibe faixa discreta resumindo o capítulo e arquivo correspondente
                    Surface(
                        // Ocupa toda a largura com margem horizontal de 16dp e topo de 8dp
                        modifier = Modifier
                            // Ocupa toda a largura
                            .fillMaxWidth()
                            // Aplica margem externa
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        // Usa cantos médios
                        shape = MaterialTheme.shapes.medium,
                        // Usa cor variante suave
                        color = MaterialTheme.colorScheme.surfaceVariant
                    // Abre conteúdo da faixa
                    ) {
                        // Mostra o resumo dos conceitos demonstrados abaixo
                        Text(
                            // Texto resumido cadastrado no catálogo
                            text = capitulo.resumo,
                            // Aplica estilo bodyMedium
                            style = MaterialTheme.typography.bodyMedium,
                            // Adiciona margem interna de 12dp
                            modifier = Modifier.padding(12.dp)
                        // Fecha o Text
                        )
                    // Fecha a Surface da faixa
                    }
                    // Renderiza a tela interativa real definida no arquivo do capítulo
                    capitulo.telaExemplo()
                // Fecha a Column rolável
                }
            }
        // Fecha a Box centralizadora
        }
    // Fecha o Scaffold
    }
// Fecha a função CapituloHostScreen
}
