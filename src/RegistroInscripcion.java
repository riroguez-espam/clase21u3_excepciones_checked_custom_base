public class RegistroInscripcion {

    // todo 2: valida cupos disponibles y lanza CupoAgotadoException si no hay cupo
    public String inscribir(String estudiante, String curso, int cuposDisponibles) throws CupoAgotadoException {
        // Rechaza la inscripcion cuando no existen cupos disponibles en el curso
        if (cuposDisponibles <= 0) {
            throw new CupoAgotadoException("No hay cupos disponibles", curso, cuposDisponibles);
        }
        // Confirma la inscripcion del estudiante al existir al menos un cupo
        return "Inscripcion confirmada: " + estudiante + " en " + curso;
    }
}
