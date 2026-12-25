public class ServicioMatricula {
    private final RegistroInscripcion registro;

    public ServicioMatricula(RegistroInscripcion registro) {
        this.registro = registro;
    }

    // todo 3: delega en registro.inscribir y propaga CupoAgotadoException con throws
    public String procesarInscripcion(String estudiante, String curso, int cuposDisponibles) throws CupoAgotadoException {
        // Delega la inscripcion sin capturar la excepcion para que se propague hacia Main
        return "Servicio OK -> " + registro.inscribir(estudiante, curso, cuposDisponibles);
    }
}
