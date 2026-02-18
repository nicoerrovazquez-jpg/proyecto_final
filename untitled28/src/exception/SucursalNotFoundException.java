package exception;

public class SucursalNotFoundException extends RuntimeException {
    public SucursalNotFoundException(String mensaje) {
        super(mensaje);
    }
}
