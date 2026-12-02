package dia1;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrdenacionesTest {

    @Test
    void porEdadDevuelveListaCompletaOrdenada() {
        List<String> nombres = Ordenaciones.porEdad(Persona.ejemplo()).stream()
                .map(Persona::nombre)
                .toList();
        // Lucía y Marta tienen 34: List.sort es estable y respeta el orden original
        assertEquals(
                List.of("Sergio", "Pablo", "Carlos", "Elena", "Lucía", "Marta", "Ana", "Jorge"),
                nombres);
    }

    @Test
    void porNombreOrdenaAlfabeticamente() {
        List<String> nombres = Ordenaciones.porNombre(Persona.ejemplo()).stream()
                .map(Persona::nombre)
                .toList();
        assertEquals(
                List.of("Ana", "Carlos", "Elena", "Jorge", "Lucía", "Marta", "Pablo", "Sergio"),
                nombres);
    }

    @Test
    void porCiudadYEdadDescendenteDevuelveListaCompleta() {
        List<String> nombres = Ordenaciones.porCiudadYEdadDescendente(Persona.ejemplo()).stream()
                .map(Persona::nombre)
                .toList();
        assertEquals(
                List.of("Marta", "Ana", "Lucía", "Elena", "Jorge", "Carlos", "Pablo", "Sergio"),
                nombres);
    }

    @Test
    void noModificaLaListaOriginal() {
        List<Persona> original = new ArrayList<>(Persona.ejemplo());
        Ordenaciones.porEdad(original);
        assertEquals(Persona.ejemplo(), original);
    }
}

