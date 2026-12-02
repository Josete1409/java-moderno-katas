package dia1;

import java.util.List;

/**
 * Record (Java 16): clase de datos inmutable.
 * El compilador genera automáticamente:
 *  - constructor con los 3 campos
 *  - accesores nombre(), edad(), ciudad() (sin prefijo "get")
 *  - equals(), hashCode() y toString() basados en el contenido
 *
 * En Java 7 esto serían unas 30 líneas: campos private final,
 * constructor, 3 getters, equals, hashCode y toString.
 */
public record Persona(String nombre, int edad, String ciudad) {

    /**
     * Datos de prueba.
     * List.of(...) (Java 9) crea una lista INMUTABLE: no se puede añadir,
     * quitar ni ordenar en el sitio. Por eso en Ordenaciones copiamos antes de ordenar.
     *
     * En Java 7 se haría con:
     *   List<Persona> lista = new ArrayList<Persona>();
     *   lista.add(new Persona("Lucía", 34, "Madrid"));
     *   ... (una línea add por persona)
     *   return Collections.unmodifiableList(lista);
     * o con Arrays.asList(...), que tiene tamaño fijo pero permite modificar elementos.
     */
    public static List<Persona> ejemplo() {
        return List.of(
                new Persona("Lucía", 34, "Madrid"),
                new Persona("Carlos", 28, "Sevilla"),
                new Persona("Ana", 41, "Madrid"),
                new Persona("Pablo", 25, "Valencia"),
                new Persona("Marta", 34, "Barcelona"),
                new Persona("Jorge", 52, "Sevilla"),
                new Persona("Elena", 30, "Madrid"),
                new Persona("Sergio", 19, "Valencia")
        );
    }
}