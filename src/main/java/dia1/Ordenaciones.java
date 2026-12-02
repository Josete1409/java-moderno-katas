package dia1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Ordenaciones {

    public static List<Persona> porEdad(List<Persona> personas) {
        List<Persona> copia = new ArrayList<>(personas); // List.of es inmutable
        copia.sort((a, b) -> Integer.compare(a.edad(), b.edad()));
        return copia;
    }

    public static List<Persona> porNombre(List<Persona> personas) {
        List<Persona> copia = new ArrayList<>(personas);
        copia.sort((a, b) -> a.nombre().compareTo(b.nombre()));
        return copia;
    }

    public static List<Persona> porCiudadYEdadDescendente(List<Persona> personas) {
        List<Persona> copia = new ArrayList<>(personas);
        copia.sort(
                Comparator.comparing(Persona::ciudad)
                        .thenComparing(Persona::edad, Comparator.reverseOrder())
        );
        return copia;
    }
}