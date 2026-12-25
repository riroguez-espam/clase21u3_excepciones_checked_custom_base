public class ValidadorCodigo {

    // todo 4: valida el patron EST-NNN y lanza excepcion unchecked si el codigo es invalido
    public String validar(String codigo) {
        // Verifica que el codigo no sea nulo, no este vacio y cumpla el formato EST-NNN
        if (codigo == null || codigo.isEmpty() || !codigo.matches("EST-\\d{3}")) {
            throw new CodigoEstudianteInvalidoException("Formato invalido (esperado EST-NNN)", codigo);
        }
        // Retorna la confirmacion cuando el codigo cumple el formato requerido
        return "Codigo valido: " + codigo;
    }
}
