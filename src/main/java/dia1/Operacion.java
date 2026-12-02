package dia1;

/**
 * Interfaz funcional propia que representa una operación binaria sobre dos {@code double}.
 *
 * <p>Al tener un único método abstracto puede implementarse con una lambda
 * ({@code (a, b) -> a - b}) o con una <i>method reference</i> ({@code Double::sum}).
 * La anotación {@link FunctionalInterface} hace que el compilador avise si
 * alguien añade un segundo método abstracto.</p>
 *
 * <p>Equivale a {@link java.util.function.DoubleBinaryOperator} de la librería estándar;
 * se define aquí a mano con fines didácticos.</p>
 *
 * @see Calculadora
 */
@FunctionalInterface
public interface Operacion {

    /**
     * Aplica la operación a los dos operandos.
     *
     * @param a primer operando
     * @param b segundo operando
     * @return el resultado de la operación
     */
    double aplicar(double a, double b);
}
