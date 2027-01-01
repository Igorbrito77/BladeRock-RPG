# 🎸 BladeRock RPG

[English](README.md) · **Português**

RPG de escolhas em **Java**, com interface em **Swing**. Você é o guitarrista e líder de uma banda de rock que chegou à final de um concurso. No dia do show, seus amigos somem, e cada decisão pode levar ao palco ou ao fim do jogo.

Foi feito para a disciplina de Computação II, no segundo período de Ciência da Computação na UFRRJ.

<img src="prints/inicio.png" width="600" alt="Tela inicial, com uma guitarra de asas e o botão Start">

## Como é o jogo

**Escolhas:** cada cena traz até três opções, que mudam o caminho da história. Algumas terminam o jogo na hora.

<img src="prints/escolha.png" width="600" alt="Cena do ensaio, com três músicas para escolher e o painel de vida e ataque ao lado">

**Batalhas:** você e o inimigo atacam em turnos. Todo golpe tem 30% de chance de sair fraco e tirar só 1 ponto de vida.

<img src="prints/batalha.png" width="600" alt="Batalha, com o resultado do turno e a vida do jogador e do inimigo">

**Evolução:** vitórias e itens encontrados pelo caminho, como palhetas de metal e um microfone sônico, aumentam seu ataque.

## Como jogar

Baixe o arquivo do seu sistema na página de [Releases](https://github.com/Igorbrito77/BladeRock-RPG/releases):

| Sistema | Arquivo | Como abrir |
|---|---|---|
| Windows | `BladeRock-Windows.zip` | Extraia e clique duas vezes em `BladeRock.exe` |
| macOS com chip Apple | `BladeRock-macOS.zip` | Extraia e abra o `BladeRock.app` |
| Ubuntu 24.04 ou mais recente | `BladeRock-Linux.deb` | Instale e abra pelo menu de aplicativos |
| Outros | `BladeRock.jar` | Com o [Java](https://adoptium.net) 8 ou mais recente, rode `java -jar BladeRock.jar` |

Só o JAR precisa do Java instalado. O Windows e o macOS podem avisar que o desenvolvedor é desconhecido, porque os arquivos não têm assinatura digital.

### Compilar o projeto

Você precisa do [Java (JDK)](https://adoptium.net) 8 ou mais recente. No Linux ou no macOS:

```bash
git clone https://github.com/Igorbrito77/BladeRock-RPG.git
cd BladeRock-RPG
./gerar-jar.sh
java -jar BladeRock.jar
```

O script gera o `BladeRock.jar`, um arquivo único com o jogo, as imagens e as bibliotecas. Os executáveis são gerados a partir dele pelo [GitHub Actions](.github/workflows/executaveis.yml), a cada tag de versão, como `v1.0`.

Para compilar e rodar sem gerar o JAR:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp "out:recursos:lib/*" bladerock.Engine
```

### Músicas

O jogo funciona sem som. As músicas originais não estão no repositório, porque têm direitos autorais. Para ouvi-las, coloque os seus arquivos na pasta `musicas/`, em MP3 ou WAV, com estes nomes:

| Arquivo | Música escolhida no ensaio |
|---|---|
| `jimi2.mp3` | Purple Haze |
| `everlong.mp3` | Everlong |
| `byTheWay2.mp3` | By the Way |

Essa pasta fica só no seu computador. Músicas de licença livre podem ir em `recursos/musicas/`, com os mesmos nomes, e fazem parte do repositório. Se houver arquivo nas duas, toca o de `musicas/`.

As músicas de `musicas/` não entram no JAR nem nos executáveis. Para ouvi-las, crie uma pasta `musicas/` ao lado do `BladeRock.jar`, do `BladeRock.exe` ou do `BladeRock.app`. No Ubuntu, com o `.deb`, a pasta é `/opt/bladerock/musicas/`.

## Como o código funciona

A história é uma rede de 38 cenas ligadas por escolhas, montada em `Engine.java`. As classes ficam em `src/bladerock/`, separadas por assunto:

| Pasta | O que tem |
|---|---|
| `historia/` | `Book` guarda a cena atual e avança a história. `Event` é uma cena, e `Choice`, uma opção que leva à próxima |
| `personagens/` | `Character` cuida de vida, ataque e batalha. `Player` e `Enemy` herdam dela |
| `itens/` | Os itens que o jogador encontra |
| `telas/` | A janela do jogo, a abertura e os botões |
| `audio/` | A música de fundo, tocada em segundo plano para não travar a tela |

As imagens ficam em `recursos/imagens/`. O Java não lê MP3 sozinho, então as bibliotecas que fazem isso estão em [`lib/`](lib/LEIAME.md).

O projeto exercita herança, classes abstratas, polimorfismo, enums e eventos de interface.
