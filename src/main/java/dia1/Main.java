package dia1;

import java.util.Scanner;

/**
 * Punto de entrada del proyecto.
 *
 * <p>Muestra por consola las distintas ordenaciones y filtros sobre
 * {@link Persona#ejemplo()} y después arranca una calculadora interactiva
 * basada en {@link Calculadora}.</p>
 */
public class Main {

    /** Clase de arranque: no se instancia. */
    private Main() {
    }

    /**
     * Imprime los ejemplos de ordenación y filtrado y lanza la calculadora interactiva.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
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

    /**
     * Bucle de lectura por consola: lee líneas con el formato
     * {@code numero operador numero} (por ejemplo {@code 8 / 2}) y muestra el resultado.
     *
     * <p>Termina al introducir una línea vacía. Los errores de formato, los números
     * no válidos, las operaciones no soportadas y la división por cero se informan
     * por consola sin detener el bucle.</p>
     */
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
