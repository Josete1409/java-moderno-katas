package dia1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Ordenaciones {

    /**
     * Ordena por edad ascendente SIN modificar la lista recibida.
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
     * Limitación: String.compareTo ordena por código Unicode, no por reglas del español
     * (una "Á" inicial iría después de la "Z"). Para texto real se usa java.text.Collator.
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