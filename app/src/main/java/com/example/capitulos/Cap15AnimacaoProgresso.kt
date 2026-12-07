package com.example.capitulos

// Imports de animação, layout, Material 3 e estado inteiro
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ManualComposeTheme
import kotlin.math.roundToInt

@Composable
fun Cap15AnimacaoProgresso() {
    // Usa etapas inteiras (1..5) em vez de somar 0.2f para evitar imprecisões de ponto flutuante
    var etapas by remember { mutableIntStateOf(2) }
    val progresso = etapas / 5f
    // Interpola suavemente os quadros entre o valor antigo e o novo alvo
    val progressoAnimado by animateFloatAsState(targetValue = progresso, label = "barra_progresso")

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Progresso do dia: ${(progressoAnimado * 100).roundToInt()}%",
            style = MaterialTheme.typography.titleMedium
        )

        // Sobrecarga com lambda { progressoAnimado } exige Material 3 1.2+ (VERIFICAR: incluído no BOM do Cap. 0)
        LinearProgressIndicator(
            progress = { progressoAnimado },
            modifier = Modifier.fillMaxWidth().height(10.dp)
        )

        Button(
            onClick = { etapas = if (etapas >= 5) 1 else etapas + 1 },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Avançar Progresso (+20%)")
        }

        // Exibe ou oculta o cartão comemorativo com transição animada ao atingir 5 de 5 etapas
        AnimatedVisibility(visible = (etapas == 5)) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    text = "Parabéns! Você completou 100% das metas de hoje.",
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap15Preview() {
    ManualComposeTheme {
        Cap15AnimacaoProgresso()
    }
}
