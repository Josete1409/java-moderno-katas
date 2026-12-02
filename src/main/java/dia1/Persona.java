package dia1;

import java.util.List;

/**
 * Persona con nombre, edad y ciudad.
 *
 * <p>Record (Java 16): clase de datos inmutable.
 * El compilador genera automáticamente:</p>
 * <ul>
 *   <li>constructor con los 3 campos</li>
 *   <li>accesores {@code nombre()}, {@code edad()}, {@code ciudad()} (sin prefijo "get")</li>
 *   <li>{@code equals()}, {@code hashCode()} y {@code toString()} basados en el contenido</li>
 * </ul>
 *
 * <p>En Java 7 esto serían unas 30 líneas: campos {@code private final},
 * constructor, 3 getters, equals, hashCode y toString.</p>
 *
 * @param nombre nombre de la persona
 * @param edad   edad en años
 * @param ciudad ciudad de residencia
 */
public record Persona(String nombre, int edad, String ciudad) {

    /**
     * Datos de prueba.
     *
     * <p>{@link List#of} (Java 9) crea una lista INMUTABLE: no se puede añadir,
     * quitar ni ordenar en el sitio. Por eso en {@link Ordenaciones} se copia antes de ordenar.</p>
     *
     * <p>En Java 7 se haría con:</p>
     * <pre>{@code
     * List<Persona> lista = new ArrayList<Persona>();
     * lista.add(new Persona("Lucía", 34, "Madrid"));
     * ... (una línea add por persona)
     * return Collections.unmodifiableList(lista);
     * }</pre>
     * <p>o con {@code Arrays.asList(...)}, que tiene tamaño fijo pero permite modificar elementos.</p>
     *
     * @return una lista inmutable con 8 personas de ejemplo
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
