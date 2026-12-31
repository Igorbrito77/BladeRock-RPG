# 🎸 BladeRock RPG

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

Você precisa do [Java (JDK)](https://adoptium.net) 8 ou mais recente. Na pasta do projeto, no Linux ou no macOS:

```bash
git clone https://github.com/Igorbrito77/BladeRock-RPG.git
cd BladeRock-RPG
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out:recursos bladerock.Engine
```

### Músicas

O jogo funciona sem som. As músicas não estão no repositório, porque os arquivos são grandes e têm direitos autorais. Para ouvi-las, coloque os seus arquivos na pasta `musicas/`, com estes nomes:

| Arquivo | Música escolhida no ensaio |
|---|---|
| `jimi2.wav` | Purple Haze |
| `everlong.wav` | Everlong |
| `byTheWay2.wav` | By the Way |

O formato precisa ser WAV de 16 bits. Com o [ffmpeg](https://ffmpeg.org), dá para converter um MP3:

```bash
ffmpeg -i musica.mp3 -c:a pcm_s16le musicas/everlong.wav
```

## Como o código funciona

A história é uma rede de 38 cenas ligadas por escolhas, montada em `Engine.java`. As classes ficam em `src/bladerock/`, separadas por assunto:

| Pasta | O que tem |
|---|---|
| `historia/` | `Book` guarda a cena atual e avança a história. `Event` é uma cena, e `Choice`, uma opção que leva à próxima |
| `personagens/` | `Character` cuida de vida, ataque e batalha. `Player` e `Enemy` herdam dela |
| `itens/` | Os itens que o jogador encontra |
| `telas/` | A janela do jogo, a abertura e os botões |
| `audio/` | A música de fundo |

As imagens ficam em `recursos/imagens/`.

O projeto exercita herança, classes abstratas, polimorfismo, enums e eventos de interface.
