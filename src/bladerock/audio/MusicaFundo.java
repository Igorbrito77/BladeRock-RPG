package bladerock.audio;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class MusicaFundo {

    private static final String PASTA = "musicas";

    private Clip clip;

    // As músicas são opcionais: sem o arquivo na pasta, o jogo segue sem som.
    public void music(String endereco, boolean ligado) {

        para();

        File arquivo = new File(PASTA, endereco);

        if(ligado && arquivo.exists())
            toca(arquivo);
    }

    private void toca(File arquivo) {

        try(AudioInputStream audio = AudioSystem.getAudioInputStream(arquivo)) {
            clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } catch(Exception error) {
            System.out.println("Não foi possível tocar " + arquivo + ": " + error.getMessage());
            clip = null;
        }
    }

    private void para() {

        if(clip != null) {
            clip.close();
            clip = null;
        }
    }

}
