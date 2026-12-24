/**
 * Excepcion verificada que representa la falta de cupos disponibles en un curso.
 */
public class CupoAgotadoException extends Exception {
    private final String curso;
    private final int cuposDisponibles;

    /**
     * Construye una nueva excepcion de cupo agotado con el detalle del curso.
     *
     * @param mensaje Mensaje descriptivo del error.
     * @param curso Nombre o codigo del curso sin cupos.
     * @param cuposDisponibles Cantidad de cupos disponibles al momento de la inscripcion.
     */
    public CupoAgotadoException(String mensaje, String curso, int cuposDisponibles) {
        super(mensaje);
        this.curso = curso;
        this.cuposDisponibles = cuposDisponibles;
    }

    public String getCurso() {
        return curso;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    /**
     * Devuelve el detalle formateado del curso y sus cupos disponibles.
     *
     * @return Cadena con el formato "Curso: <curso> | Cupos: <cuposDisponibles>".
     */
    public String getDetalle() {
        return "Curso: " + curso + " | Cupos: " + cuposDisponibles;
    }
}
