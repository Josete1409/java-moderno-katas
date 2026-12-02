package dia1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Por nombre alfabetico:");
        Ordenaciones.porNombre(Persona.ejemplo()).forEach(System.out::println);

        System.out.println("Por edad:");
        Ordenaciones.porEdad(Persona.ejemplo()).forEach(System.out::println);

        System.out.println("Por ciudad y edad descendente:");
        Ordenaciones.porCiudadYEdadDescendente(Persona.ejemplo()).forEach(System.out::println);
    }
}