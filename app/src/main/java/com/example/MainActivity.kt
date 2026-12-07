// Declara o pacote raiz do aplicativo
package com.example
// Importa Bundle para receber o estado salvo na criação da Activity
import android.os.Bundle
// Importa ComponentActivity que hospeda interfaces Jetpack Compose
import androidx.activity.ComponentActivity
// Importa setContent para definir a árvore Composable raiz da tela
import androidx.activity.compose.setContent
// Importa enableEdgeToEdge para expandir o conteúdo até as bordas da tela
import androidx.activity.enableEdgeToEdge
// Importa Composable para funções de interface
import androidx.compose.runtime.Composable
// Importa NavType para tipar o número do capítulo na rota de navegação
import androidx.navigation.NavType
// Importa NavHost para alternar entre o índice e as telas dos capítulos
import androidx.navigation.compose.NavHost
// Importa composable para registrar cada rota no grafo de navegação
import androidx.navigation.compose.composable
// Importa rememberNavController para criar o controlador de rotas
import androidx.navigation.compose.rememberNavController
// Importa navArgument para configurar o parâmetro numérico do capítulo
import androidx.navigation.navArgument
// Importa a tela de hospedagem de cada capítulo individual
import com.example.ui.telas.CapituloHostScreen
// Importa a tela de índice geral do livro
import com.example.ui.telas.IndiceLivroScreen
// Importa o tema principal do projeto
import com.example.ui.theme.ManualComposeTheme
// Define a Activity única do app que nunca precisa ser apagada entre capítulos
class MainActivity : ComponentActivity() {
    // Sobrescreve onCreate executado quando a tela principal inicia
    override fun onCreate(savedInstanceState: Bundle?) {
        // Chama a implementação padrão da classe pai ComponentActivity
        super.onCreate(savedInstanceState)
        // Ativa desenho de ponta a ponta atrás das barras de status e navegação
        enableEdgeToEdge()
        // Define a interface Jetpack Compose desta Activity
        setContent {
            // Aplica o tema editorial ManualComposeTheme em todo o app
            ManualComposeTheme {
                // Chama o navegador raiz que conecta o índice aos capítulos
                NavegadorManualApp()
            // Fecha o bloco do tema
            }
        // Fecha o bloco setContent
        }
    // Fecha o método onCreate
    }
// Fecha a classe MainActivity
}
// Marca o grafo de navegação principal como Composable
@Composable
// Gerencia a navegação entre o índice do livro e qualquer capítulo
fun NavegadorManualApp() {
    // Cria o controlador que guarda o histórico de telas visitadas
    val navController = rememberNavController()
    // Configura o NavHost iniciando na tela do índice geral do livro
    NavHost(
        // Associa o controlador criado ao grafo de navegação
        navController = navController,
        // Define a rota inicial como "indice"
        startDestination = "indice"
    // Abre a declaração das rotas disponíveis no aplicativo
    ) {
        // Registra a rota inicial que lista todos os capítulos do manual
        composable(route = "indice") {
            // Exibe a tela de índice passando a ação de abrir um capítulo
            IndiceLivroScreen(
                // Ao tocar em um cartão, navega para a rota do capítulo escolhido
                aoSelecionarCapitulo = { numero ->
                    // Abre a tela do capítulo passando o número na rota
                    navController.navigate("capitulo/$numero")
                // Fecha o callback aoSelecionarCapitulo
                }
            // Fecha a chamada a IndiceLivroScreen
            )
        // Fecha o composable da rota "indice"
        }
        // Registra a rota parametrizada que hospeda qualquer capítulo por número
        composable(
            // Define o padrão da rota contendo o argumento inteiro {numero}
            route = "capitulo/{numero}",
            // Declara que o parâmetro "numero" deve ser convertido para Int
            arguments = listOf(navArgument("numero") { type = NavType.IntType })
        // Abre o conteúdo da rota recebendo os dados da pilha de navegação
        ) { entradaPilha ->
            // Extrai o número do capítulo ou usa 1 como padrão seguro
            val numero = entradaPilha.arguments?.getInt("numero") ?: 1
            // Exibe a tela hospedeira com barra superior e botões Anterior/Próximo
            CapituloHostScreen(
                // Passa o número do capítulo atual
                numeroCapitulo = numero,
                // Retorna ao índice desempilhando a tela atual
                aoVoltar = { navController.popBackStack() },
                // Troca diretamente para o capítulo vizinho substituindo o topo da pilha
                aoTrocarCapitulo = { novoNumero ->
                    // Navega para o novo capítulo mantendo o índice logo abaixo na pilha
                    navController.navigate("capitulo/$novoNumero") {
                        // Remove o capítulo anterior da pilha para o botão Voltar ir direto ao índice
                        popUpTo("indice") { inclusive = false }
                    // Fecha as opções de navegação
                    }
                // Fecha o callback aoTrocarCapitulo
                }
            // Fecha a chamada a CapituloHostScreen
            )
        // Fecha o composable da rota "capitulo/{numero}"
        }
    // Fecha o NavHost
    }
// Fecha a função NavegadorManualApp
}
