package dia1;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests de {@link Ordenaciones}.
 *
 * <p>Tests con JUnit 5 (paquete {@code org.junit.jupiter}).
 * Si en Java 7 usabas JUnit 4, las diferencias son: otro paquete ({@code org.junit}),
 * {@code @Test} viene de {@code org.junit.Test}, los métodos y la clase debían ser public,
 * y {@code @Before}/{@code @After} pasan a llamarse {@code @BeforeEach}/{@code @AfterEach}.</p>
 */
class OrdenacionesTest {

    @Test
    void porEdadDevuelveListaCompletaOrdenada() {
        // stream().map(...).toList() = Java 8 (stream/map) + Java 16 (toList() directo).
        // Persona::nombre es una method reference al accesor del record.
        //
        // Java 7:
        //   List<String> nombres = new ArrayList<String>();
        //   for (Persona p : Ordenaciones.porEdad(Persona.ejemplo())) {
        //       nombres.add(p.getNombre());
        //   }
        List<String> nombres = Ordenaciones.porEdad(Persona.ejemplo()).stream()
                .map(Persona::nombre)
                .toList();
        // Lucía y Marta tienen 34: List.sort es estable (conserva el orden original
        // entre elementos iguales), por eso Lucía va antes que Marta.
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
        // Barcelona (Marta) / Madrid por edad desc. (Ana 41, Lucía 34, Elena 30) /
        // Sevilla (Jorge 52, Carlos 28) / Valencia (Pablo 25, Sergio 19)
        assertEquals(
                List.of("Marta", "Ana", "Lucía", "Elena", "Jorge", "Carlos", "Pablo", "Sergio"),
                nombres);
    }

    @Test
    void noModificaLaListaOriginal() {
        List<Persona> original = new ArrayList<>(Persona.ejemplo());
        Ordenaciones.porEdad(original);
        // Los records implementan equals por contenido, así que comparar listas funciona.
        assertEquals(Persona.ejemplo(), original);
    }
}
