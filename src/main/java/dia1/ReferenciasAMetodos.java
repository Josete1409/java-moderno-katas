package dia1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ReferenciasAMetodos {

    @FunctionalInterface
    interface TriFunction<A, B, C, R> {
        R apply(A a, B b, C c);
    }

    // Tipo 1: estático
    // s -> Integer.parseInt(s)
    static final Function<String, Integer> aEntero = Integer::parseInt;

    // Tipo 2: instancia sobre el parámetro
    // s -> s.toUpperCase()
    static final Function<String, String> aMayusculas = String::toUpperCase;
    // (a, b) -> a.compareToIgnoreCase(b)
    static final Comparator<String> sinDistinguirMayusculas = String::compareToIgnoreCase;

    // Tipo 3: instancia sobre un objeto concreto
    static final String SALUDO = "Hola, ";
    // nombre -> SALUDO.concat(nombre)
    static final Function<String, String> saludar = SALUDO::concat;

    // Tipo 4: constructores
    // () -> new ArrayList<>()
    static final Supplier<List<String>> nuevaLista = ArrayList::new;
    // s -> new StringBuilder(s)
    static final Function<String, StringBuilder> aBuilder = StringBuilder::new;
    // (nombre, edad, ciudad) -> new Persona(nombre, edad, ciudad)
    static final TriFunction<String, Integer, String, Persona> crearPersona = Persona::new;

    // No se puede convertir: contiene una comparación (edad > 30),
    // no es una simple llamada a un método.
    static final Predicate<Persona> mayorDe30 = p -> p.edad() > 30;
}