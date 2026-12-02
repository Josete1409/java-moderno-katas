package dia1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Distintas formas de ordenar una lista de {@link Persona} usando {@link Comparator}.
 *
 * <p>Todos los métodos trabajan sobre una copia defensiva: la lista recibida
 * nunca se modifica, y por eso aceptan también listas inmutables como las de
 * {@link List#of}. Las ordenaciones son estables: los elementos iguales conservan
 * su orden relativo original.</p>
 *
 * <p>Clase de utilidad: solo tiene métodos estáticos y no se instancia.</p>
 */
public class Ordenaciones {

    /** Clase de utilidad: no se instancia. */
    private Ordenaciones() {
    }

    /**
     * Ordena por edad ascendente SIN modificar la lista recibida.
     *
     * @param personas lista de personas a ordenar (puede ser inmutable)
     * @return una lista nueva con las mismas personas ordenadas por edad de menor a mayor
     */
    public static List<Persona> porEdad(List<Persona> personas) {
        // Copia defensiva: la lista original no se toca (y List.of no permitiría ordenarla).
        List<Persona> copia = new ArrayList<>(personas);

        // List.sort(Comparator) es Java 8.
        //
        // Java 7:
        //   Collections.sort(copia, new Comparator<Persona>() {
        //       @Override
        //       public int compare(Persona a, Persona b) {
        //           return Integer.compare(a.getEdad(), b.getEdad());
        //       }
        //   });
        // (5 líneas de clase anónima para expresar una sola idea)

        // Antes: copia.sort((a, b) -> Integer.compare(a.edad(), b.edad()));
        // Ahora: comparingInt recibe una "clave" (Persona::edad) y construye el Comparator.
        // comparingInt evita el boxing a Integer que haría comparing(Persona::edad).
        copia.sort(Comparator.comparingInt(Persona::edad));
        return copia;
    }

    /**
     * Ordena por nombre alfabéticamente.
     * Limitación: {@link String#compareTo(String)} ordena por código Unicode, no por reglas
     * del español (una "Á" inicial iría después de la "Z"). Para texto real se usa
     * {@link java.text.Collator}.
     *
     * @param personas lista de personas a ordenar (puede ser inmutable)
     * @return una lista nueva con las mismas personas ordenadas por nombre
     */
    public static List<Persona> porNombre(List<Persona> personas) {
        List<Persona> copia = new ArrayList<>(personas);
        // Antes: copia.sort((a, b) -> a.nombre().compareTo(b.nombre()));
        // Ahora: comparing recibe una "clave" (Persona::nombre) y construye el Comparator.
        copia.sort(Comparator.comparing(Persona::nombre));
        return copia;
    }

    /**
     * Ordena por ciudad (A-Z) y, dentro de cada ciudad, por edad de mayor a menor.
     *
     * @param personas lista de personas a ordenar (puede ser inmutable)
     * @return una lista nueva con las mismas personas ordenadas por ciudad ascendente
     *         y edad descendente
     */
    public static List<Persona> porCiudadYEdadDescendente(List<Persona> personas) {
        List<Persona> copia = new ArrayList<>(personas);

        // Comparator.comparing, thenComparing y reverseOrder son Java 8.
        // Persona::ciudad es una method reference (Java 8): equivale a p -> p.ciudad().
        // reverseOrder() se aplica SOLO a la edad; si pusieras .reversed() al final
        // invertirías también la ciudad.
        //
        // Java 7 necesitaba un Comparator anónimo con if/else:
        //   int c = a.getCiudad().compareTo(b.getCiudad());
        //   if (c != 0) return c;
        //   return Integer.compare(b.getEdad(), a.getEdad());
        copia.sort(
                Comparator.comparing(Persona::ciudad)
                        .thenComparing(Persona::edad, Comparator.reverseOrder())
        );
        return copia;
    }
}
