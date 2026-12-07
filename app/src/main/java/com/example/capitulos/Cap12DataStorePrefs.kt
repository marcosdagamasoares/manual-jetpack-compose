package com.example.capitulos

// Imports de layout, controles Material 3, estado do Slider e ciclo de vida
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dados.PreferenciasMetaFoco
import com.example.ui.theme.ManualComposeTheme
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun Cap12DataStorePrefs() {
    // No @Preview, evita acessar arquivos reais no disco usando dados de amostra
    if (LocalInspectionMode.current) {
        ConteudoPrefsUi(
            minutos = 25,
            lembretes = true,
            aoSalvarMinutos = {},
            aoMudarLembretes = {}
        )
        return
    }

    val context = LocalContext.current
    val escopo = rememberCoroutineScope()
    // Inicia com null enquanto o DataStore lê o disco (alguns ms), evitando o salto visual de 25 -> valor salvo
    val minutosSalvos by PreferenciasMetaFoco
        .observarMinutos(context)
        .collectAsStateWithLifecycle<Int?>(initialValue = null)
    val lembretesSalvos by PreferenciasMetaFoco
        .observarLembretes(context)
        .collectAsStateWithLifecycle<Boolean?>(initialValue = null)

    val minutos = minutosSalvos ?: return
    val lembretes = lembretesSalvos ?: return

    ConteudoPrefsUi(
        minutos = minutos,
        lembretes = lembretes,
        aoSalvarMinutos = { novoValor ->
            escopo.launch { PreferenciasMetaFoco.salvarMinutos(context, novoValor) }
        },
        aoMudarLembretes = { ativo ->
            escopo.launch { PreferenciasMetaFoco.salvarLembretes(context, ativo) }
        }
    )
}

@Composable
private fun ConteudoPrefsUi(
    minutos: Int,
    lembretes: Boolean,
    aoSalvarMinutos: (Int) -> Unit,
    aoMudarLembretes: (Boolean) -> Unit
) {
    // Mantém posição visual fluida durante o arraste e sincroniza se 'minutos' vier atualizado do DataStore
    var valorSlider by remember(minutos) { mutableFloatStateOf(minutos.toFloat()) }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Meta diária salva (DataStore): ${valorSlider.roundToInt()} min",
            style = MaterialTheme.typography.titleMedium
        )

        // Atualiza a UI em onValueChange e só grava em disco ao soltar o dedo (onValueChangeFinished)
        Slider(
            value = valorSlider,
            onValueChange = { valorSlider = it },
            onValueChangeFinished = { aoSalvarMinutos(valorSlider.roundToInt()) },
            valueRange = 10f..90f
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Lembretes diários salvos")
            Switch(checked = lembretes, onCheckedChange = aoMudarLembretes)
        }

        Text(
            text = "Feche e reabra o capítulo: os valores continuam salvos.",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap12Preview() {
    ManualComposeTheme {
        Cap12DataStorePrefs()
    }
}
