package logica;

import java.io.File;
import excepciones.*;
import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;

public class Reproductor implements LineListener {
    private PlayList playList;
    private Clip clip;
    private Cancion actual;
    private boolean stopByUser;
    private OyenteReproductor oyente;

    public Reproductor(PlayList playList){
        this.playList = playList;
        clip = null;
        actual = null;
        stopByUser = true;
    }

    public void cargar(Cancion cancion) throws AudioNotFoundException, Exception {
        cerrar();
        File arquivo = new File(cancion.getRutaAudio());
        if (!arquivo.exists()){
            throw new AudioNotFoundException();
        }
        AudioInputStream audio = AudioSystem.getAudioInputStream(arquivo);
        clip = AudioSystem.getClip();
        clip.open(audio);
        clip.addLineListener(this);
        actual = cancion;
    }

    public void play() {
        if (clip != null && !clip.isRunning()) {
            stopByUser = false;
            clip.start();
        }
    }

    public void pause() {
        if (clip != null && clip.isRunning()) {
            stopByUser = true;
            clip.stop();
        }
    }

    public void stop() {
        if (clip != null)  {
            stopByUser = true;
            clip.stop();
            clip.setFramePosition(0);
        }
    }

    public void cerrar() {
        if (clip != null) {
            stopByUser = true;
            clip.stop();
            clip.close();
            clip = null;
        }
        actual = null;
    }

    public void siguiente() throws AudioNotFoundException, Exception {
        int pos = playList.buscarEnReproduccion(actual);
        if (pos != -1 && pos+1 < playList.getTotalReproduccion()) {
            cargar(playList.getReproduccion(pos+1));
            play();
        } else  {
            cerrar();
        }
    }

    public void detenerSiEs(Cancion cancion) {
        if (actual == cancion) {
            cerrar();
        }
    }

    @Override
    public void update(LineEvent evento) {
        if (evento.getType() == LineEvent.Type.STOP && !stopByUser) {
            stopByUser = true;
            if (oyente != null) {
                oyente.cancionTerminada();
            }
        }
    }

    public static int calcularDuracion(String rutaAudio) throws Exception {
        try {
            AudioFileFormat formato = AudioSystem.getAudioFileFormat(new File(rutaAudio));
            long frames = formato.getFrameLength();
            float FPS = formato.getFormat().getFrameRate();
            return (int) (frames / FPS);
        } catch (Exception e) {
            throw new Exception("El archivo no es un .WAV válido.");
        }
    }

    //Getters
    public Cancion getActual() {
        return actual;
    }
    public boolean isReproduciendo() {
        return clip != null && clip.isRunning();
    }

    //Setters
    public void setOyente(OyenteReproductor oyente) {
        this.oyente = oyente;
    }
}
