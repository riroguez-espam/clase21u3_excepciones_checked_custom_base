public class ServicioMatricula {
    private final RegistroInscripcion registro;

    public ServicioMatricula(RegistroInscripcion registro) {
        this.registro = registro;
    }

    // TODO 3: Propagar CupoAgotadoException con throws delegando en registro.inscribir(...).
    // Retornar "Servicio OK -> " + registro.inscribir(estudiante, curso, cuposDisponibles).
    public String procesarInscripcion(String estudiante, String curso, int cuposDisponibles) throws CupoAgotadoException {
        return "PENDIENTE_SERVICIO";
    }
}
