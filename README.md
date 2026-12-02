# java-moderno-katas

Repositorio de katas y ejercicios para pasar de **Java 6/7** a **Java moderno (Java 25 LTS)** y, después, a un perfil **fullstack**. Cada semana tiene su propio paquete, sus tests y un entregable.

> Estado actual: **Semana 1 en curso** (lambdas e interfaces funcionales).

## Objetivo

Plan de formación de unas 30 semanas (6-8 h/semana), basado únicamente en ejercicios nuevos:

| Bloque | Semanas | Contenido |
|---|---|---|
| 1. Java 8 | 1-4 | Lambdas, streams, `Optional`, `java.time`, `CompletableFuture` |
| 2. Java 9-25 | 5-8 | Records, sealed classes, pattern matching, `HttpClient`, virtual threads |
| 3. Herramientas | 9-10 | Maven, Git, JUnit 5, Mockito, Docker, Testcontainers, CI |
| 4. Spring Boot | 11-16 | API REST, JPA, seguridad con JWT, tests de integración |
| 5. Frontend | 17-26 | HTML/CSS, JavaScript/TypeScript, React o Angular |
| 6. Integración | 27-30 | Conexión front-back, tiempo real, despliegue |

## Requisitos

- **JDK 25** (por ejemplo, Eclipse Temurin)
- **Maven 3.9+** (o el que trae tu IDE)
- **Git**
- Un IDE: IntelliJ IDEA o VS Code con el *Extension Pack for Java*

Comprueba tu entorno:

```bash
java -version   # debe mostrar 25
mvn -v          # debe usar el mismo JDK
```

## Cómo ejecutar el proyecto

```bash
git clone https://github.com/Josete1409/java-moderno-katas.git
cd java-moderno-katas

# Ejecutar todos los tests
mvn test

# Ejecutar una sola clase de test
mvn test -Dtest=OrdenacionesTest
```

Resultado esperado: `BUILD SUCCESS` y `Failures: 0, Errors: 0`.

## Estructura

```
src/
├── main/java/
│   └── dia1/
│       ├── Persona.java          # record con datos de ejemplo
│       ├── Ordenaciones.java     # ordenar con lambdas y Comparator
│       └── Main.java             # ejecución manual para ver resultados
└── test/java/
    └── dia1/
        ├── PersonaTest.java
        └── OrdenacionesTest.java
```

Se irán añadiendo paquetes `dia2`, `dia3`, etc. según avance el plan.

## Progreso

### Semana 1: lambdas e interfaces funcionales

- [x] Proyecto Maven con JDK 25 y JUnit 5
- [x] `Persona` como record
- [x] Ordenaciones con lambdas y `Comparator` (por edad, nombre, ciudad y edad descendente)
- [x] Tests que verifican el orden completo y que la lista original no se modifica
- [ ] Filtros con `Predicate` (`and`, `or`, `negate`)
- [ ] Interfaz funcional propia y calculadora con `Map<String, Operacion>`
- [ ] Method references
- [ ] `Function`, `Supplier`, `Consumer`, composición y memoización
- [ ] Mini proyecto: motor de reglas de validación de pedidos

### Próximas semanas

- [ ] Semana 2: Streams
- [ ] Semana 3: `Optional` y `java.time`
- [ ] Semana 4: `CompletableFuture`
- [ ] Semanas 5-8: Java 9-25

## Antes y después: Java 7 frente a Java moderno

La misma idea (ordenar por ciudad y, dentro de cada ciudad, por edad descendente) escrita de dos formas.

**Java 7**

```java
Collections.sort(personas, new Comparator<Persona>() {
    @Override
    public int compare(Persona a, Persona b) {
        int c = a.getCiudad().compareTo(b.getCiudad());
        if (c != 0) {
            return c;
        }
        return Integer.compare(b.getEdad(), a.getEdad());
    }
});
```

**Java moderno**

```java
copia.sort(
    Comparator.comparing(Persona::ciudad)
              .thenComparing(Persona::edad, Comparator.reverseOrder())
);
```

Y la clase de datos:

| | Java 7 | Java 16+ |
|---|---|---|
| Definición de `Persona` | ~30 líneas (campos, constructor, getters, `equals`, `hashCode`, `toString`) | 1 línea: `record Persona(String nombre, int edad, String ciudad) {}` |
| Crear una lista fija | `new ArrayList` + varios `add` | `List.of(...)` |
| Convertir a lista de nombres | Bucle `for` con `add` | `.stream().map(Persona::nombre).toList()` |

### Novedades usadas hasta ahora

| Novedad | Versión |
|---|---|
| Lambdas y method references | Java 8 |
| `List.sort`, `Comparator.comparing`, `thenComparing` | Java 8 |
| Streams | Java 8 |
| `List.of` | Java 9 |
| Records y `Stream.toList()` | Java 16 |
| `getFirst()` / `getLast()` (sequenced collections) | Java 21 |

## Decisiones de diseño

- **Copia defensiva** antes de ordenar: los métodos no modifican la lista recibida, y `List.of` devuelve una lista inmutable.
- **`Integer.compare`** en lugar de restar (`a - b`), para evitar desbordamientos.
- **`String.compareTo`** ordena por código Unicode. Para texto en español con acentos se debería usar `java.text.Collator` (queda como ejercicio extra).
- **Tests con orden completo** en lugar de comprobar solo el primer y último elemento.

## Tecnologías

- Java 25 (LTS)
- Maven
- JUnit 5

## Licencia

Repositorio personal de aprendizaje. Uso libre.
