package excepciones;

public class TiendaException extends RuntimeException {
    public TiendaException(String mensaje) {
        super(mensaje);
    }
}