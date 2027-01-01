#!/usr/bin/env bash
# Gera o BladeRock.jar, um arquivo único com o jogo, as imagens e as bibliotecas de MP3.
# Uso: ./gerar-jar.sh
set -euo pipefail

cd "$(dirname "${BASH_SOURCE[0]}")"

RAIZ="$PWD"
JAR="BladeRock.jar"

for comando in javac jar; do
    if ! command -v "$comando" > /dev/null; then
        echo "Não encontrei o comando '$comando'. Instale o JDK: https://adoptium.net" >&2
        exit 1
    fi
done

TEMP="$(mktemp -d)"
trap 'rm -rf "$TEMP"' EXIT

# As bibliotecas são extraídas porque o Java não lê um JAR dentro de outro.
for biblioteca in lib/*.jar; do
    (cd "$TEMP" && jar xf "$RAIZ/$biblioteca")
done
rm -f "$TEMP/META-INF/MANIFEST.MF"

# A licença das bibliotecas (LGPL) precisa acompanhar o arquivo distribuído.
mkdir -p "$TEMP/META-INF/licencas"
cp lib/LICENSE-LGPL-2.1.txt lib/LEIAME.md "$TEMP/META-INF/licencas/"

# Só entra o que está em recursos/. As músicas pessoais, em musicas/, ficam de fora.
cp -R recursos/. "$TEMP/"
find "$TEMP" -name .gitkeep -delete

# Com --release 8, o JAR roda no Java 8 mesmo se for gerado em um JDK mais novo.
VERSAO=()
if javac --release 8 -version > /dev/null 2>&1; then
    VERSAO=(--release 8)
fi

find src -name "*.java" > "$TEMP/fontes.txt"
javac ${VERSAO[@]+"${VERSAO[@]}"} -nowarn -encoding UTF-8 -d "$TEMP" @"$TEMP/fontes.txt"
rm "$TEMP/fontes.txt"

jar cfe "$JAR" bladerock.Engine -C "$TEMP" .

echo "Pronto: $JAR. Para jogar: java -jar $JAR"
