package excepciones;

public class SavedIsFullException extends Exception {
    public SavedIsFullException() {
        super("No queda espacio para guardar más canciones.");
    }
}
