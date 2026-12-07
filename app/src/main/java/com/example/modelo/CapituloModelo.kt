// Declara o pacote onde ficam os modelos de dados do livro
package com.example.modelo
// Importa a anotação Composable para referenciar telas dos capítulos
import androidx.compose.runtime.Composable
// Define os níveis de progressão didática do livro
enum class NivelCapitulo(val rotulo: String) {
    // Representa os capítulos introdutórios para iniciantes
    JUNIOR("Júnior"),
    // Representa os capítulos intermediários de componentes essenciais
    PLENO("Pleno"),
    // Representa os capítulos avançados de arquitetura, dados e hardware
    AVANCADO("Avançado")
// Fecha o enum NivelCapitulo
}
// Define a estrutura de dados que representa um capítulo do manual
data class CapituloInfo(
    // Armazena o número sequencial do capítulo de 1 a 18
    val numero: Int,
    // Armazena o nome da parte do livro (Parte I a Parte IV)
    val parte: String,
    // Armazena o título curto exibido no índice e na barra superior
    val titulo: String,
    // Armazena o resumo objetivo dos conceitos ensinados no capítulo
    val resumo: String,
    // Armazena o nome do arquivo Kotlin correspondente ao capítulo
    val nomeArquivo: String,
    // Armazena a lista dos principais componentes do Compose abordados
    val componentes: List<String>,
    // Armazena o nível de dificuldade associado ao capítulo
    val nivel: NivelCapitulo,
    // Armazena a função Composable que renderiza o exemplo prático ao vivo
    val telaExemplo: @Composable () -> Unit
// Fecha a data class CapituloInfo
)
