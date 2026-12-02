package dia1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Utilidades para filtrar personas con {@link Predicate} y combinar predicados.
 *
 * <p>Clase de utilidad: solo tiene métodos estáticos y no se instancia.</p>
 */
public class Filtros {

    /** Clase de utilidad: no se instancia. */
    private Filtros() {
    }

    /**
     * Devuelve las personas que cumplen la condición, respetando el orden original.
     * No modifica la lista recibida.
     *
     * @param personas  lista de personas a filtrar
     * @param condicion condición que debe cumplir cada persona para incluirse en el resultado
     * @return una lista nueva con las personas que cumplen la condición
 *         (vacía si ninguna la cumple)
     */
    public static List<Persona> filtrar(List<Persona> personas, Predicate<Persona> condicion) {
        List<Persona> resultado = new ArrayList<>();
        for (Persona persona : personas) {
            if (condicion.test(persona)) {
                resultado.add(persona);
            }
        }
        // Versión con stream:
        // return personas.stream().filter(condicion).toList();

        return resultado;
    }

    /**
     * Combina varios predicados en uno que se cumple solo si se cumplen todos.
     * Con una lista vacía devuelve un predicado que siempre es verdadero.
     *
     * @param <T>        tipo de los elementos que evalúan los predicados
     * @param predicados predicados a combinar con {@link Predicate#and(Predicate)}
     * @return un predicado equivalente al AND lógico de todos los recibidos
     */
    public static <T> Predicate<T> todos(List<Predicate<T>> predicados) {
        Predicate<T> resultado = t -> true;
        for (Predicate<T> predicado : predicados) {
            resultado = resultado.and(predicado);
        }
        return resultado;
    }
}
