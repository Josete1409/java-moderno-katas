package dia1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Catálogo de ejemplos de los cuatro tipos de <i>method reference</i> (Java 8),
 * cada uno junto a la lambda equivalente:
 * <ol>
 *   <li>A un método estático: {@code Integer::parseInt}.</li>
 *   <li>A un método de instancia sobre el parámetro: {@code String::toUpperCase}.</li>
 *   <li>A un método de instancia de un objeto concreto: {@code SALUDO::concat}.</li>
 *   <li>A un constructor: {@code ArrayList::new}, {@code Persona::new}.</li>
 * </ol>
 *
 * <p>Los campos son de visibilidad de paquete para poder probarlos desde los tests;
 * no aparecen en el Javadoc salvo que se genere con la opción {@code -package}.</p>
 */
public class ReferenciasAMetodos {

    /** Clase de ejemplos: no se instancia. */
    private ReferenciasAMetodos() {
    }

    /**
     * Interfaz funcional de tres argumentos, que no existe en {@code java.util.function}.
     * Se usa para referenciar el constructor de {@link Persona}.
     *
     * @param <A> tipo del primer argumento
     * @param <B> tipo del segundo argumento
     * @param <C> tipo del tercer argumento
     * @param <R> tipo del resultado
     */
    @FunctionalInterface
    interface TriFunction<A, B, C, R> {
        /**
         * Aplica la función a los tres argumentos.
         *
         * @param a primer argumento
         * @param b segundo argumento
         * @param c tercer argumento
         * @return el resultado
         */
        R apply(A a, B b, C c);
    }

    // Tipo 1: estático
    /** Tipo 1 (estático): convierte un texto en entero. Equivale a {@code s -> Integer.parseInt(s)}. */
    static final Function<String, Integer> aEntero = Integer::parseInt;

    // Tipo 2: instancia sobre el parámetro
    /** Tipo 2 (instancia sobre el parámetro): pasa a mayúsculas. Equivale a {@code s -> s.toUpperCase()}. */
    static final Function<String, String> aMayusculas = String::toUpperCase;
    /**
     * Tipo 2 con dos parámetros: compara sin distinguir mayúsculas.
     * Equivale a {@code (a, b) -> a.compareToIgnoreCase(b)}.
     */
    static final Comparator<String> sinDistinguirMayusculas = String::compareToIgnoreCase;

    // Tipo 3: instancia sobre un objeto concreto
    /** Prefijo usado por {@link #saludar}. */
    static final String SALUDO = "Hola, ";
    /** Tipo 3 (objeto concreto): antepone {@link #SALUDO}. Equivale a {@code nombre -> SALUDO.concat(nombre)}. */
    static final Function<String, String> saludar = SALUDO::concat;

    // Tipo 4: constructores
    /** Tipo 4 (constructor sin argumentos): crea una lista vacía. Equivale a {@code () -> new ArrayList<>()}. */
    static final Supplier<List<String>> nuevaLista = ArrayList::new;
    /** Tipo 4 (constructor con un argumento). Equivale a {@code s -> new StringBuilder(s)}. */
    static final Function<String, StringBuilder> aBuilder = StringBuilder::new;
    /**
     * Tipo 4 (constructor con tres argumentos) usando {@link TriFunction}.
     * Equivale a {@code (nombre, edad, ciudad) -> new Persona(nombre, edad, ciudad)}.
     */
    static final TriFunction<String, Integer, String, Persona> crearPersona = Persona::new;

    /**
     * Contraejemplo: esta lambda NO se puede convertir en <i>method reference</i>
     * porque contiene una comparación ({@code edad > 30}), no una simple llamada a un método.
     */
    static final Predicate<Persona> mayorDe30 = p -> p.edad() > 30;
}
