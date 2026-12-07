package com.example.capitulos

// Imports do Android para permissão CAMERA e criação de arquivo privado
import android.Manifest
import android.content.pm.PackageManager
import java.io.File

// Imports de Activity Result, AndroidX e ciclo de vida
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

// Imports do CameraX para prévia ao vivo e captura de fotografia
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview as CameraPreview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView

// Imports de Compose, Material 3, diálogo em tela cheia e Coil 2 (coil.compose)
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.example.dados.MetaEntity
import com.example.ui.theme.ManualComposeTheme

@Composable
fun Cap18MetaFocoComCamera() {
    // No @Preview, exibe os dados de amostra sem acessar Room, DataStore nem câmera física
    if (LocalInspectionMode.current) {
        val amostra = listOf(
            MetaEntity(1, "Ler manual Compose", "Estudos", true),
            MetaEntity(2, "Caminhar 20 min", "Saúde")
        )
        ConteudoFinalMetaFoco(
            metas = amostra,
            minutosDiarios = 30,
            aoAdicionar = { _, _ -> },
            aoAlternar = {},
            aoRemover = {},
            aoSalvarMinutos = {},
            conteudoExtraMeta = { _, _ ->
                OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Anexar Foto Comprovante")
                }
            }
        )
        return
    }

    val vm: MetaFocoFinalViewModel = viewModel()
    val metas by vm.metas.collectAsStateWithLifecycle()
    val minutosSalvos by vm.minutosDiarios.collectAsStateWithLifecycle()
    val minutosDiarios = minutosSalvos ?: return

    // Guarda a meta selecionada para fotografar o comprovante em diálogo de tela cheia
    var metaParaFotografar by remember { mutableStateOf<MetaEntity?>(null) }

    ConteudoFinalMetaFoco(
        metas = metas,
        minutosDiarios = minutosDiarios,
        aoAdicionar = { titulo, cat -> vm.adicionar(titulo, cat) },
        aoAlternar = { vm.alternar(it) },
        aoRemover = { vm.remover(it) },
        aoSalvarMinutos = { vm.salvarMinutos(it) },
        conteudoExtraMeta = { meta, fecharFolha ->
            // Exibe a foto já vinculada à meta com Coil 2 (coil.compose.AsyncImage)
            meta.caminhoFoto?.let { caminho ->
                AsyncImage(
                    model = File(caminho),
                    contentDescription = "Foto de comprovação da meta",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(MaterialTheme.shapes.medium)
                )
            }

            OutlinedButton(
                onClick = {
                    fecharFolha()
                    metaParaFotografar = meta
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.PhotoCamera, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (meta.caminhoFoto != null) "Trocar Foto Comprovante" else "Anexar Foto Comprovante")
            }
        }
    )

    // Abre a câmera nativa em diálogo de tela cheia e grava o caminho no Room via vm.anexarFoto
    metaParaFotografar?.let { meta ->
        Dialog(
            onDismissRequest = { metaParaFotografar = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            TelaCapturaComprovante(
                tituloMeta = meta.titulo,
                aoCapturar = { caminho ->
                    vm.anexarFoto(meta, caminho)
                    metaParaFotografar = null
                },
                aoCancelar = { metaParaFotografar = null }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TelaCapturaComprovante(
    tituloMeta: String,
    aoCapturar: (String) -> Unit,
    aoCancelar: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var temPermissao by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }

    val pedirPermissao = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { concedida ->
        temPermissao = concedida
    }

    var capturadorFoto by remember { mutableStateOf<ImageCapture?>(null) }
    var mensagemErro by remember { mutableStateOf<String?>(null) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Comprovante") },
                navigationIcon = {
                    IconButton(onClick = aoCancelar) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Fechar câmera")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(tituloMeta, style = MaterialTheme.typography.titleMedium)

            if (!temPermissao) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Autorize o uso da câmera para registrar a conclusão da meta.")
                        Button(onClick = { pedirPermissao.launch(Manifest.permission.CAMERA) }) {
                            Text("Permitir Câmera")
                        }
                    }
                }
            } else {
                val previewView = remember { PreviewView(context) }

                DisposableEffect(lifecycleOwner) {
                    var descartado = false
                    var providerAtivo: ProcessCameraProvider? = null
                    val cameraProviderFuture = ProcessCameraProvider.getInstance(context)

                    cameraProviderFuture.addListener({
                        if (descartado) return@addListener
                        val provider = cameraProviderFuture.get()
                        providerAtivo = provider

                        val preview = CameraPreview.Builder().build().also {
                            it.surfaceProvider = previewView.surfaceProvider
                        }
                        val imageCapture = ImageCapture.Builder().build()
                        capturadorFoto = imageCapture

                        try {
                            provider.unbindAll()
                            provider.bindToLifecycle(
                                lifecycleOwner,
                                CameraSelector.DEFAULT_BACK_CAMERA,
                                preview,
                                imageCapture
                            )
                        } catch (e: Exception) {
                            mensagemErro = "Câmera indisponível: ${e.message}"
                        }
                    }, ContextCompat.getMainExecutor(context))

                    onDispose {
                        descartado = true
                        capturadorFoto = null
                        providerAtivo?.unbindAll()
                    }
                }

                AndroidView(
                    factory = { previewView },
                    modifier = Modifier.fillMaxWidth().weight(1f).clip(MaterialTheme.shapes.medium)
                )

                mensagemErro?.let { erro ->
                    Text(erro, color = MaterialTheme.colorScheme.error)
                }

                Button(
                    onClick = {
                        val captura = capturadorFoto ?: return@Button
                        val arquivoDestino = File(
                            context.filesDir,
                            "comprovante_${System.currentTimeMillis()}.jpg"
                        )
                        val opcoes = ImageCapture.OutputFileOptions.Builder(arquivoDestino).build()

                        captura.takePicture(
                            opcoes,
                            ContextCompat.getMainExecutor(context),
                            object : ImageCapture.OnImageSavedCallback {
                                override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                                    aoCapturar(arquivoDestino.absolutePath)
                                }

                                override fun onError(exception: ImageCaptureException) {
                                    mensagemErro = "Falha ao capturar: ${exception.message}"
                                }
                            }
                        )
                    },
                    enabled = capturadorFoto != null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Fotografar e Concluir Meta")
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun Cap18Preview() {
    ManualComposeTheme {
        Cap18MetaFocoComCamera()
    }
}
