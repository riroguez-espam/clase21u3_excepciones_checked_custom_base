public class CupoAgotadoException extends Exception {
    private final String curso;
    private final int cuposDisponibles;

    // TODO 1: Almacenar curso y cuposDisponibles en los atributos de la excepcion
    // y completar getDetalle() devolviendo "Curso: <curso> | Cupos: <cuposDisponibles>".
    public CupoAgotadoException(String mensaje, String curso, int cuposDisponibles) {
        super(mensaje);
        this.curso = "";
        this.cuposDisponibles = 0;
    }

    public String getCurso() {
        return curso;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public String getDetalle() {
        return "PENDIENTE_CUPO_EXC";
    }
}
