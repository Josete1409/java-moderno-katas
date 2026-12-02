package dia1;

import java.util.Scanner;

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

        calculadoraInteractiva();

    }

    static void calculadoraInteractiva() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe: numero operador numero (ejemplo: 8 / 2). Vacío para salir.");

        while (true) {
            System.out.print("> ");
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) {
                break;
            }

            String[] partes = linea.split("\\s+");
            if (partes.length != 3) {
                System.out.println("Formato incorrecto. Usa: numero operador numero");
                continue;
            }

            try {
                double a = Double.parseDouble(partes[0]);
                double b = Double.parseDouble(partes[2]);
                System.out.println("= " + Calculadora.calcular(partes[1], a, b));
            } catch (NumberFormatException e) {
                System.out.println("Número no válido");
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}