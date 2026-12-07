// Declara o pacote onde está o tema central do aplicativo
package com.example.ui.theme
// Importa a função que verifica se o aparelho está no modo escuro
import androidx.compose.foundation.isSystemInDarkTheme
// Importa o componente MaterialTheme do Material Design 3
import androidx.compose.material3.MaterialTheme
// Importa o construtor de esquema de cores para o tema escuro
import androidx.compose.material3.darkColorScheme
// Importa o construtor de esquema de cores para o tema claro
import androidx.compose.material3.lightColorScheme
// Importa a anotação Composable para funções de interface
import androidx.compose.runtime.Composable
// Define o esquema de cores usado quando o tema escuro está ativo
private val EsquemaEscuro = darkColorScheme(
    // Associa a cor primária luminosa para botões e destaques no escuro
    primary = VerdeMentaLuminoso,
    // Define a cor do texto exibido sobre elementos primários no escuro
    onPrimary = VerdeEscuroTexto,
    // Define a cor de fundo para containers primários no escuro
    primaryContainer = VerdeContainerEscuro,
    // Define a cor de texto sobre o container primário no escuro
    onPrimaryContainer = VerdeMentaSuave,
    // Associa a cor secundária para elementos de apoio no escuro
    secondary = AzulClaroEscuro,
    // Associa a cor terciária para badges e acentos visuais no escuro
    tertiary = AmbarLuminoso,
    // Define a cor de fundo geral da tela no modo escuro
    background = FundoGrafite,
    // Define a cor principal de textos sobre o fundo escuro
    onBackground = TintaClara,
    // Define a cor padrão de cartões e superfícies no escuro
    surface = SuperficieGrafite,
    // Define a cor principal de textos sobre superfícies escuras
    onSurface = TintaClara,
    // Define a cor de variação de superfície no escuro
    surfaceVariant = SuperficieVarianteEscura,
    // Define a cor de textos secundários sobre superfícies escuras
    onSurfaceVariant = TintaSuaveEscura
// Fecha a definição do esquema escuro
)
// Define o esquema de cores usado quando o tema claro está ativo
private val EsquemaClaro = lightColorScheme(
    // Associa a cor primária para ações principais no tema claro
    primary = VerdeEsmeraldaEscuro,
    // Define a cor de texto sobre botões primários no tema claro
    onPrimary = BrancoPuro,
    // Define a cor de fundo para containers primários no tema claro
    primaryContainer = VerdeMentaSuave,
    // Define a cor de texto sobre o container primário no tema claro
    onPrimaryContainer = VerdeProfundo,
    // Associa a cor secundária em tom ardósia no tema claro
    secondary = AzulArdosia,
    // Define a cor de container secundário no tema claro
    secondaryContainer = AzulNevoa,
    // Associa a cor terciária âmbar no tema claro
    tertiary = AmbarQuente,
    // Define a cor de container terciário no tema claro
    tertiaryContainer = AmbarSuave,
    // Define a cor de fundo geral das telas no tema claro
    background = PapelClaro,
    // Define a cor de texto principal sobre o fundo claro
    onBackground = TintaEscura,
    // Define a cor padrão de cartões e barras no tema claro
    surface = SuperficieClara,
    // Define a cor de texto principal sobre superfícies claras
    onSurface = TintaEscura,
    // Define a cor de variação para elementos de apoio no claro
    surfaceVariant = SuperficieVarianteClara,
    // Define a cor de textos secundários no tema claro
    onSurfaceVariant = TintaSuaveClara
// Fecha a definição do esquema claro
)
// Declara o Composable do tema que envolve todo o aplicativo
@Composable
// Recebe parâmetro opcional de modo escuro e o conteúdo filho da UI
fun ManualComposeTheme(
    // Detecta automaticamente a preferência clara ou escura do sistema
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Recebe o bloco de interface que herdará cores e tipografia
    content: @Composable () -> Unit
// Abre o corpo da função de tema
) {
    // Escolhe o esquema escuro ou claro de acordo com o parâmetro darkTheme
    val colorScheme = if (darkTheme) EsquemaEscuro else EsquemaClaro
    // Aplica o MaterialTheme com as cores e tipografia definidas
    MaterialTheme(
        // Injeta o esquema de cores selecionado na árvore de composição
        colorScheme = colorScheme,
        // Injeta a tipografia configurada em Type.kt
        typography = Typography,
        // Renderiza o conteúdo filho dentro do tema aplicado
        content = content
    // Fecha a chamada ao MaterialTheme
    )
// Fecha a função ManualComposeTheme
}
