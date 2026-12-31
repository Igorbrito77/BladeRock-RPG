package bladerock.audio;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class MusicaFundo {

    private static final String[] FORMATOS = {".mp3", ".wav"};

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

        for(String formato : FORMATOS) {
            File arquivo = new File("musicas", nome + formato);

            if(arquivo.exists())
                return endereco(arquivo);
        }

        for(String formato : FORMATOS) {
            URL arquivo = getClass().getResource("/musicas/" + nome + formato);

            if(arquivo != null)
                return arquivo;
        }

        return null;
    }

    private URL endereco(File arquivo) {

        try {
            return arquivo.toURI().toURL();
        } catch(MalformedURLException error) {
            return null;
        }
    }

}
