public class Main {
    public static void main(String[] args) {
        RegistroInscripcion registro = new RegistroInscripcion();
        ServicioMatricula servicio = new ServicioMatricula(registro);
        ValidadorCodigo validador = new ValidadorCodigo();

        try {
            System.out.println(validador.validar("EST-004"));
            System.out.println(servicio.procesarInscripcion("EST-004", "POO", 5));
            System.out.println(servicio.procesarInscripcion("EST-007", "EDA", 0));
        } catch (CupoAgotadoException e) {
            System.out.println("Matricula detenida: " + e.getMessage() + " (" + e.getDetalle() + ")");
        } catch (CodigoEstudianteInvalidoException e) {
            System.out.println("Codigo rechazado: " + e.getMessage() + " -> " + e.getCodigoRecibido());
        }

        try {
            System.out.println(validador.validar("ABC-99"));
        } catch (CodigoEstudianteInvalidoException e) {
            System.out.println("Validacion fallida: " + e.getMessage() + " -> " + e.getCodigoRecibido());
        }
    }
}
