package bladerock.audio;

import java.net.URL;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;

// Toca um arquivo em segundo plano, lendo aos poucos, para não travar a tela.
// O Java só lê WAV. O MP3 depende das bibliotecas da pasta lib/.
class Reproducao extends Thread {

    private final URL arquivo;
    private volatile boolean tocando = true;

    Reproducao(URL arquivo) {
        this.arquivo = arquivo;
        this.setDaemon(true);
    }

    void para() {
        this.tocando = false;
    }

    @Override
    public void run() {

        try(AudioInputStream original = AudioSystem.getAudioInputStream(arquivo);
            AudioInputStream som = AudioSystem.getAudioInputStream(semCompressao(original.getFormat()), original);
            SourceDataLine saida = AudioSystem.getSourceDataLine(som.getFormat())) {

            saida.open(som.getFormat());
            saida.start();

            byte[] trecho = new byte[8192];
            int lidos;

            while(tocando && (lidos = som.read(trecho)) != -1)
                saida.write(trecho, 0, lidos);

            if(tocando)
                saida.drain();
            else
                saida.flush();

        } catch(Exception error) {
            System.out.println("Não foi possível tocar " + arquivo + ": " + error.getMessage());
        }
    }

    private AudioFormat semCompressao(AudioFormat formato) {

        int canais = formato.getChannels();

        return new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, formato.getSampleRate(), 16, canais, canais * 2,
                formato.getSampleRate(), false);
    }

}
