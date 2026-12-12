# Manual Jetpack Compose

Repositório de código-fonte em Kotlin do aplicativo **MetaFoco**, projeto prático que acompanha a obra **"Manual Prático de Jetpack Compose — Do Júnior ao Avançado"**.

Este repositório contém a aplicação Android completa estruturada de forma modular em 18 capítulos práticos, permitindo explorar o Jetpack Compose com Material 3, arquitetura MVVM, persistência local e recursos nativos através de uma vitrine interativa integrada.

---

## 🎯 Apresentação e Finalidade Educacional

A finalidade deste repositório é fornecer um código-fonte real, compilável e organizado para estudo e referência de desenvolvimento Android moderno:

- **Evolução Progressiva:** Os exemplos variam desde a construção do primeiro `@Composable` até um aplicativo completo em tela cheia (**MetaFoco**).
- **Arquitetura Recomendada:** Implementa separação de camadas com `ViewModel`, `StateFlow`, `Repository`, banco relacional `Room` e preferências em `DataStore`.
- **Interatividade Total:** A atividade principal (`MainActivity`) carrega um índice interativo (`IndiceLivroScreen`), permitindo alternar e experimentar cada um dos 18 capítulos diretamente no dispositivo ou emulador.

---

## 👤 Público-Alvo

- Estudantes de desenvolvimento Android e Kotlin.
- Desenvolvedores Júnior e Pleno que buscam consolidar o uso do Jetpack Compose e Material 3.
- Programadores migrando do modelo tradicional de XML/Views para a UI declarativa.

---

## 🛠️ Tecnologias e Dependências

As bibliotecas e plugins utilizados no projeto correspondem às versões declaradas no Version Catalog (`gradle/libs.versions.toml`) e no arquivo de build do módulo `app`:

- **Android Gradle Plugin (AGP):** `9.1.1`
- **Kotlin:** `2.4.21`
- **Compose BOM:** `2024.09.00`
- **KSP (Kotlin Symbol Processing):** `2.3.5`
- **Material Design 3:** Material 3 (`androidx.compose.material3`)
- **Navegação:** Navigation Compose (`2.8.9`)
- **Arquitetura & Ciclo de Vida:** Lifecycle Runtime Compose, ViewModel Compose (`2.8.7`) e Activity Compose (`1.10.1`)
- **Persistência de Dados:**
  - Room Database (`2.7.0`) com KSP
  - DataStore Preferences (`1.1.7`)
- **Recursos Nativos:** CameraX (`1.5.0`) (`camera-core`, `camera-camera2`, `camera-lifecycle`, `camera-view`)
- **Carregamento de Imagens:** Coil Compose (`2.7.0`)
- **Testes Unitários:** Robolectric (`4.16.1`), Coroutines Test (`1.10.2`) e JUnit (`4.13.2`)

---

## 📚 Estrutura dos 18 Capítulos Práticos

O aplicativo organiza as telas de estudo no pacote `com.example.capitulos`, conectadas ao catálogo interativo (`com.example.modelo.CatalogoCapitulos`):

| Cap. | Arquivo Fonte Kotlin | Tema e Conteúdo | APIs e Componentes Principais |
| :---: | :--- | :--- | :--- |
| **01** | `Cap01Texto.kt` | Primeiro Composable e estilização de texto | `@Composable`, `Text`, `MaterialTheme`, `@Preview` |
| **02** | `Cap02ColumnRow.kt` | Organização visual em colunas e linhas | `Column`, `Row`, `Spacer`, `Icon`, `Alignment` |
| **03** | `Cap03BotaoIcone.kt` | Botões e gerenciamento de estado local | `Button`, `OutlinedButton`, `remember`, `mutableStateOf` |
| **04** | `Cap04CampoTexto.kt` | Entrada de dados e validação de formulário | `OutlinedTextField`, `isNotBlank()`, `singleLine` |
| **05** | `Cap05SwitchCheckbox.kt` | Seleção múltipla, interruptores e chips | `Checkbox`, `Switch`, `FilterChip`, `FlowRow` |
| **06** | `Cap06CardLazyColumn.kt` | Lista rolável e cartões elevados | `LazyColumn`, `items`, `key`, `ElevatedCard`, `ListItem` |
| **07** | `Cap07LazyVerticalGrid.kt` | Painel de estatísticas em grade | `LazyVerticalGrid`, `GridCells.Fixed(2)`, `Card` |
| **08** | `Cap08ScaffoldBarra.kt` | Esqueleto de tela com TopBar, FAB e Snackbar | `Scaffold`, `TopAppBar`, `FloatingActionButton`, `SnackbarHost` |
| **09** | `Cap09DialogModalSheet.kt` | Diálogos e folhas inferiores para ações | `AlertDialog`, `ModalBottomSheet`, `OutlinedButton` |
| **10** | `Cap10Navegacao.kt` | Alternância de telas e barra de navegação | `NavHost`, `rememberNavController`, `NavigationBar` |
| **11** | `Cap11ViewModelEstado.kt` | MVVM, ViewModel e fluxo de estado reativo | `ViewModel`, `MutableStateFlow`, `asStateFlow()` |
| **12** | `Cap12DataStorePrefs.kt` | Salvar configurações locais no disco | `DataStore`, `intPreferencesKey`, `Slider`, `Switch` |
| **13** | `Cap13RoomBancoLocal.kt` | Banco de dados SQLite local com Room | `@Entity`, `@Dao`, `RoomDatabase`, `Flow`, `Robolectric` |
| **14** | `Cap14RepositoryViewModel.kt` | Repositório de dados e conversão em StateFlow | `Repository`, `AndroidViewModel`, `stateIn`, `WhileSubscribed` |
| **15** | `Cap15AnimacaoProgresso.kt` | Animações de progresso e transições | `animateFloatAsState`, `LinearProgressIndicator`, `AnimatedVisibility` |
| **16** | `Cap16CameraXComprovante.kt` | Permissões em tempo de execução e CameraX | `CameraX`, `AndroidView`, `PreviewView`, `ImageCapture`, `Coil` |
| **17** | `Cap17AppMetaFoco.kt` | Projeto Final (Parte 1): MetaFoco em tela cheia | `Scaffold`, `Room`, `DataStore`, `NavHost`, `LazyVerticalGrid` |
| **18** | `Cap18MetaFocoComCamera.kt` | Projeto Final (Parte 2): Anexo de fotos nas metas | `CameraX`, `Dialog`, `AsyncImage`, `anexarFoto`, `Room` |

