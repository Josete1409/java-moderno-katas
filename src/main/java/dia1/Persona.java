package dia1;

import java.util.List;

public record Persona(String nombre, int edad, String ciudad) {

    public static List<Persona> ejemplo() {
        return List.of(
                new Persona("Lucía", 34, "Madrid"),
                new Persona("Carlos", 28, "Sevilla"),
                new Persona("Ana", 41, "Madrid"),
                new Persona("Pablo", 25, "Valencia"),
                new Persona("Marta", 34, "Barcelona"),
                new Persona("Jorge", 52, "Sevilla"),
                new Persona("Elena", 30, "Madrid"),
                new Persona("Sergio", 19, "Valencia")
        );
    }
}