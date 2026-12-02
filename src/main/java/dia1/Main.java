package dia1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Por nombre alfabetico:");
        // forEach(System.out::println) = Java 8 (forEach en Iterable + method reference).
        // Java 7: for (Persona p : lista) { System.out.println(p); }
        Ordenaciones.porNombre(Persona.ejemplo()).forEach(System.out::println);

        System.out.println("Por edad:");
        Ordenaciones.porEdad(Persona.ejemplo()).forEach(System.out::println);

        System.out.println("Por ciudad y edad descendente:");
        Ordenaciones.porCiudadYEdadDescendente(Persona.ejemplo()).forEach(System.out::println);

        System.out.println("Mayores de 30 y de Madrid:");
        Filtros.filtrar(Persona.ejemplo(), p -> p.edad() > 30 && p.ciudad().equals("Madrid"))
                .forEach(System.out::println);
    }
}