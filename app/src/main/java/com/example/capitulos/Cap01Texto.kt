package com.example.capitulos

// Imports de layout e tipografia do Material 3
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Importa o tema do projeto criado no Capítulo 0
import com.example.ui.theme.ManualComposeTheme

// Marca a função como um elemento de interface que o Compose sabe desenhar na tela
@Composable
fun Cap01Texto() {
    // Exibe a primeira meta diária do aplicativo MetaFoco
    Text(
        text = "Meta de hoje: Estudar Compose por 20 minutos",
        // Usa sp (e nunca dp) para fontes, respeitando a acessibilidade do usuário
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        // Busca a cor primária no tema central em vez de fixar um hexadecimal solto
        color = MaterialTheme.colorScheme.primary,
        // Aplica espaçamento interno de 16dp em volta do texto
        modifier = Modifier.padding(16.dp)
    )
}

// Cria uma pré-visualização instantânea no painel Split/Design do Android Studio
@Preview(showBackground = true)
@Composable
private fun Cap01Preview() {
    // Envolve o componente no tema para aplicar cores e tipografia oficiais
    ManualComposeTheme {
        Cap01Texto()
    }
}
