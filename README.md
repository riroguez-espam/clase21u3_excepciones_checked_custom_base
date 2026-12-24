# Proyecto Base Sesion 21 — Excepciones Checked/Unchecked, throw/throws y Excepciones Personalizadas (POO)

**Asignatura:** Programacion Orientada a Objetos (`CDS-0201`) • Unidad 3  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

Completa los **4 bloques `TODO`** dentro de `src/` y desarrolla el estudio individual indicado en `guia_ta_propagacion_throws_poo_clase21.md` (incluida en la raiz).

Cada `TODO` permite compilar y ejecutar el proyecto de manera independiente:
- `TODO 1` (`src/CupoAgotadoException.java`): completar atributos y `getDetalle()` de la excepcion verificada.
- `TODO 2` (`src/RegistroInscripcion.java`): usar `throw` para lanzar `CupoAgotadoException` cuando no haya cupos.
- `TODO 3` (`src/ServicioMatricula.java`): propagar con `throws` delegando hacia `RegistroInscripcion`.
- `TODO 4` (`src/ValidadorCodigo.java`): lanzar la excepcion no verificada `CodigoEstudianteInvalidoException` ante codigos invalidos.

```bash
javac -d out src/*.java
java -cp out Main
```

Salida esperada al completar los 4 `TODO`:
```text
Codigo valido: EST-004
Servicio OK -> Inscripcion confirmada: EST-004 en POO
Matricula detenida: No hay cupos disponibles (Curso: EDA | Cupos: 0)
Validacion fallida: Formato invalido (esperado EST-NNN) -> ABC-99
```

Al finalizar, sube el proyecto resuelto directamente a tu **repositorio publico en GitHub** y adjunta tu informe PDF junto con el enlace publico en Moodle.
