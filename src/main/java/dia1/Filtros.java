package dia1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Filtros {

    /**
     * Devuelve las personas que cumplen la condición, respetando el orden original.
     * No modifica la lista recibida.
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
     */
    public static <T> Predicate<T> todos(List<Predicate<T>> predicados) {
        Predicate<T> resultado = t -> true;
        for (Predicate<T> predicado : predicados) {
            resultado = resultado.and(predicado);
        }
        return resultado;
    }
}