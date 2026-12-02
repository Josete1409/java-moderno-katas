package dia1;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de {@link ReferenciasAMetodos}: comprueba que cada <i>method reference</i>
 * se comporta como la lambda equivalente.
 */
class ReferenciasAMetodosTest {

    @Test
    void estatico() {
        assertEquals(42, ReferenciasAMetodos.aEntero.apply("42"));
        assertThrows(NumberFormatException.class, () -> ReferenciasAMetodos.aEntero.apply("abc"));
    }

    @Test
    void instanciaSobreParametro() {
        assertEquals("HOLA", ReferenciasAMetodos.aMayusculas.apply("hola"));

        List<String> palabras = new ArrayList<>(List.of("b", "C", "a"));
        palabras.sort(ReferenciasAMetodos.sinDistinguirMayusculas);
        assertEquals(List.of("a", "b", "C"), palabras);
    }

    @Test
    void instanciaSobreObjetoConcreto() {
        assertEquals("Hola, Ana", ReferenciasAMetodos.saludar.apply("Ana"));
    }

    @Test
    void constructores() {
        List<String> lista = ReferenciasAMetodos.nuevaLista.get();
        assertTrue(lista.isEmpty());

        assertEquals("abc", ReferenciasAMetodos.aBuilder.apply("abc").toString());

        Persona p = ReferenciasAMetodos.crearPersona.apply("Lucía", 34, "Madrid");
        assertEquals(new Persona("Lucía", 34, "Madrid"), p);
    }

    @Test
    void predicadoMayorDe30() {
        assertTrue(ReferenciasAMetodos.mayorDe30.test(new Persona("Ana", 41, "Madrid")));
        assertFalse(ReferenciasAMetodos.mayorDe30.test(new Persona("Elena", 30, "Madrid")));
    }
}
