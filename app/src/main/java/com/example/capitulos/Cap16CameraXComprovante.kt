package com.example.capitulos

// Imports do Android para permissão CAMERA e arquivo privado
import android.Manifest
import android.content.pm.PackageManager
import java.io.File

// Imports de Activity Result (permissão em runtime) e utilitários AndroidX/Lifecycle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner

// Imports do CameraX (prévia, seletor de câmera, captura de foto e ciclo de vida)
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview as CameraPreview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView

// Imports de Compose, Material 3, interoperabilidade AndroidView e Coil
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
// Coil 2 (2.7.0, io.coil-kt:coil-compose) usa o pacote coil.compose para AsyncImage
import coil.compose.AsyncImage
import com.example.ui.theme.ManualComposeTheme

@Composable
fun Cap16CameraXComprovante() {
    // No @Preview do editor não existe hardware de câmera: exibe apenas uma área ilustrativa
    if (LocalInspectionMode.current) {
        Box(
            modifier = Modifier.fillMaxWidth().height(220.dp).padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Prévia da Câmera (CameraX) no dispositivo real")
        }
        return
    }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    // Verifica na abertura se o usuário já autorizou a câmera anteriormente
    var temPermissao by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }

    // Registra o diálogo oficial do Android para pedir a permissão CAMERA em tempo de execução
    val pedirPermissao = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { concedida ->
        temPermissao = concedida
    }

    var capturadorFoto by remember { mutableStateOf<ImageCapture?>(null) }
    var fotoSalva by remember { mutableStateOf<File?>(null) }
    var mensagemStatus by remember {
        mutableStateOf("Aponte a câmera para registrar sua meta concluída.")
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (!temPermissao) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = MaterialTheme.shapes.medium
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Precisamos da câmera para fotografar o comprovante da sua meta.")
                    Button(
                        onClick = { pedirPermissao.launch(Manifest.permission.CAMERA) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Permitir Uso da Câmera")
                    }
                }
            }
        } else {
            val previewView = remember { PreviewView(context) }

            // DisposableEffect liga a câmera ao entrar na tela e libera ao sair (onDispose)
            DisposableEffect(lifecycleOwner) {
                var descartado = false
                var providerAtivo: ProcessCameraProvider? = null
                val cameraProviderFuture = ProcessCameraProvider.getInstance(context)

                cameraProviderFuture.addListener({
                    // Evita iniciar a câmera se o usuário já tiver saído da tela durante o carregamento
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
                        mensagemStatus = "Câmera indisponível neste dispositivo: ${e.message}"
                    }
                }, ContextCompat.getMainExecutor(context))

                // Libera o provedor já obtido sem bloquear a thread principal com .get()
                onDispose {
                    descartado = true
                    capturadorFoto = null
                    providerAtivo?.unbindAll()
                }
            }

            // AndroidView incorpora o componente clássico PreviewView dentro do Jetpack Compose
            AndroidView(
                factory = { previewView },
                modifier = Modifier.fillMaxWidth().height(230.dp)
            )

            Button(
                onClick = {
                    val captura = capturadorFoto ?: return@Button
                    // Grava em filesDir (pasta privada do app), sem exigir permissões extras de armazenamento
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
                                fotoSalva = arquivoDestino
                                mensagemStatus = "Comprovante salvo com sucesso!"
                            }

                            override fun onError(exception: ImageCaptureException) {
                                mensagemStatus = "Não foi possível fotografar: ${exception.message}"
                            }
                        }
                    )
                },
                enabled = capturadorFoto != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.PhotoCamera, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Capturar Comprovante")
            }

            Text(mensagemStatus, style = MaterialTheme.typography.bodyMedium)

            // Coil carrega o arquivo local de forma assíncrona na miniatura abaixo
            fotoSalva?.let { arquivo ->
                AsyncImage(
                    model = arquivo,
                    contentDescription = "Foto de comprovação da meta",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(110.dp)
                )
            }
        }
    }
}

// Preview isolado deste capítulo (mesmo padrão do Cap. 1)
@Preview(showBackground = true)
@Composable
private fun Cap16Preview() {
    ManualComposeTheme {
        Cap16CameraXComprovante()
    }
}
