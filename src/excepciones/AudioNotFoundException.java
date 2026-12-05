package excepciones;

public class AudioNotFoundException extends Exception {
    public AudioNotFoundException() {
        super("No se encontró el archivo.");
    }
}
