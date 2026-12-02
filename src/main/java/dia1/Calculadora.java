package dia1;

import java.util.Map;

/**
 * Calculadora sencilla basada en la interfaz funcional {@link Operacion}.
 *
 * <p>En lugar de un {@code switch}, cada símbolo se asocia en un {@link Map}
 * con la {@link Operacion} que lo implementa (lambda o <i>method reference</i>).
 * Añadir una operación nueva es añadir una entrada al mapa.</p>
 *
 * <p>Operaciones soportadas: {@code +}, {@code -}, {@code *}, {@code /} y {@code ^} (potencia).</p>
 *
 * <p>Clase de utilidad: solo tiene métodos estáticos y no se instancia.</p>
 */
public class Calculadora {

    private static final Map<String, Operacion> OPERACIONES = Map.of(
            // Method reference a un método estático: Double.sum(double, double)
            "+", Double::sum,

            // Estas tres siguen como lambdas porque no se pueden convertir:
            // "-" y "*" usan operadores (no hay un método estándar equivalente),
            // y "/" necesita lógica propia (el if y la excepción).
            "-", (a, b) -> a - b,
            "*", (a, b) -> a * b,
            "/", (a, b) -> {
                if (b == 0) {
                    throw new ArithmeticException("División por cero");
                }
                return a / b;
            },

            // Method reference a Math.pow(double, double)
            "^", Math::pow
    );

    /** Clase de utilidad: no se instancia. */
    private Calculadora() {
    }

    /**
     * Calcula {@code a <simbolo> b}.
     *
     * @param simbolo símbolo de la operación: {@code "+"}, {@code "-"}, {@code "*"},
     *                {@code "/"} o {@code "^"}
     * @param a       primer operando
     * @param b       segundo operando
     * @return el resultado de aplicar la operación a {@code a} y {@code b}
     * @throws IllegalArgumentException si el símbolo no corresponde a ninguna operación soportada
     * @throws ArithmeticException      si se intenta dividir entre cero
     */
    public static double calcular(String simbolo, double a, double b) {
        Operacion operacion = OPERACIONES.get(simbolo);
        if (operacion == null) {
            throw new IllegalArgumentException("Operación no soportada: " + simbolo);
        }
        return operacion.aplicar(a, b);
    }
}
