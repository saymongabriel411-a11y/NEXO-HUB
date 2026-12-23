# NEXO HUB — versão inicial

Projeto Android nativo em Kotlin + Jetpack Compose.

## Recursos desta primeira versão
- Interface escura com identidade vermelha NEXO.
- Navegação: Início, Jogos, Ferramentas e Perfil.
- Biblioteca demonstrativa com Minecraft e Free Fire.
- Cartões de painel e atalhos.

## Compilar pelo GitHub
1. Crie um repositório vazio e envie os arquivos deste projeto para `main`.
2. Abra **Actions** e execute **Build NEXO HUB APK** (ou aguarde o push).
3. Abra a execução concluída e baixe o artefato `NEXO-HUB-APK`.
4. Dentro dele estará `app-debug.apk`.

## Compilar no Termux
É necessário ter JDK 17, Android SDK e Gradle configurados. Na pasta do projeto:
`gradle assembleDebug`

O APK será gerado em `app/build/outputs/apk/debug/app-debug.apk`.

## Observação
Esta é uma base inicial. Os cartões de FPS, bateria e armazenamento ainda são demonstrativos; não alegam medir FPS nem alterar o desempenho do aparelho.
