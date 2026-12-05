package excepciones;

public class InvalidPathException extends Exception {
    public InvalidPathException() {
        super("Seleccione un archivo válido.");
    }
}
