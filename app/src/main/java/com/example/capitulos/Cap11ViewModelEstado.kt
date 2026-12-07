package com.example.capitulos

// Imports de layout, Material 3, ViewModel com ciclo de vida e StateFlow
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.theme.ManualComposeTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// ViewModel sobrevive a rotações de tela e concentra a regra de pontuação fora do Composable
/**
 * [Cap11FocoViewModel]
 *
 * ViewModel responsável por gerenciar o estado e a regra de negócio da pontuação do usuário.
 *
 * Principais responsabilidades:
 * - Manter o estado de pontuação persistente durante rotações de tela e mudanças de configuração.
 * - Encapsular as alterações de estado via [MutableStateFlow] privado e expor um [StateFlow] imutável.
 */
class Cap11FocoViewModel : ViewModel() {
    // Fluxo mutável privado: só o próprio ViewModel pode alterar os pontos
    private val _pontos = MutableStateFlow(0)
    // Fluxo público somente leitura observado pela interface
    val pontos: StateFlow<Int> = _pontos.asStateFlow()

    /**
     * Incrementa a pontuação atual em +10 pontos.
     * `update {}` garante atualização atômica e thread-safe mesmo com chamadas concorrentes.
     */
    fun registrarMetaConcluida() {
        _pontos.update { it + 10 }
    }

    /**
     * Reseta a pontuação zerando o valor acumulado no fluxo de estado.
     */
    fun zerarPontos() {
        _pontos.value = 0
    }
}

/**
 * Componente principal do Capítulo 11: Gerenciamento de Estado com ViewModel.
 *
 * @param vm Instância de [Cap11FocoViewModel] obtida via `viewModel()` para gerenciar o estado da tela.
 */
@Composable
fun Cap11ViewModelEstado(vm: Cap11FocoViewModel = viewModel()) {
    // No @Preview (modo inspeção), evita instanciar o ViewModel real e utilizar collectAsStateWithLifecycle
    if (LocalInspectionMode.current) {
        ConteudoViewModelUi(
            pontosAtuais = 20,
            aoRegistrarMeta = {},
            aoZerarPontos = {}
        )
        return
    }

    // Coleta o StateFlow respeitando o ciclo de vida (pausa quando o app vai para segundo plano)
    val pontosAtuais by vm.pontos.collectAsStateWithLifecycle()

    ConteudoViewModelUi(
        pontosAtuais = pontosAtuais,
        aoRegistrarMeta = { vm.registrarMetaConcluida() },
        aoZerarPontos = { vm.zerarPontos() }
    )
}

/**
 * Interface puramente de apresentação (sem estado acoplado a ViewModel) para permitir renderização no Preview e hoisting de estado.
 */
@Composable
private fun ConteudoViewModelUi(
    pontosAtuais: Int,
    aoRegistrarMeta: () -> Unit,
    aoZerarPontos: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Pontuação no ViewModel: $pontosAtuais pts", style = MaterialTheme.typography.titleMedium)

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = aoRegistrarMeta, modifier = Modifier.weight(1f)) {
                Text("+10 Pontos")
            }
            OutlinedButton(
                onClick = aoZerarPontos,
                enabled = pontosAtuais > 0,
                modifier = Modifier.weight(1f)
            ) {
                Text("Zerar")
            }
        }
    }
}

/**
 * Preview isolado do componente do Capítulo 11 para visualização no Android Studio.
 */
@Preview(showBackground = true)
@Composable
private fun Cap11Preview() {
    ManualComposeTheme {
        Cap11ViewModelEstado()
    }
}
