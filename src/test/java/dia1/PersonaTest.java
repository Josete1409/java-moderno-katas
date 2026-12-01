package dia1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PersonaTest {

    @Test
    void creaPersonaConSusDatos() {
        Persona p = new Persona("Lucía", 34, "Madrid");
        assertEquals("Lucía", p.nombre());
        assertEquals(34, p.edad());
    }
}