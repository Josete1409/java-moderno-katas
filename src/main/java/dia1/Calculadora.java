package dia1;

import java.util.Map;

public class Calculadora {

    private static final Map<String, Operacion> OPERACIONES = Map.of(
            "+", (a, b) -> a + b,
            "-", (a, b) -> a - b,
            "*", (a, b) -> a * b,
            "/", (a, b) -> {
                if (b == 0) {
                    throw new ArithmeticException("División por cero");
                }
                return a / b;
            },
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