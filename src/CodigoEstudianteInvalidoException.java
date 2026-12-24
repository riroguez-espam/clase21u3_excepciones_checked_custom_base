public class CodigoEstudianteInvalidoException extends RuntimeException {
    private final String codigoRecibido;

    public CodigoEstudianteInvalidoException(String mensaje, String codigoRecibido) {
        super(mensaje);
        this.codigoRecibido = codigoRecibido;
    }

    public String getCodigoRecibido() {
        return codigoRecibido;
    }
}