---

## 📁 Organização dos Diretórios do Código

```text
manual-jetpack-compose/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/
│   │   │   │   ├── capitulos/      # Código-fonte dos 18 capítulos práticos (Cap01..Cap18)
│   │   │   │   ├── dados/          # Camada de dados (MetaRoom, MetaRepository e DataStore)
│   │   │   │   ├── modelo/         # Data classes e catálogo central dos capítulos
│   │   │   │   ├── ui/             # Vitrine, telas de navegação e tema visual
│   │   │   │   └── MainActivity.kt # Atividade inicial com navegação do índice
│   │   │   └── AndroidManifest.xml # Declarações e permissão CAMERA
│   │   └── test/                   # Testes unitários do banco Room (Cap. 13)
│   └── build.gradle.kts            # Configurações do módulo da aplicação
├── gradle/
│   └── libs.versions.toml          # Catalogo central de versões (Version Catalog)
├── build.gradle.kts                # Configurações raiz do projeto
├── README.md                       # Documentação principal do repositório
└── settings.gradle.kts             # Definição de repositórios e módulos
```

---

## 💻 Requisitos do Ambiente de Desenvolvimento

Para abrir e executar o projeto no seu computador:

- **Android Studio:** Versão do Android Studio compatível com a versão `9.1.1` do Android Gradle Plugin (AGP), conforme a tabela oficial de compatibilidade do Android Studio e do AGP.
- **JDK (Java Development Kit) para Build:** Requer **JDK 17 ou superior** para execução do processo de compilação do Gradle com AGP 9.1.1.
- **Compatibilidade do Bytecode Java (compileOptions):** O código-fonte está configurado com `sourceCompatibility` e `targetCompatibility` para **Java 11 (`JavaVersion.VERSION_11`)** no arquivo `app/build.gradle.kts`.
- **SDK do Android:** `minSdk = 24` (Android 7.0) e `compileSdk` / `targetSdk = 36`.
- **Dispositivo ou Emulador:**
  - Dispositivo físico Android ou emulador (AVD) com API 24+.
  - **Uso da Câmera (Capítulos 16 e 18):** Em dispositivos físicos com permissão de câmera concedida, o CameraX transmite e captura fotos diretamente. Em emuladores, certifique-se de que a câmera do AVD esteja configurada para simulação de cena (`VirtualScene`) ou webcam nas opções avançadas do Device Manager. Note que a pré-visualização estática (`@Preview`) do Android Studio utiliza dados de amostra isolados por `LocalInspectionMode`, pois não acessa o hardware da câmera.

---

## 🚀 Como Clonar e Abrir o Projeto

### 1. Obter o Repositório pelo GitHub

Abra o terminal e clone o projeto:

```bash
git clone https://github.com/marcosdagamasoares/manual-jetpack-compose.git
```

### 2. Abrir no Android Studio

1. Abra o **Android Studio**.
2. Selecione **Open** e escolha o diretório do projeto clonado.
3. Aguarde o **Gradle Sync** baixar as dependências declaradas no `libs.versions.toml`. A sincronização estará concluída quando aparecer a indicação de sucesso no painel inferior.

### 3. Executar o Aplicativo

1. Conecte um smartphone Android via cabo USB (com Depuração USB ativa) ou inicie um AVD no **Device Manager**.
2. Verifique se o dispositivo desejado está selecionado no menu superior.
3. Clique no botão de execução **Run 'app'** (`Shift + F10` no Windows/Linux ou `Cmd + R` no Mac).

---

## 📱 Navegação e Teste dos Capítulos

Não é necessário modificar o código do projeto para alternar entre os capítulos:

1. Ao iniciar o aplicativo, a tela **Índice do Livro** (`IndiceLivroScreen.kt`) exibe o catálogo completo dividido em seções (Júnior, Pleno, Avançado).
2. Toque em qualquer capítulo para abrir a tela de exemplo interativa (`CapituloHostScreen.kt`).
3. Para voltar ao índice, utilize do botão de voltar na barra superior da vitrine ou o gesto de voltar do sistema Android.

---

## ✍️ Créditos e Informações do Autor

- **Autor:** Marcos da Gama Soares
- **Marca Editorial:** MetaFoco
- **Repositório Oficial:** [https://github.com/marcosdagamasoares/manual-jetpack-compose](https://github.com/marcosdagamasoares/manual-jetpack-compose)
