/**
 * Excepcion verificada que representa la falta de cupos disponibles en un curso.
 */
public class CupoAgotadoException extends Exception {
    private final String curso;
    private final int cuposDisponibles;

    // todo 1: guarda curso y cupos disponibles y formatea el detalle de la excepcion
    public CupoAgotadoException(String mensaje, String curso, int cuposDisponibles) {
        super(mensaje);
        // Almacena el curso y los cupos restantes para exponerlos al capturar la excepcion
        this.curso = curso;
        this.cuposDisponibles = cuposDisponibles;
    }

    public String getCurso() {
        return curso;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public String getDetalle() {
        // Retorna el resumen compacto del curso sin cupos
        return "Curso: " + curso + " | Cupos: " + cuposDisponibles;
    }
}
