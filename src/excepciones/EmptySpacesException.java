package excepciones;

public class EmptySpacesException extends Exception {
    public EmptySpacesException() {
        super("Ningún campo debe estar vacio.");
    }
}
