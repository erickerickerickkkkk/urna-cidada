package br.unijorge.urna.util;
import javax.sound.sampled.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SomUrna {
    private static final ExecutorService AUDIO = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "audio-urna"); t.setDaemon(true); return t;
    });
    public static void tocarTecla() { AUDIO.execute(() -> emitirTom(1000, 45)); }
    public static void tocarConfirmacao() {
        AUDIO.execute(() -> {
            emitirTom(1318.5, 95); emitirTom(987.8, 95);
            emitirTom(1318.5, 95); emitirTom(987.8, 180);
        });
    }
    private static void emitirTom(double freqHz, int duracaoMs) {
        float sampleRate = 44100f;
        byte[] buf = new byte[(int) (duracaoMs * sampleRate / 1000)];
        for (int i = 0; i < buf.length; i++)
            buf[i] = (byte) (Math.sin(2 * Math.PI * i * freqHz / sampleRate) * 80);
        AudioFormat af = new AudioFormat(sampleRate, 8, 1, true, false);
        try (SourceDataLine sdl = AudioSystem.getSourceDataLine(af)) {
            sdl.open(af); sdl.start(); sdl.write(buf, 0, buf.length); sdl.drain();
        } catch (Exception ignored) { }
    }
}
