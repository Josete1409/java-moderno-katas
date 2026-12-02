package dia1;

import java.util.Map;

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

    public static double calcular(String simbolo, double a, double b) {
        Operacion operacion = OPERACIONES.get(simbolo);
        if (operacion == null) {
            throw new IllegalArgumentException("Operación no soportada: " + simbolo);
        }
        return operacion.aplicar(a, b);
    }
}