package dia1;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests de {@link Filtros}: filtrado con predicados simples y compuestos
 * ({@code and}, {@code or}, {@code negate}), casos límite y {@link Filtros#todos}.
 */
class FiltrosTest {

    private final Predicate<Persona> mayorDe30 = p -> p.edad() > 30;
    private final Predicate<Persona> deMadrid = p -> p.ciudad().equals("Madrid");

    private List<String> nombres(List<Persona> personas) {
        return personas.stream().map(Persona::nombre).toList();
    }

    @Test
    void mayoresDe30() {
        List<Persona> r = Filtros.filtrar(Persona.ejemplo(), mayorDe30);
        // Elena tiene exactamente 30: NO entra con edad > 30
        assertEquals(List.of("Lucía", "Ana", "Marta", "Jorge"), nombres(r));
    }

    @Test
    void deMadrid() {
        List<Persona> r = Filtros.filtrar(Persona.ejemplo(), deMadrid);
        assertEquals(List.of("Lucía", "Ana", "Elena"), nombres(r));
    }

    @Test
    void mayoresDe30YDeMadrid() {
        List<Persona> r = Filtros.filtrar(Persona.ejemplo(), mayorDe30.and(deMadrid));
        assertEquals(List.of("Lucía", "Ana"), nombres(r));
    }

    @Test
    void mayoresDe30OMadrid() {
        List<Persona> r = Filtros.filtrar(Persona.ejemplo(), mayorDe30.or(deMadrid));
        assertEquals(List.of("Lucía", "Ana", "Marta", "Jorge", "Elena"), nombres(r));
    }

    @Test
    void noSonDeMadrid() {
        List<Persona> r = Filtros.filtrar(Persona.ejemplo(), deMadrid.negate());
        assertEquals(List.of("Carlos", "Pablo", "Marta", "Jorge", "Sergio"), nombres(r));
    }

    @Test
    void valorLimiteEdadExactamente30() {
        List<Persona> r = Filtros.filtrar(Persona.ejemplo(), p -> p.edad() >= 30);
        assertTrue(nombres(r).contains("Elena"));
    }

    @Test
    void listaVaciaDevuelveListaVacia() {
        assertTrue(Filtros.filtrar(List.of(), mayorDe30).isEmpty());
    }

    @Test
    void ningunaCoincidenciaDevuelveListaVacia() {
        assertTrue(Filtros.filtrar(Persona.ejemplo(), p -> p.ciudad().equals("Bilbao")).isEmpty());
    }

    @Test
    void todosCombinaVariosPredicados() {
        Predicate<Persona> cond = Filtros.todos(List.of(mayorDe30, deMadrid));
        List<Persona> r = Filtros.filtrar(Persona.ejemplo(), cond);
        assertEquals(List.of("Lucía", "Ana"), nombres(r));
    }

    @Test
    void todosConListaVaciaNoFiltraNada() {
        Predicate<Persona> cond = Filtros.todos(List.of());
        List<Persona> r = Filtros.filtrar(Persona.ejemplo(), cond);
        assertEquals(8, r.size());
    }

    @Test
    void todosConUnSoloPredicadoEquivaleAEse() {
        Predicate<Persona> cond = Filtros.todos(List.of(mayorDe30));
        assertEquals(
                nombres(Filtros.filtrar(Persona.ejemplo(), mayorDe30)),
                nombres(Filtros.filtrar(Persona.ejemplo(), cond)));
    }
}
