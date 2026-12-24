# Guia de Trabajo Autonomo (TA) — Sesion 21: POO

**Asignatura:** Programacion Orientada a Objetos (`CDS-0201`)  
**Fecha:** Lunes `21/12/2026` (`17:00 – 19:00` • 2 horas) | **Carga SGA:** `1.0h TA` (`Estudio individual de propagacion de excepciones con throws`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

---

## Parte 1: Estudio Individual de Propagacion con `throws`

Analiza el recorrido de una excepcion verificada cuando se lanza en una capa interna y se propaga hasta el punto de control:

1. **Capa de dominio (`RegistroInscripcion.inscribir`):**
   - Detecta la condicion de negocio (`cuposDisponibles <= 0`).
   - Construye y lanza la instancia con `throw new CupoAgotadoException(...)`.
   - Declara `throws CupoAgotadoException` en la firma porque no decide como mostrar el error al usuario.
2. **Capa de servicio (`ServicioMatricula.procesarInscripcion`):**
   - Invoca al metodo del registro sin ocultarla con un `catch` generico.
   - Reafirma `throws CupoAgotadoException` en su firma para continuar la propagacion limpia por la pila de llamadas.
3. **Capa principal (`Main.main`):**
   - Captura `CupoAgotadoException` en un `try-catch` especifico y presenta un mensaje comprensible.

En tu informe PDF incluye un diagrama simple de la pila de llamadas (`Main -> ServicioMatricula -> RegistroInscripcion`) indicando donde ocurre `throw`, donde se declara `throws` y donde se captura con `catch`, junto con una tabla comparativa breve entre `CupoAgotadoException` (verificada / `extends Exception`) y `CodigoEstudianteInvalidoException` (no verificada / `extends RuntimeException`).

---

## Parte 2: Practica en Java (`TODO 1..4`)

Resuelve los 4 bloques `TODO` en `src/` de forma ordenada:
1. **`src/CupoAgotadoException.java` (`TODO 1`):** almacenar `curso` y `cuposDisponibles` y devolver el detalle.
2. **`src/RegistroInscripcion.java` (`TODO 2`):** lanzar `CupoAgotadoException` con `throw` cuando `cuposDisponibles <= 0`.
3. **`src/ServicioMatricula.java` (`TODO 3`):** propagar la excepcion con `throws` delegando en `registro.inscribir(...)`.
4. **`src/ValidadorCodigo.java` (`TODO 4`):** validar el patron `EST-NNN` y lanzar la excepcion no verificada `CodigoEstudianteInvalidoException` si no coincide.

Compila y verifica en consola:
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

---

## Parte 3: Entregables en Moodle (Plazo: Domingo 27/12/2026 — 23:59)
1. Subir el proyecto resuelto directamente a tu **repositorio publico de GitHub** (sesion de 2 horas: subida directa sin procesos de revision adicionales).
2. Subir el **informe PDF** (`Apellido_Nombre_Taller_S21_POO.pdf`) en Moodle con caratula ESPAM MFL, diagrama de propagacion con `throws`, tabla Checked vs Unchecked, capturas de consola y el enlace publico de GitHub.
