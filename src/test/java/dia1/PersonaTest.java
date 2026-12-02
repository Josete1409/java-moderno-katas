package dia1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests del record {@link Persona}: accesores y {@code equals}/{@code hashCode}/{@code toString}
 * generados por el compilador.
 */
class PersonaTest {

    @Test
    void creaPersonaConSusDatos() {
        Persona p = new Persona("Lucía", 34, "Madrid");
        // Accesores del record: nombre() y edad(), no getNombre() ni getEdad().
        assertEquals("Lucía", p.nombre());
        assertEquals(34, p.edad());
    }

    @Test
    void recordsConMismosDatosSonIguales() {
        Persona a = new Persona("Lucía", 34, "Madrid");
        Persona b = new Persona("Lucía", 34, "Madrid");
        assertEquals(a, b);                       // equals generado
        assertEquals(a.hashCode(), b.hashCode()); // hashCode generado
        assertEquals("Persona[nombre=Lucía, edad=34, ciudad=Madrid]", a.toString());
    }

}
