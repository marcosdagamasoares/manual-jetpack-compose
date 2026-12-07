// Declara o pacote onde ficam as definições tipográficas do aplicativo
package com.example.ui.theme
// Importa a classe Typography do Material Design 3
import androidx.compose.material3.Typography
// Importa a classe TextStyle para configurar fonte, tamanho e espaçamento
import androidx.compose.ui.text.TextStyle
// Importa FontFamily para definir a família tipográfica utilizada
import androidx.compose.ui.text.font.FontFamily
// Importa FontWeight para controlar o peso (espessura) dos caracteres
import androidx.compose.ui.text.font.FontWeight
// Importa a unidade sp para escalonamento acessível conforme fonte do sistema
import androidx.compose.ui.unit.sp
// Cria o objeto Typography com hierarquia clara entre títulos e corpo
val Typography = Typography(
    // Configura o estilo para títulos grandes de cabeçalho e capas
    headlineMedium = TextStyle(
        // Usa família sem serifa limpa para leitura moderna em telas móveis
        fontFamily = FontFamily.SansSerif,
        // Define peso negrito para dar destaque imediato ao título principal
        fontWeight = FontWeight.Bold,
        // Define tamanho de 26sp mantendo boa legibilidade em celulares
        fontSize = 26.sp,
        // Define altura de linha de 32sp para evitar letras apertadas
        lineHeight = 32.sp,
        // Ajusta levemente o espaçamento entre letras para títulos
        letterSpacing = (-0.2).sp
    // Fecha a configuração do estilo headlineMedium
    ),
    // Configura o estilo para títulos médios de cartões e barras superiores
    titleMedium = TextStyle(
        // Mantém família sem serifa consistente com o restante do app
        fontFamily = FontFamily.SansSerif,
        // Define peso seminegrito para diferenciar subtítulos do texto comum
        fontWeight = FontWeight.SemiBold,
        // Define tamanho de 17sp ideal para nomes de capítulos
        fontSize = 17.sp,
        // Define altura de linha de 23sp para conforto visual
        lineHeight = 23.sp
    // Fecha a configuração do estilo titleMedium
    ),
    // Configura o estilo padrão para parágrafos e descrições longas
    bodyLarge = TextStyle(
        // Usa família padrão sem serifa para leitura fluida
        fontFamily = FontFamily.SansSerif,
        // Define peso normal para texto corrido
        fontWeight = FontWeight.Normal,
        // Define tamanho de 16sp recomendado para acessibilidade
        fontSize = 16.sp,
        // Define altura de linha de 24sp proporcionando respiro entre linhas
        lineHeight = 24.sp,
        // Aplica espaçamento leve de 0.25sp entre caracteres
        letterSpacing = 0.25.sp
    // Fecha a configuração do estilo bodyLarge
    ),
    // Configura o estilo para textos secundários e metadados
    bodyMedium = TextStyle(
        // Mantém a mesma família tipográfica do corpo principal
        fontFamily = FontFamily.SansSerif,
        // Define peso normal para informações complementares
        fontWeight = FontWeight.Normal,
        // Define tamanho de 14sp adequado para resumos de capítulos
        fontSize = 14.sp,
        // Define altura de linha de 20sp para leitura confortável
        lineHeight = 20.sp
    // Fecha a configuração do estilo bodyMedium
    ),
    // Configura o estilo para rótulos de botões, chips e badges de nível
    labelMedium = TextStyle(
        // Usa família sem serifa para rótulos curtos e objetivos
        fontFamily = FontFamily.SansSerif,
        // Usa peso seminegrito para destacar etiquetas de status
        fontWeight = FontWeight.SemiBold,
        // Define tamanho de 12sp adequado para tags compactas
        fontSize = 12.sp,
        // Define altura de linha de 16sp para centralização vertical
        lineHeight = 16.sp,
        // Aumenta o espaçamento entre letras para melhorar leitura em caixa alta
        letterSpacing = 0.4.sp
    // Fecha a configuração do estilo labelMedium
    )
// Fecha a instância de Typography
)
