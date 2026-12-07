package com.example.capitulos

// Imports de layout (Column, Row, FlowRow), acessibilidade (toggleable) e Material 3
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ManualComposeTheme

// Autoriza FlowRow na versão atual do Foundation (VERIFICAR: estabilizado em versões mais novas do Compose)
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Cap05SwitchCheckbox() {
    var concluida by remember { mutableStateOf(false) }
    var urgente by remember { mutableStateOf(true) }
    val categorias = remember { listOf("Estudos", "Saúde", "Trabalho") }
    var categoriaAtiva by remember { mutableStateOf("Estudos") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // toggleable na Row inteira permite tocar no texto (não só no quadradinho) e informa o papel Checkbox ao TalkBack
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(
                    value = concluida,
                    role = Role.Checkbox,
                    onValueChange = { concluida = it }
                )
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // onCheckedChange = null porque o clique já é tratado pela Row inteira acima
            Checkbox(checked = concluida, onCheckedChange = null)
            Text("Marcar meta como concluída", modifier = Modifier.padding(start = 8.dp))
        }

        // toggleable com Role.Switch permite tocar no texto e une rótulo e controle no TalkBack
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(
                    value = urgente,
                    role = Role.Switch,
                    onValueChange = { urgente = it }
                )
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Prioridade urgente")
            Switch(checked = urgente, onCheckedChange = null)
        }

        // FlowRow quebra para a linha seguinte caso existam mais chips do que cabe na largura da tela
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categorias.forEach { cat ->
                FilterChip(
                    selected = (cat == categoriaAtiva),
                    onClick = { categoriaAtiva = cat },
                    label = { Text(cat) }
                )
            }
        }

        Text(
            text = "Resumo: $categoriaAtiva • ${if (concluida) "Feita" else "Pendente"} • ${if (urgente) "Urgente" else "Normal"}"
        )
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap05Preview() {
    ManualComposeTheme {
        Cap05SwitchCheckbox()
    }
}
