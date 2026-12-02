package dia1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de {@link Calculadora}: las cinco operaciones soportadas, un símbolo
 * desconocido y la división por cero.
 */
class CalculadoraTest {

    private static final double DELTA = 1e-9;

    @Test
    void suma() {
        assertEquals(5.0, Calculadora.calcular("+", 2, 3), DELTA);
    }

    @Test
    void resta() {
        assertEquals(-1.0, Calculadora.calcular("-", 2, 3), DELTA);
    }

    @Test
    void multiplicacion() {
        assertEquals(6.0, Calculadora.calcular("*", 2, 3), DELTA);
    }

    @Test
    void division() {
        assertEquals(2.5, Calculadora.calcular("/", 10, 4), DELTA);
    }

    @Test
    void simboloDesconocidoLanzaExcepcion() {
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> Calculadora.calcular("%", 1, 1));
        assertTrue(e.getMessage().contains("%"));
    }

    // Test de la decisión de diseño (opción B). Si eliges la A, sustitúyelo por:
    // assertEquals(Double.POSITIVE_INFINITY, Calculadora.calcular("/", 1, 0));
    @Test
    void divisionPorCeroLanzaExcepcion() {
        assertThrows(ArithmeticException.class, () -> Calculadora.calcular("/", 1, 0));
    }

    @Test
    void potencia() {
        assertEquals(8.0, Calculadora.calcular("^", 2, 3), DELTA);
    }
}
