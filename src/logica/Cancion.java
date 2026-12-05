package logica;

import java.io.Serializable;

public class Cancion implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String artista;
    private String genero;
    private int duracion;
    private String rutaAudio;
    private String rutaImagen;

    public Cancion (String nombre, String artista, String genero, int duracion, String rutaAudio, String rutaImagen) {
        this.nombre = nombre;
        this.artista = artista;
        this.genero = genero;
        this.duracion = duracion;
        this.rutaAudio = rutaAudio;
        this.rutaImagen = rutaImagen;
    }

    public String getDuracionTxt() {
        int minutos = duracion / 60;
        int segundos = duracion % 60;
        if (segundos < 10) {
            return minutos + ":0" + segundos;
        }
        return minutos + ":" + segundos;
    }

    //Getters
    public String getNombre() {
        return nombre;
    }
    public String getArtista() {
        return artista;
    }
    public String getGenero() {
        return genero;
    }
    public int getDuracion() {
        return duracion;
    }
    public String getRutaAudio() {
        return rutaAudio;
    }
    public String getRutaImagen() {
        return rutaImagen;
    }
}
