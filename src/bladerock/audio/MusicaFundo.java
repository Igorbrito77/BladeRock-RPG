package bladerock.audio;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class MusicaFundo {

    private static final String[] FORMATOS = {".mp3", ".wav"};

    // No macOS, o JAR fica em BladeRock.app/Contents/app, a quatro pastas da que contém o aplicativo.
    private static final int NIVEIS_ACIMA_DO_JAR = 4;

    private Reproducao atual;

    // O nome vem sem o formato. As músicas são opcionais: sem o arquivo, o jogo segue sem som.
    public void music(String nome, boolean ligado) {

        if(atual != null) {
            atual.para();
            atual = null;
        }

        if(!ligado)
            return;

        URL arquivo = procura(nome);

        if(arquivo != null) {
            atual = new Reproducao(arquivo);
            atual.start();
        }
    }

    // As músicas de quem joga, em musicas/, têm prioridade sobre as que vêm com o jogo, em recursos/musicas/.
    private URL procura(String nome) {

        for(File pasta : pastasDeMusicas()) {
            for(String formato : FORMATOS) {
                File arquivo = new File(pasta, nome + formato);

                if(arquivo.exists())
                    return endereco(arquivo);
            }
        }

        for(String formato : FORMATOS) {
            URL arquivo = getClass().getResource("/musicas/" + nome + formato);

            if(arquivo != null)
                return arquivo;
        }

        return null;
    }

    // Com dois cliques, o jogo pode abrir a partir de outra pasta. Por isso, depois da pasta atual,
    // procura também ao lado do JAR ou do executável.
    private List<File> pastasDeMusicas() {

        List<File> pastas = new ArrayList<File>();
        pastas.add(new File("musicas"));

        File pasta = pastaDoJogo();

        for(int i = 0; i < NIVEIS_ACIMA_DO_JAR && pasta != null; i++) {
            pastas.add(new File(pasta, "musicas"));
            pasta = pasta.getParentFile();
        }

        return pastas;
    }

    private File pastaDoJogo() {

        try {
            URL local = MusicaFundo.class.getProtectionDomain().getCodeSource().getLocation();
            return new File(local.toURI()).getParentFile();
        } catch(Exception error) {
            return null;
        }
    }

    private URL endereco(File arquivo) {

        try {
            return arquivo.toURI().toURL();
        } catch(MalformedURLException error) {
            return null;
        }
    }

}
