# 🎸 BladeRock RPG

**English** · [Português](README.pt-BR.md)

Choice-based RPG in **Java**, with a **Swing** interface. You are the guitarist and leader of a rock band that has reached the final of a contest. On the day of the show your friends disappear, and each decision can lead to the stage or to the end of the game.

It was made for the Computing II class, in the second semester of the Computer Science degree at UFRRJ, in Brazil. The game is in Portuguese.

<img src="prints/inicio.png" width="600" alt="Opening screen, with a winged guitar and the Start button">

## What the game is like

**Choices:** each scene offers up to three options, which change the course of the story. Some of them end the game right away.

<img src="prints/escolha.png" width="600" alt="Rehearsal scene, with three songs to choose from and the health and attack panel on the side">

**Battles:** you and the enemy take turns attacking. Every hit has a 30% chance of being weak and taking only 1 health point.

<img src="prints/batalha.png" width="600" alt="Battle, with the result of the turn and the health of the player and the enemy">

**Progress:** victories and items found along the way, such as metal guitar picks and a sonic microphone, increase your attack.

## How to play

Download the file for your system from the [Releases](https://github.com/Igorbrito77/BladeRock-RPG/releases) page:

| System | File | How to open it |
|---|---|---|
| Windows | `BladeRock-Windows.zip` | Extract it and double-click `BladeRock.exe` |
| macOS with an Apple chip | `BladeRock-macOS.zip` | Extract it and open `BladeRock.app` |
| Ubuntu 24.04 or later | `BladeRock-Linux.deb` | Install it and open it from the applications menu |
| Others | `BladeRock.jar` | With [Java](https://adoptium.net) 8 or later, run `java -jar BladeRock.jar` |

Only the JAR needs Java installed. Windows and macOS may warn you about an unknown developer, because the files are not digitally signed.

### Building the project

You need the [Java Development Kit (JDK)](https://adoptium.net) 8 or later. On Linux or macOS:

```bash
git clone https://github.com/Igorbrito77/BladeRock-RPG.git
cd BladeRock-RPG
./gerar-jar.sh
java -jar BladeRock.jar
```

The script creates `BladeRock.jar`, a single file with the game, the images and the libraries. [GitHub Actions](.github/workflows/executaveis.yml) uses it to build the executables for each version tag, such as `v1.0`.

To compile and run without creating the JAR:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp "out:recursos:lib/*" bladerock.Engine
```

### Music

The game works without sound. The original songs are not in the repository because they are copyrighted. To hear them, put your own files in the `musicas/` folder, as MP3 or WAV, with these names:

| File | Song chosen at the rehearsal |
|---|---|
| `jimi2.mp3` | Purple Haze |
| `everlong.mp3` | Everlong |
| `byTheWay2.mp3` | By the Way |

That folder stays on your computer only. Freely licensed songs can go in `recursos/musicas/`, with the same names, and are part of the repository. If a file is in both folders, the one in `musicas/` is played.

Songs in `musicas/` are not included in the JAR or in the executables. To hear them, create a `musicas/` folder next to `BladeRock.jar`, `BladeRock.exe` or `BladeRock.app`. On Ubuntu, with the `.deb`, the folder is `/opt/bladerock/musicas/`.

## How the code works

The story is a network of 38 scenes connected by choices, assembled in `Engine.java`. The classes are in `src/bladerock/`, grouped by subject:

| Folder | What it has |
|---|---|
| `historia/` | The story. `Book` keeps the current scene and moves the story forward. `Event` is a scene, and `Choice` is an option that leads to the next one |
| `personagens/` | The characters. `Character` handles health, attack and battles. `Player` and `Enemy` inherit from it |
| `itens/` | The items the player finds |
| `telas/` | The game window, the opening screen and the buttons |
| `audio/` | The background music, played on a separate thread so the screen does not freeze |

The images are in `recursos/imagens/`. Java cannot read MP3 on its own, so the libraries that do it are in [`lib/`](lib/LEIAME.md).

The project practices inheritance, abstract classes, polymorphism, enums and interface events.
