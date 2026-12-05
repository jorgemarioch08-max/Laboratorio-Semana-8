package logica;

import java.io.*;
import excepciones.*;

public class PlayList {
    private static final int max = 50;
    private static final String file = "canciones.dat";

    private Cancion[] saved;
    private int totalSaved;
    private Cancion[] reproduccion;
    private int totalReproduccion;

    public PlayList() {
        saved = new Cancion[max];
        reproduccion = new Cancion[max];
        totalSaved = 0;
        totalReproduccion = 0;
        cargar();
    }

    public void addSaved(String nombre, String artista, String genero, String rutaAudio, String rutaImagen) throws Exception {
        if (nombre.isEmpty() || artista.isEmpty() || genero.isEmpty()) {
            throw new EmptySpacesException();
        }
        if (rutaAudio == null || rutaImagen == null) {
            throw new InvalidPathException();
        }
        if (totalSaved == max) {
            throw new SavedIsFullException();
        }
        int duracion = Reproductor.calcularDuracion(rutaAudio);
        saved[totalSaved] = new Cancion(nombre, artista, genero, duracion, rutaAudio, rutaImagen);
        totalSaved++;
        guardar();
    }

    public Cancion deleteSaved(int pos) {
        Cancion eliminada = saved[pos];
        for (int i = pos; i < totalSaved-1; i++) {
            saved[i] = saved[i+1];
        }
        totalSaved--;
        saved[totalSaved] = null;

        int posRep = buscarEnReproduccion(eliminada);
        if (posRep != -1) {
            eliminarDeReproduccion(posRep);
        }
        guardar();
        return eliminada;
    }

    public void addToReproduccion(int posSaved) throws Exception  {
        Cancion cancion = saved[posSaved];
        if (buscarEnReproduccion(cancion) != -1) {
            throw new Exception ("La canción ya está en la lista de reproducción.");
        }
        if (totalReproduccion == max) {
            throw new Exception("La lista de reproducción está llena.");
        }
        reproduccion[totalReproduccion] = cancion;
        totalReproduccion++;
    }

    public Cancion eliminarDeReproduccion(int pos) {
        Cancion eliminada = reproduccion[pos];
        for (int i = pos; i < totalReproduccion-1; i++) {
            reproduccion[i] = reproduccion[i+1];
        }
        totalReproduccion--;
        reproduccion[totalReproduccion] = null;
        return eliminada;
    }

    public int buscarEnReproduccion(Cancion cancion) {
        for (int i = 0; i < totalReproduccion; i++) {
            if (reproduccion[i] == cancion) {
                return i;
            }
        }
        return -1;
    }

    private void guardar() {
        Cancion[] aux = new Cancion[totalSaved];
        for (int i = 0; i < totalSaved; i++) {
            aux[i] = saved[i];
        }
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(aux);
        } catch (Exception e) {
            System.out.println("No se pudo guardar el archivo: " + e.getMessage());
        }
    }

    private void cargar() {
        File archivo = new File(file);
        if (!archivo.exists()) {
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {
            Cancion[] aux = (Cancion[]) in.readObject();
            for (int i = 0; i < aux.length && i < max; i++) {
                saved[i] = aux[i];
                totalSaved++;
            }
        } catch (Exception e) {
            System.out.println("Archivo dañado, se inicia con la lista vacía.");
            totalSaved = 0;
        }
    }

    //Getters
    public Cancion getSaved(int pos) {
        return saved[pos];
    }
    public int getTotalSaved() {
        return totalSaved;
    }
    public Cancion getReproduccion(int pos) {
        return reproduccion[pos];
    }
    public int getTotalReproduccion() {
        return totalReproduccion;
    }
}
