# Manual de Patrones de Diseño en Java — Proyecto Hollywood

**Módulo:** Acceso a Datos · **Curso:** 2º DAM
**Autor:** Hugo Muñoz Vallina

---

## Índice

1. [Introducción](#1-introducción)
   - [1.1 ¿Qué son los patrones de diseño?](#11-qué-son-los-patrones-de-diseño)
   - [1.2 ¿Por qué existen?](#12-por-qué-existen)
   - [1.3 Las tres categorías](#13-las-tres-categorías)
   - [1.4 Origen](#14-origen)
   - [1.5 Cómo leer este manual](#15-cómo-leer-este-manual)
   - [1.6 El proyecto de ejemplo: Hollywood](#16-el-proyecto-de-ejemplo-hollywood)
   - [1.7 Montar el proyecto desde cero](#17-montar-el-proyecto-desde-cero)
   - [1.8 Cómo ejecutar los ejemplos](#18-cómo-ejecutar-los-ejemplos)
2. [Patrones creacionales](#2-patrones-creacionales)
   - [2.1 Problemas que abordan los patrones creacionales](#21-problemas-que-abordan-los-patrones-creacionales)
   - [2.2 Singleton](#22-singleton)
   - [2.3 Builder](#23-builder)
3. [Patrones estructurales](#3-patrones-estructurales)
   - [3.1 Problemas que abordan los patrones estructurales](#31-problemas-que-abordan-los-patrones-estructurales)
   - [3.2 Adapter](#32-adapter)
   - [3.3 Decorator](#33-decorator)
4. [Patrones de comportamiento](#4-patrones-de-comportamiento)
   - [4.1 Problemas que abordan los patrones de comportamiento](#41-problemas-que-abordan-los-patrones-de-comportamiento)
   - [4.2 Observer](#42-observer)
   - [4.3 Strategy](#43-strategy)
5. [Conclusión](#5-conclusión)
6. [Declaración de uso de IA](#6-declaración-de-uso-de-ia)
7. [Referencias](#7-referencias)

---

## 1. Introducción

### 1.1 ¿Qué son los patrones de diseño?

Un **patrón de diseño** es una solución ya probada y reutilizable a un problema recurrente del diseño orientado a objetos. No es código listo para copiar, ni una librería, sino una forma de organizar clases que se puede adaptar a cada caso.

### 1.2 ¿Por qué existen?

- Resuelven problemas que se repiten una y otra vez, de modo que se reutiliza una solución conocida en lugar de inventarla cada vez, y el código resulta más fácil de mantener.
- Aportan un vocabulario común que crea un estándar entre desarrolladores.

### 1.3 Las tres categorías

| Categoría             | Problema que resuelve                                  | Patrones de este manual |
| :-------------------- | :----------------------------------------------------- | :---------------------- |
| **Creacionales**      | Instanciación de objetos desacoplando la creación      | `Singleton`, `Builder`  |
| **Estructurales**     | Composición de clases y objetos en estructuras mayores | `Adapter`, `Decorator`  |
| **De comportamiento** | Responsabilidades y comunicación entre objetos         | `Observer`, `Strategy`  |

### 1.4 Origen

Vienen del libro _Design Patterns: Elements of Reusable Object-Oriented Software_ (1994), escrito por Gamma, Helm, Johnson y Vlissides, conocidos como el _Gang of Four_ (GoF), donde catalogaron los [23 patrones clásicos](https://refactoring.guru/es/design-patterns/catalog).

### 1.5 Cómo leer este manual

El contenido de éste manual se organiza siguiendo la clasificación de cómo se catalogaron los patrones, tomando dos patrones por cada una de las tres categorías siguiendo éste orden:

1. **Nombre y categoría**.
2. **Propósito / intención**: qué problema resuelve.
3. **Motivación**: por qué y cómo en el proyecto Hollywood.
4. **Estructura**: diagrama UML de clases.
5. **Implementación en Java**: código didáctico, completo y comentado.
6. **Ejemplo de uso**: cómo se invoca desde un `Main` y qué imprime / hace.
7. **Ventajas e inconvenientes**.
8. **Cuándo usarlo y cuándo no**: tomando como ejemplo el proyecto Hollywood.
9. **Patrones relacionados**: con qué otros patrones suele combinarse o con cuáles se confunde.

El manual **construye el proyecto paso a paso**: cada clase que hay que crear aparece con un **Paso** numerado, en el orden en que se necesita. Siguiéndolos de principio a fin se obtiene el proyecto completo sin necesidad de descargar nada.

### 1.6 El proyecto de ejemplo: Hollywood

El modelo será una plataforma de gestión de películas. Para centrarse en los patrones y no en los datos, el proyecto se reduce a lo mínimo: tres clases de dominio y todo se guarda en memoria, sin base de datos ni ficheros.

Cada `Pelicula` es dirigida por un `Director`. Una `Pelicula` puede recibir varias `Resena` de críticos. Los actores se guardan como una lista de nombres dentro de la película.

```mermaid
classDiagram
direction LR
    class Director {
        +String nombreCompleto
        +String nacionalidad
    }
    class Pelicula {
        +String titulo
        +int anioDeEstreno
        +int duracionEnMinutos
        +long recaudacionEnDolares
        +List~String~ listaDeActores
    }
    class Resena {
        +String nombreDelCritico
        +int puntuacionSobreDiez
        +String comentario
    }
    Pelicula "0..*" --> "1" Director : dirigida por
    Resena "0..*" --> "1" Pelicula : valora
```

Las tres clases se escriben como `record` de Java: clases **inmutables** que generan solas el constructor, los métodos de consulta, `equals`, `hashCode` y `toString`. Así el dominio ocupa pocas líneas y no hace falta ninguna librería.

### 1.7 Montar el proyecto desde cero

Todo el código usa **Java 21** y **Maven**. No se necesita ninguna dependencia.

> **Paso 1.** Crea un proyecto Maven vacío llamado `Hollywood` con el grupo `com.mycompany.hollywood` y este `pom.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.mycompany.hollywood</groupId>
    <artifactId>Hollywood</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>jar</packaging>

    <properties>
        <maven.compiler.source>21</maven.compiler.source>
        <maven.compiler.target>21</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
</project>
```

Dentro de `src/main/java` crea el paquete base `com.mycompany.hollywood`. A partir de ahora, **todas las rutas del manual son relativas a esa carpeta** (`src/main/java/com/mycompany/hollywood/`). El proyecto tendrá esta forma al terminar:

```text
com.mycompany.hollywood
├── model                      ← dominio (Pasos 2 a 4)
└── patrones
    ├── creacionales
    │   ├── singleton          ← Pasos 5 a 7
    │   └── builder            ← Pasos 8 y 9
    ├── estructurales
    │   ├── adapter            ← Pasos 10 a 13
    │   └── decorator          ← Pasos 14 a 18
    └── comportamiento
        ├── observer           ← Pasos 19 a 24
        └── strategy           ← Pasos 25 a 30
```

Primero se crea el dominio, que usan todos los patrones.

> **Paso 2.** Crea `model/Director.java`:

```java
package com.mycompany.hollywood.model;

/** Director de cine. Una película tiene un director; un director puede tener varias películas. */
public record Director(String nombreCompleto, String nacionalidad) {
}
```

> **Paso 3.** Crea `model/Pelicula.java`:

```java
package com.mycompany.hollywood.model;

import java.util.List;

/** Película con su director (relación 1:N) y la lista de nombres de sus actores. */
public record Pelicula(
        String titulo,
        int anioDeEstreno,
        Director director,
        int duracionEnMinutos,
        long recaudacionEnDolares,
        List<String> listaDeActores) {
}
```

> **Paso 4.** Crea `model/Resena.java`:

```java
package com.mycompany.hollywood.model;

/** Opinión de un crítico sobre una película (relación 1:N con {@link Pelicula}). */
public record Resena(Pelicula pelicula, String nombreDelCritico, int puntuacionSobreDiez, String comentario) {
}
```

### 1.8 Cómo ejecutar los ejemplos

Cada patrón tiene su propio `Main` dentro de su paquete (`patrones/.../Main.java`). Se ejecutan desde el IDE y todos muestran primero el problema **sin patrón** y después la solución **con patrón**. Las salidas que aparecen en el manual son las reales.

---

## 2. Patrones creacionales

### 2.1 Problemas que abordan los patrones creacionales

Todo programa necesita crear objetos, y hacerlo con `new` por todas partes genera problemas que se notan cuando el proyecto crece:

- **Acoplamiento:** el código que usa un objeto queda atado a la forma concreta de crearlo (qué clase, con qué parámetros).
- **Duplicación:** si crear un objeto requiere varios pasos, esos pasos se repiten en cada sitio donde se necesita.
- **Falta de control:** nada impide crear dos instancias de algo que debería existir una sola vez, o crear un objeto a medias.

Los patrones creacionales encapsulan el proceso de creación para que el resto del programa no tenga que preocuparse de él. En este manual se ven dos: **Singleton** (controlar _cuántas_ instancias existen) y **Builder** (controlar _cómo_ se construye un objeto complejo).

### 2.2 Singleton

#### 2.2.1 Nombre y categoría

**Singleton** (instancia única). Patrón **creacional**.

#### 2.2.2 Propósito

Garantizar que una clase tenga **una sola instancia** en todo el programa y ofrecer un punto de acceso global a ella.

> **Vídeo de apoyo:** [Patrón de diseño Singleton](https://www.youtube.com/watch?v=uB3FFZsdx3w&list=PL1YXwF4Lvrn1c9yrsoG3i0aKuYmIf0FjU&index=4), del canal Programando en JAVA.

#### 2.2.3 Motivación (problema sin patrón)

En Hollywood queremos un **catálogo** que cargue las películas **una vez** y las mantenga en memoria. El problema aparece si cada módulo del programa (altas, consultas...) crea el suyo con `new`: cada catálogo es una **copia independiente** y las copias dejan de coincidir.

> **Paso 5.** Crea `patrones/creacionales/singleton/CatalogoSinSingleton.java`:

```java
package com.mycompany.hollywood.patrones.creacionales.singleton;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.ArrayList;
import java.util.List;

/** Problema: constructor público, cada "new" crea un catálogo independiente. */
public class CatalogoSinSingleton {

    private final List<Pelicula> listaDePeliculasEnMemoria = new ArrayList<>();

    public CatalogoSinSingleton() {
        Director christopherNolan = new Director("Christopher Nolan", "Reino Unido");
        listaDePeliculasEnMemoria.add(
                new Pelicula("Origen", 2010, christopherNolan, 148, 836_000_000L, List.of("Leonardo DiCaprio")));
        listaDePeliculasEnMemoria.add(
                new Pelicula("Interstellar", 2014, christopherNolan, 169, 773_000_000L, List.of("Matthew McConaughey")));
        listaDePeliculasEnMemoria.add(
                new Pelicula("Memento", 2000, christopherNolan, 113, 40_000_000L, List.of("Guy Pearce")));
        System.out.println("  [CatalogoSinSingleton] Catálogo creado con "
                + listaDePeliculasEnMemoria.size() + " películas");
    }

    public void registrarPelicula(Pelicula peliculaNueva) {
        listaDePeliculasEnMemoria.add(peliculaNueva);
    }

    public List<Pelicula> obtenerPeliculas() {
        return List.copyOf(listaDePeliculasEnMemoria);
    }
}
```

El constructor es público, así que nada impide crear tantos catálogos como se quiera. En el `Main`, el módulo de altas registra una película y el de consultas no la ve (ver la salida en el apartado 2.2.6): hay datos **inconsistentes**.

#### 2.2.4 Estructura

```mermaid
classDiagram
direction LR
    class CatalogoDePeliculas {
        -CatalogoDePeliculas instanciaUnica$
        -List~Pelicula~ listaDePeliculasEnMemoria
        -CatalogoDePeliculas()
        +obtenerInstancia()$ CatalogoDePeliculas
        +registrarPelicula(Pelicula peliculaNueva)
        +obtenerPeliculas() List~Pelicula~
    }
    class Main
    Main ..> CatalogoDePeliculas : obtenerInstancia()
    CatalogoDePeliculas --> CatalogoDePeliculas : instanciaUnica
```

El Singleton se construye con tres piezas: un **constructor privado**, un **atributo estático** que guarda la instancia (`instanciaUnica`, la flecha hacia sí misma) y un **método estático** de acceso (`obtenerInstancia()`).

#### 2.2.5 Implementación en Java

> **Paso 6.** Crea `patrones/creacionales/singleton/CatalogoDePeliculas.java`:

```java
package com.mycompany.hollywood.patrones.creacionales.singleton;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.ArrayList;
import java.util.List;

/** Singleton: una única instancia del catálogo, compartida por todo el programa. */
public class CatalogoDePeliculas {

    /** Guarda la única instancia; es null hasta que alguien la pide. */
    private static CatalogoDePeliculas instanciaUnica;

    private final List<Pelicula> listaDePeliculasEnMemoria = new ArrayList<>();

    /** Constructor privado: fuera de la clase no se puede hacer "new". */
    private CatalogoDePeliculas() {
        Director christopherNolan = new Director("Christopher Nolan", "Reino Unido");
        listaDePeliculasEnMemoria.add(
                new Pelicula("Origen", 2010, christopherNolan, 148, 836_000_000L, List.of("Leonardo DiCaprio")));
        listaDePeliculasEnMemoria.add(
                new Pelicula("Interstellar", 2014, christopherNolan, 169, 773_000_000L, List.of("Matthew McConaughey")));
        listaDePeliculasEnMemoria.add(
                new Pelicula("Memento", 2000, christopherNolan, 113, 40_000_000L, List.of("Guy Pearce")));
        System.out.println("  [CatalogoDePeliculas] Catálogo creado con "
                + listaDePeliculasEnMemoria.size() + " películas");
    }

    /** Crea la instancia la primera vez; "synchronized" evita duplicados si hay varios hilos. */
    public static synchronized CatalogoDePeliculas obtenerInstancia() {
        if (instanciaUnica == null) {
            instanciaUnica = new CatalogoDePeliculas();
        }
        return instanciaUnica;
    }

    public void registrarPelicula(Pelicula peliculaNueva) {
        listaDePeliculasEnMemoria.add(peliculaNueva);
    }

    public List<Pelicula> obtenerPeliculas() {
        return List.copyOf(listaDePeliculasEnMemoria);
    }
}
```

- `private CatalogoDePeliculas()`: fuera de la clase es imposible hacer `new`, así que solo esta clase decide cuándo se crea la instancia.
- `instanciaUnica`: vale `null` hasta la primera petición (_lazy_).
- `obtenerInstancia()`: la crea si no existe y siempre devuelve la misma. Es `synchronized` para que, si dos hilos la piden a la vez, no se creen dos instancias.

#### 2.2.6 Ejemplo de uso y salida

> **Paso 7.** Crea `patrones/creacionales/singleton/Main.java` y ejecútalo:

```java
package com.mycompany.hollywood.patrones.creacionales.singleton;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Compara dos módulos con y sin Singleton. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        System.out.println("=== SIN PATRÓN: cada módulo crea su propio catálogo ===");
        CatalogoSinSingleton catalogoDelModuloDeAltas = new CatalogoSinSingleton();
        CatalogoSinSingleton catalogoDelModuloDeConsultas = new CatalogoSinSingleton();

        catalogoDelModuloDeAltas.registrarPelicula(crearPeliculaDeEjemplo());
        System.out.println("Películas que ve el módulo de altas: "
                + catalogoDelModuloDeAltas.obtenerPeliculas().size());
        System.out.println("Películas que ve el módulo de consultas: "
                + catalogoDelModuloDeConsultas.obtenerPeliculas().size());
        System.out.println("¿Son el mismo objeto? "
                + (catalogoDelModuloDeAltas == catalogoDelModuloDeConsultas));

        System.out.println();
        System.out.println("=== CON SINGLETON: todos piden la misma instancia ===");
        CatalogoDePeliculas catalogoDelModuloDeAltasConSingleton = CatalogoDePeliculas.obtenerInstancia();
        CatalogoDePeliculas catalogoDelModuloDeConsultasConSingleton = CatalogoDePeliculas.obtenerInstancia();

        catalogoDelModuloDeAltasConSingleton.registrarPelicula(crearPeliculaDeEjemplo());
        System.out.println("Películas que ve el módulo de altas: "
                + catalogoDelModuloDeAltasConSingleton.obtenerPeliculas().size());
        System.out.println("Películas que ve el módulo de consultas: "
                + catalogoDelModuloDeConsultasConSingleton.obtenerPeliculas().size());
        System.out.println("¿Son el mismo objeto? "
                + (catalogoDelModuloDeAltasConSingleton == catalogoDelModuloDeConsultasConSingleton));
    }

    private static Pelicula crearPeliculaDeEjemplo() {
        Director lanaWachowski = new Director("Lana Wachowski", "Estados Unidos");
        return new Pelicula("Matrix", 1999, lanaWachowski, 136, 467_000_000L, List.of("Keanu Reeves"));
    }
}
```

Salida por consola:

```text
=== SIN PATRÓN: cada módulo crea su propio catálogo ===
  [CatalogoSinSingleton] Catálogo creado con 3 películas
  [CatalogoSinSingleton] Catálogo creado con 3 películas
Películas que ve el módulo de altas: 4
Películas que ve el módulo de consultas: 3
¿Son el mismo objeto? false

=== CON SINGLETON: todos piden la misma instancia ===
  [CatalogoDePeliculas] Catálogo creado con 3 películas
Películas que ve el módulo de altas: 4
Películas que ve el módulo de consultas: 4
¿Son el mismo objeto? true
```

Sin patrón, cada módulo crea su catálogo y ve datos distintos (4 frente a 3, objetos diferentes). Con Singleton el catálogo se crea **una sola vez** y los dos módulos comparten el mismo objeto (`true`).

#### 2.2.7 Ventajas e inconvenientes

**Ventajas**

- Garantiza una única instancia: los datos son consistentes para todos los módulos.
- Punto de acceso único y sencillo (`obtenerInstancia()`).
- Se crea solo cuando se necesita y se carga una vez (ahorro de recursos).

**Inconvenientes**

- Es un **estado global** disfrazado: cualquier clase puede modificarlo y es difícil saber quién lo cambió.
- Oculta dependencias: una clase que llama a `obtenerInstancia()` no lo declara en su constructor, y eso dificulta las pruebas y sustituir la clase por otra.
- Exige cuidado con los hilos (de ahí el `synchronized`).
- Si se abusa, vuelve el código rígido; muchos autores lo consideran un patrón polémico.

#### 2.2.8 Cuándo usarlo y cuándo no

**Cuándo sí:** cuando el recurso es único por naturaleza y compartirlo es lo correcto: la conexión o base de datos de la aplicación, la configuración global, un registro de actividad (_log_). En Java, `Runtime.getRuntime()` es un ejemplo conocido.

**Cuándo no:** cuando solo se quiere "tener acceso cómodo desde cualquier sitio" (para eso es mejor pasar el objeto por parámetro), cuando se necesitan varias instancias distintas (por ejemplo, una por usuario) o cuando se van a escribir pruebas que requieren sustituir el objeto.

#### 2.2.9 Patrones relacionados

- **Abstract Factory** y **Facade** suelen implementarse como Singleton, porque normalmente basta una instancia.
- En este manual, el catálogo Singleton se reutiliza como origen de datos en el **Adapter** (apartado 3.2) y en el **Strategy** (apartado 4.3).

### 2.3 Builder

#### 2.3.1 Nombre y categoría

**Builder** (constructor paso a paso). Patrón **creacional**.

#### 2.3.2 Propósito

Separar la **construcción** de un objeto complejo de su representación, para crearlo paso a paso, de forma legible y comprobando que está completo antes de entregarlo.

> **Vídeo de apoyo:** [Patrón de diseño Builder](https://www.youtube.com/watch?v=MRoZCgtQX1E&list=PL1YXwF4Lvrn1c9yrsoG3i0aKuYmIf0FjU&index=6), del canal Programando en JAVA.

#### 2.3.3 Motivación (problema sin patrón)

Una `Pelicula` tiene seis atributos: título, año, director, duración, recaudación y actores. Crearla con el constructor completo obliga a pasar los seis valores **por posición**, como se hizo en el catálogo del Singleton:

```java
Pelicula peliculaSinBuilder = new Pelicula("Kill Bill: Volumen 2", 2004, quentinTarantino,
        137, 152_000_000L, // dos números seguidos: fácil intercambiarlos sin darse cuenta
        List.of("Uma Thurman", "David Carradine"));
```

Problemas: no se entiende qué es cada valor sin consultar la clase, es fácil cambiar el orden de dos parámetros del mismo tipo (la duración y la recaudación son ambos números) y hay que escribir `List.of()` para lo que no se tiene. Además, nada comprueba que los datos obligatorios estén presentes.

#### 2.3.4 Estructura

```mermaid
classDiagram
direction LR
    class ConstructorDePelicula {
        -String titulo
        -int anioDeEstreno
        -Director director
        -int duracionEnMinutos
        -long recaudacionEnDolares
        -List~String~ listaDeActores
        +conTitulo(String) ConstructorDePelicula
        +conAnioDeEstreno(int) ConstructorDePelicula
        +dirigidaPor(Director) ConstructorDePelicula
        +conDuracionEnMinutos(int) ConstructorDePelicula
        +conRecaudacionEnDolares(long) ConstructorDePelicula
        +conActor(String) ConstructorDePelicula
        +construir() Pelicula
    }
    class Pelicula
    ConstructorDePelicula ..> Pelicula : crea
```

El _Builder_ acumula los datos con métodos encadenados (cada uno devuelve el propio constructor) y `construir()` entrega el producto final.

#### 2.3.5 Implementación en Java

> **Paso 8.** Crea `patrones/creacionales/builder/ConstructorDePelicula.java`:

```java
package com.mycompany.hollywood.patrones.creacionales.builder;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.ArrayList;
import java.util.List;

/** Builder: construye una película paso a paso, con llamadas encadenadas y validación final. */
public class ConstructorDePelicula {

    private String titulo;
    private int anioDeEstreno;
    private Director director;
    private int duracionEnMinutos;
    private long recaudacionEnDolares;
    private final List<String> listaDeActores = new ArrayList<>();

    // Cada método devuelve "this" para poder encadenar las llamadas.
    public ConstructorDePelicula conTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public ConstructorDePelicula conAnioDeEstreno(int anioDeEstreno) {
        this.anioDeEstreno = anioDeEstreno;
        return this;
    }

    public ConstructorDePelicula dirigidaPor(Director director) {
        this.director = director;
        return this;
    }

    public ConstructorDePelicula conDuracionEnMinutos(int duracionEnMinutos) {
        this.duracionEnMinutos = duracionEnMinutos;
        return this;
    }

    public ConstructorDePelicula conRecaudacionEnDolares(long recaudacionEnDolares) {
        this.recaudacionEnDolares = recaudacionEnDolares;
        return this;
    }

    public ConstructorDePelicula conActor(String nombreDelActor) {
        this.listaDeActores.add(nombreDelActor);
        return this;
    }

    /** Entrega la película; falla si faltan los datos obligatorios. */
    public Pelicula construir() {
        if (titulo == null || director == null) {
            throw new IllegalStateException("Faltan datos obligatorios: título y director");
        }
        return new Pelicula(titulo, anioDeEstreno, director, duracionEnMinutos,
                recaudacionEnDolares, List.copyOf(listaDeActores));
    }
}
```

- Cada método `conXxx` guarda un dato y devuelve `this`, lo que permite **encadenar** llamadas.
- Los nombres (`dirigidaPor`) hacen que el código se lea casi como una frase.
- `construir()` valida que existan los datos obligatorios (título y director) y lanza una excepción si faltan.
- Se ha escrito a mano; Lombok puede generar un builder con `@Builder`, pero entonces el patrón quedaría oculto.

#### 2.3.6 Ejemplo de uso y salida

> **Paso 9.** Crea `patrones/creacionales/builder/Main.java` y ejecútalo:

```java
package com.mycompany.hollywood.patrones.creacionales.builder;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Crea la misma película con el constructor largo y con el Builder. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        Director quentinTarantino = new Director("Quentin Tarantino", "Estados Unidos");

        System.out.println("=== SIN PATRÓN: constructor con seis parámetros posicionales ===");
        Pelicula peliculaSinBuilder = new Pelicula("Kill Bill: Volumen 2", 2004, quentinTarantino,
                137, 152_000_000L, // dos números seguidos: fácil intercambiarlos sin darse cuenta
                List.of("Uma Thurman", "David Carradine"));
        mostrarPelicula(peliculaSinBuilder);

        System.out.println();
        System.out.println("=== CON BUILDER: cada dato indica qué es ===");
        Pelicula peliculaConBuilder = new ConstructorDePelicula()
                .conTitulo("Kill Bill: Volumen 2")
                .conAnioDeEstreno(2004)
                .dirigidaPor(quentinTarantino)
                .conDuracionEnMinutos(137)
                .conRecaudacionEnDolares(152_000_000L)
                .conActor("Uma Thurman")
                .conActor("David Carradine")
                .construir();
        mostrarPelicula(peliculaConBuilder);

        System.out.println();
        System.out.println("=== VALIDACIÓN: película sin director ===");
        try {
            new ConstructorDePelicula().conTitulo("Película incompleta").construir();
        } catch (IllegalStateException excepcionDeDatosIncompletos) {
            System.out.println("Error controlado: " + excepcionDeDatosIncompletos.getMessage());
        }
    }

    private static void mostrarPelicula(Pelicula peliculaAMostrar) {
        System.out.println(peliculaAMostrar.titulo() + " (" + peliculaAMostrar.anioDeEstreno() + ")"
                + " | director: " + peliculaAMostrar.director().nombreCompleto()
                + " | " + peliculaAMostrar.duracionEnMinutos() + " min"
                + " | actores: " + peliculaAMostrar.listaDeActores().size());
    }
}
```

Salida por consola:

```text
=== SIN PATRÓN: constructor con seis parámetros posicionales ===
Kill Bill: Volumen 2 (2004) | director: Quentin Tarantino | 137 min | actores: 2

=== CON BUILDER: cada dato indica qué es ===
Kill Bill: Volumen 2 (2004) | director: Quentin Tarantino | 137 min | actores: 2

=== VALIDACIÓN: película sin director ===
Error controlado: Faltan datos obligatorios: título y director
```

Las dos películas son idénticas, pero con el Builder cada dato indica qué es, se pueden omitir los opcionales y el intento de crear una película sin director falla con un mensaje claro.

#### 2.3.7 Ventajas e inconvenientes

**Ventajas**

- Código legible: cada valor va acompañado de su significado.
- Permite omitir datos opcionales sin escribir constructores para cada combinación.
- Valida el objeto antes de entregarlo.
- El mismo proceso de construcción puede reutilizarse.

**Inconvenientes**

- Hay que escribir una clase adicional y repetir en ella los atributos del producto.
- Para objetos pequeños es más código del que aporta.
- El objeto se puede quedar sin validar si alguien salta el Builder y usa los constructores públicos directamente.

#### 2.3.8 Cuándo usarlo y cuándo no

**Cuándo sí:** objetos con muchos atributos, varios de ellos opcionales. En Java, `StringBuilder` y `Stream.builder()` siguen la misma idea.

**Cuándo no:** clases con dos o tres atributos obligatorios (un constructor normal es más claro) o cuando los objetos son siempre iguales.

#### 2.3.9 Patrones relacionados

- **Factory Method** y **Abstract Factory** también crean objetos, pero deciden _qué clase_ instanciar; Builder decide _cómo se arma_ un único objeto complejo, paso a paso.
- **Composite**: un Builder se usa a menudo para construir estructuras de ese tipo.

---

## 3. Patrones estructurales

### 3.1 Problemas que abordan los patrones estructurales

Los patrones estructurales explican cómo **combinar clases y objetos** para formar estructuras mayores manteniendo el código flexible. Resuelven problemas como:

- Clases que **no encajan** porque tienen interfaces distintas (un servicio externo con otro formato).
- Necesidad de **añadir funciones** a una clase sin modificarla ni llenar el proyecto de subclases.
- Estructuras que crecen y se vuelven difíciles de manejar.

En este manual se ven **Adapter** (hacer compatibles dos interfaces) y **Decorator** (añadir responsabilidades sin tocar la clase original).

### 3.2 Adapter

#### 3.2.1 Nombre y categoría

**Adapter** (adaptador). Patrón **estructural**.

#### 3.2.2 Propósito

Permitir que dos clases con **interfaces incompatibles** trabajen juntas, mediante una clase intermedia que traduce una interfaz a la otra.

> **Vídeo de apoyo:** [Patrones de diseño Adapter](https://www.youtube.com/watch?v=N7Vb4X2MNCI), del canal Luigi Code.

#### 3.2.3 Motivación (problema sin patrón)

Un servicio externo nos entrega películas como líneas CSV (`titulo;anio;director;duracion;recaudacion`). No podemos modificarlo, y nuestra aplicación trabaja con objetos `Pelicula`. Simulamos el servicio con una clase que imprime un aviso cada vez que se le consulta:

> **Paso 10.** Crea `patrones/estructurales/adapter/CatalogoExternoCsv.java`:

```java
package com.mycompany.hollywood.patrones.estructurales.adapter;

import java.util.List;

/**
 * Servicio externo que simulamos: entrega las películas como líneas CSV.
 * Formato: titulo;anio;director;duracion_min;recaudacion_usd. No se puede modificar.
 */
public class CatalogoExternoCsv {

    public List<String> obtenerLineasCsv() {
        System.out.println("  [CSV] Leyendo el servicio externo...");
        return List.of(
                "Tenet;2020;Christopher Nolan;150;365000000",
                "Dunkerque;2017;Christopher Nolan;106;527000000",
                "Jackie Brown;1997;Quentin Tarantino;154;74000000");
    }
}
```

Sin patrón, el código cliente tiene que interpretar el CSV él mismo:

```java
for (String lineaCsv : catalogoExterno.obtenerLineasCsv()) {
    String[] camposDeLaLinea = lineaCsv.split(";"); // el cliente conoce el formato externo
    System.out.println(camposDeLaLinea[0] + " (" + camposDeLaLinea[1] + ")");
}
```

El cliente queda atado al formato externo: si cambia el separador, o hay que mostrar el catálogo propio y el CSV con el mismo código, hay que duplicar o reescribir lógica.

#### 3.2.4 Estructura

```mermaid
classDiagram
direction LR
    class ProveedorDePeliculas {
        <<interface>>
        +obtenerPeliculas() List~Pelicula~
    }
    class CatalogoExternoCsv {
        +obtenerLineasCsv() List~String~
    }
    class AdaptadorDeCatalogoCsv {
        -CatalogoExternoCsv catalogoExterno
        +obtenerPeliculas() List~Pelicula~
    }
    class Main
    ProveedorDePeliculas <|.. AdaptadorDeCatalogoCsv
    AdaptadorDeCatalogoCsv --> CatalogoExternoCsv : usa
    Main ..> ProveedorDePeliculas
```

Hay tres papeles: el **objetivo** (`ProveedorDePeliculas`, lo que el cliente espera), el **adaptado** (`CatalogoExternoCsv`, lo que ya existe) y el **adaptador** (`AdaptadorDeCatalogoCsv`, que implementa el objetivo y por dentro llama al adaptado).

#### 3.2.5 Implementación en Java

> **Paso 11.** Crea la interfaz que espera nuestra aplicación (el objetivo), `patrones/estructurales/adapter/ProveedorDePeliculas.java`:

```java
package com.mycompany.hollywood.patrones.estructurales.adapter;

import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Interfaz que espera nuestra aplicación (el "objetivo" del Adapter). */
@FunctionalInterface
public interface ProveedorDePeliculas {

    List<Pelicula> obtenerPeliculas();
}
```

> **Paso 12.** Crea el adaptador, `patrones/estructurales/adapter/AdaptadorDeCatalogoCsv.java`:

```java
package com.mycompany.hollywood.patrones.estructurales.adapter;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Adapter: traduce las líneas CSV del servicio externo a objetos {@link Pelicula}. */
public class AdaptadorDeCatalogoCsv implements ProveedorDePeliculas {

    private static final String SEPARADOR_DE_CAMPOS = ";";
    private static final String NACIONALIDAD_DESCONOCIDA = "Desconocida";

    private final CatalogoExternoCsv catalogoExterno;

    public AdaptadorDeCatalogoCsv(CatalogoExternoCsv catalogoExterno) {
        this.catalogoExterno = catalogoExterno;
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        return catalogoExterno.obtenerLineasCsv().stream()
                .map(this::convertirLineaEnPelicula)
                .toList();
    }

    private Pelicula convertirLineaEnPelicula(String lineaCsv) {
        String[] camposDeLaLinea = lineaCsv.split(SEPARADOR_DE_CAMPOS);
        // El CSV no trae nacionalidad ni actores: se rellenan con valores neutros.
        Director directorDeLaPelicula = new Director(camposDeLaLinea[2], NACIONALIDAD_DESCONOCIDA);
        return new Pelicula(camposDeLaLinea[0], Integer.parseInt(camposDeLaLinea[1]), directorDeLaPelicula,
                Integer.parseInt(camposDeLaLinea[3]), Long.parseLong(camposDeLaLinea[4]), List.of());
    }
}
```

- Implementa `ProveedorDePeliculas`, así que para el cliente es un proveedor más.
- Guarda una referencia al servicio externo (**composición**) y le pide las líneas.
- `convertirLineaEnPelicula` hace la traducción: separa los campos y convierte los números.
- El CSV no trae la nacionalidad ni los actores, y se rellenan con valores neutros: un adaptador puede perder o inventar información.

#### 3.2.6 Ejemplo de uso y salida

> **Paso 13.** Crea `patrones/estructurales/adapter/Main.java` y ejecútalo:

```java
package com.mycompany.hollywood.patrones.estructurales.adapter;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.creacionales.singleton.CatalogoDePeliculas;

/** Muestra películas de dos orígenes distintos (catálogo propio y CSV) con el mismo código de cliente. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        CatalogoExternoCsv catalogoExterno = new CatalogoExternoCsv();

        System.out.println("=== SIN PATRÓN: el cliente interpreta el CSV él mismo ===");
        for (String lineaCsv : catalogoExterno.obtenerLineasCsv()) {
            String[] camposDeLaLinea = lineaCsv.split(";"); // el cliente conoce el formato externo
            System.out.println(camposDeLaLinea[0] + " (" + camposDeLaLinea[1] + ")");
        }

        // Ambos orígenes cumplen ProveedorDePeliculas: el cliente no sabe cuál usa.
        ProveedorDePeliculas proveedorDelCatalogoPropio = CatalogoDePeliculas.obtenerInstancia()::obtenerPeliculas;
        ProveedorDePeliculas proveedorDesdeCsv = new AdaptadorDeCatalogoCsv(catalogoExterno);

        System.out.println();
        System.out.println("=== CON ADAPTER: origen catálogo propio ===");
        mostrarCatalogo(proveedorDelCatalogoPropio);

        System.out.println();
        System.out.println("=== CON ADAPTER: origen CSV externo ===");
        mostrarCatalogo(proveedorDesdeCsv);
    }

    /** Código de cliente: solo conoce la interfaz, no el formato de origen. */
    private static void mostrarCatalogo(ProveedorDePeliculas proveedorDePeliculas) {
        for (Pelicula peliculaActual : proveedorDePeliculas.obtenerPeliculas()) {
            System.out.println(peliculaActual.titulo() + " (" + peliculaActual.anioDeEstreno() + ")"
                    + " | director: " + peliculaActual.director().nombreCompleto()
                    + " | " + peliculaActual.duracionEnMinutos() + " min");
        }
    }
}
```

Salida por consola:

```text
=== SIN PATRÓN: el cliente interpreta el CSV él mismo ===
  [CSV] Leyendo el servicio externo...
Tenet (2020)
Dunkerque (2017)
Jackie Brown (1997)
  [CatalogoDePeliculas] Catálogo creado con 3 películas

=== CON ADAPTER: origen catálogo propio ===
Origen (2010) | director: Christopher Nolan | 148 min
Interstellar (2014) | director: Christopher Nolan | 169 min
Memento (2000) | director: Christopher Nolan | 113 min

=== CON ADAPTER: origen CSV externo ===
  [CSV] Leyendo el servicio externo...
Tenet (2020) | director: Christopher Nolan | 150 min
Dunkerque (2017) | director: Christopher Nolan | 106 min
Jackie Brown (1997) | director: Quentin Tarantino | 154 min
```

El método `mostrarCatalogo` recibe un `ProveedorDePeliculas` y no sabe si los datos vienen del catálogo Singleton (Paso 6) o de un CSV externo: ambos orígenes son intercambiables, y es posible porque la interfaz tiene un único método.

#### 3.2.7 Ventajas e inconvenientes

**Ventajas**

- No se modifica el código externo, que muchas veces no se puede tocar.
- El cliente se desacopla del formato de origen y es reutilizable con cualquier proveedor.
- La conversión queda en un único lugar (principio de responsabilidad única).
- Añadir otro origen (XML, una API) solo requiere otro adaptador.

**Inconvenientes**

- Mínimo, se añade una clase, a veces como aquí una interfaz más.
- La conversión puede perder información o requerir datos inventados.

#### 3.2.8 Cuándo usarlo y cuándo no

**Cuándo sí:** integrar librerías o servicios de terceros, importar datos en otros formatos (CSV, XML, APIs) o aprovechar código antiguo (_legacy_) sin reescribirlo.

**Cuándo no:** si controlas ambas partes, es mejor unificar las interfaces; y si solo hay que añadir funciones, el patrón adecuado es otro (Decorator).

#### 3.2.9 Patrones relacionados

- **Decorator:** también envuelve un objeto, pero conserva **la misma interfaz** y añade funciones; el Adapter **cambia** la interfaz.
- **Facade:** simplifica un subsistema entero; el Adapter solo traduce una interfaz concreta.
- **Proxy:** mantiene la misma interfaz y controla el acceso al objeto.
- **Bridge:** separa abstracción e implementación desde el diseño inicial; el Adapter se aplica a algo ya existente.

### 3.3 Decorator

#### 3.3.1 Nombre y categoría

**Decorator** (decorador). Patrón **estructural**.

#### 3.3.2 Propósito

Añadir responsabilidades a un objeto **de forma dinámica**, envolviéndolo en otros objetos que comparten su misma interfaz, sin modificar su clase ni crear una subclase por cada combinación.

> **Vídeo de apoyo:** [Patrones de diseño Decorator](https://www.youtube.com/watch?v=KVkzs3nFZfs), del canal Luigi Code.

#### 3.3.3 Motivación (problema sin patrón)

Queremos que el proveedor CSV del apartado anterior **registre en consola cada petición** y **guarde en memoria** el resultado para no volver a leer el servicio externo cada vez. Con herencia, la solución es una subclase del adaptador:

> **Paso 14.** Crea `patrones/estructurales/decorator/AdaptadorConRegistroYCache.java`:

```java
package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.estructurales.adapter.AdaptadorDeCatalogoCsv;
import com.mycompany.hollywood.patrones.estructurales.adapter.CatalogoExternoCsv;

import java.util.List;

/** Problema: una subclase por cada combinación de funciones (aquí registro + caché). */
public class AdaptadorConRegistroYCache extends AdaptadorDeCatalogoCsv {

    private List<Pelicula> listaEnCache;

    public AdaptadorConRegistroYCache(CatalogoExternoCsv catalogoExterno) {
        super(catalogoExterno);
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        System.out.println("[REGISTRO] se piden las películas");
        if (listaEnCache == null) {
            listaEnCache = super.obtenerPeliculas();
        }
        return listaEnCache;
    }
}
```

Funciona, pero mezcla dos responsabilidades. Si en algún sitio solo queremos registro y en otro solo caché, hace falta una subclase más por cada combinación; con tres funciones serían ocho clases. Además la herencia se decide al escribir el código, no al ejecutarlo.

#### 3.3.4 Estructura

```mermaid
classDiagram
direction LR
    class ProveedorDePeliculas {
        <<interface>>
        +obtenerPeliculas() List~Pelicula~
    }
    class AdaptadorDeCatalogoCsv
    class ProveedorDecorador {
        <<abstract>>
        -ProveedorDePeliculas proveedorEnvuelto
        +obtenerPeliculas() List~Pelicula~
    }
    class ProveedorConRegistro
    class ProveedorConCache {
        -List~Pelicula~ listaEnCache
    }
    ProveedorDePeliculas <|.. AdaptadorDeCatalogoCsv
    ProveedorDePeliculas <|.. ProveedorDecorador
    ProveedorDecorador <|-- ProveedorConRegistro
    ProveedorDecorador <|-- ProveedorConCache
    ProveedorDecorador o--> ProveedorDePeliculas : envuelve
```

El truco del patrón: el decorador **es un** `ProveedorDePeliculas` (implementa la interfaz) y **tiene un** `ProveedorDePeliculas` (el envuelto). Por eso se pueden apilar unos sobre otros. Aquí el componente original es el `AdaptadorDeCatalogoCsv`, por lo que los dos patrones estructurales se combinan.

#### 3.3.5 Implementación en Java

> **Paso 15.** Crea el decorador base, que delega todo en el proveedor envuelto, `patrones/estructurales/decorator/ProveedorDecorador.java`:

```java
package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.estructurales.adapter.ProveedorDePeliculas;

import java.util.List;

/** Decorator base: es un proveedor y además envuelve a otro; por defecto delega en él. */
public abstract class ProveedorDecorador implements ProveedorDePeliculas {

    private final ProveedorDePeliculas proveedorEnvuelto;

    protected ProveedorDecorador(ProveedorDePeliculas proveedorEnvuelto) {
        this.proveedorEnvuelto = proveedorEnvuelto;
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        return proveedorEnvuelto.obtenerPeliculas();
    }
}
```

> **Paso 16.** Crea el decorador que registra la actividad, `patrones/estructurales/decorator/ProveedorConRegistro.java`:

```java
package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.estructurales.adapter.ProveedorDePeliculas;

import java.util.List;

/** Decorator concreto: escribe en consola cada petición y el número de películas devueltas. */
public class ProveedorConRegistro extends ProveedorDecorador {

    public ProveedorConRegistro(ProveedorDePeliculas proveedorEnvuelto) {
        super(proveedorEnvuelto);
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        System.out.println("[REGISTRO] se piden las películas");
        List<Pelicula> listaDePeliculas = super.obtenerPeliculas();
        System.out.println("[REGISTRO] se devuelven " + listaDePeliculas.size() + " películas");
        return listaDePeliculas;
    }
}
```

> **Paso 17.** Crea el decorador que añade caché, `patrones/estructurales/decorator/ProveedorConCache.java`:

```java
package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.estructurales.adapter.ProveedorDePeliculas;

import java.util.List;

/** Decorator concreto: guarda el resultado en memoria para no repetir la consulta. */
public class ProveedorConCache extends ProveedorDecorador {

    private List<Pelicula> listaEnCache;

    public ProveedorConCache(ProveedorDePeliculas proveedorEnvuelto) {
        super(proveedorEnvuelto);
    }

    @Override
    public List<Pelicula> obtenerPeliculas() {
        if (listaEnCache == null) {
            System.out.println("[CACHÉ] fallo: se consulta al proveedor envuelto");
            listaEnCache = super.obtenerPeliculas();
        } else {
            System.out.println("[CACHÉ] acierto: se responde desde memoria");
        }
        return listaEnCache;
    }
}
```

- `ProveedorDecorador` evita repetir la delegación: cada decorador solo sobrescribe lo que cambia.
- `ProveedorConRegistro` escribe un mensaje antes y otro después de delegar.
- `ProveedorConCache` responde desde memoria si ya tiene los datos; si no, consulta al proveedor envuelto y los guarda.

#### 3.3.6 Ejemplo de uso y salida

> **Paso 18.** Crea `patrones/estructurales/decorator/Main.java` y ejecútalo:

```java
package com.mycompany.hollywood.patrones.estructurales.decorator;

import com.mycompany.hollywood.patrones.estructurales.adapter.AdaptadorDeCatalogoCsv;
import com.mycompany.hollywood.patrones.estructurales.adapter.CatalogoExternoCsv;
import com.mycompany.hollywood.patrones.estructurales.adapter.ProveedorDePeliculas;

/** Apila decoradores sobre el adaptador CSV sin modificarlo. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        System.out.println("=== SIN PATRÓN: subclase que mezcla registro y caché ===");
        ProveedorDePeliculas proveedorConHerencia = new AdaptadorConRegistroYCache(new CatalogoExternoCsv());
        System.out.println("Primera consulta: " + proveedorConHerencia.obtenerPeliculas().size() + " películas");
        System.out.println("Segunda consulta: " + proveedorConHerencia.obtenerPeliculas().size() + " películas");

        System.out.println();
        System.out.println("=== CON DECORATOR: caché( registro( adaptador ) ) ===");
        ProveedorDePeliculas proveedorBase = new AdaptadorDeCatalogoCsv(new CatalogoExternoCsv());
        ProveedorDePeliculas proveedorDecorado = new ProveedorConCache(new ProveedorConRegistro(proveedorBase));

        System.out.println("Primera consulta: " + proveedorDecorado.obtenerPeliculas().size() + " películas");
        System.out.println("Segunda consulta: " + proveedorDecorado.obtenerPeliculas().size() + " películas");

        System.out.println();
        System.out.println("=== CON DECORATOR: otra combinación, solo registro ===");
        ProveedorDePeliculas proveedorSoloConRegistro = new ProveedorConRegistro(proveedorBase);
        System.out.println("Consulta: " + proveedorSoloConRegistro.obtenerPeliculas().size() + " películas");
    }
}
```

Salida por consola:

```text
=== SIN PATRÓN: subclase que mezcla registro y caché ===
[REGISTRO] se piden las películas
  [CSV] Leyendo el servicio externo...
Primera consulta: 3 películas
[REGISTRO] se piden las películas
Segunda consulta: 3 películas

=== CON DECORATOR: caché( registro( adaptador ) ) ===
[CACHÉ] fallo: se consulta al proveedor envuelto
[REGISTRO] se piden las películas
  [CSV] Leyendo el servicio externo...
[REGISTRO] se devuelven 3 películas
Primera consulta: 3 películas
[CACHÉ] acierto: se responde desde memoria
Segunda consulta: 3 películas

=== CON DECORATOR: otra combinación, solo registro ===
[REGISTRO] se piden las películas
  [CSV] Leyendo el servicio externo...
[REGISTRO] se devuelven 3 películas
Consulta: 3 películas
```

En la segunda consulta solo aparece el mensaje de la caché: la petición no llega al registro ni al servicio CSV (no se imprime `[CSV] Leyendo...`). El **orden** de apilado importa: con `caché( registro( adaptador ) )` el registro solo ve las consultas que la caché no resuelve. La última parte muestra otra combinación (solo registro) sin crear ninguna clase nueva.

#### 3.3.7 Ventajas e inconvenientes

**Ventajas**

- Se combinan funciones libremente y en tiempo de ejecución, sin explosión de subclases.
- No se modifica la clase original (principio abierto/cerrado).
- Cada decorador tiene una única responsabilidad.

**Inconvenientes**

- Aparecen muchas clases pequeñas.
- El orden de apilado cambia el resultado y puede confundir.
- Depurar es más difícil, porque una llamada atraviesa varios objetos antes de llegar al real.

#### 3.3.8 Cuándo usarlo y cuándo no

**Cuándo sí:** funciones transversales como registro de actividad, caché, seguridad, compresión o medición de tiempos. Los flujos de entrada/salida de Java usan este patrón: `new BufferedReader(new FileReader("fichero.txt"))`.

**Cuándo no:** si la función es fija y siempre se usa, es más simple incluirla en la propia clase; tampoco conviene si el código depende de la clase concreta del objeto (un decorador no es la clase original, solo implementa su interfaz).

#### 3.3.9 Patrones relacionados

- **Adapter:** cambia la interfaz; el Decorator la mantiene.
- **Proxy:** se parece mucho, pero su fin es controlar el acceso al objeto, no añadir funciones.
- **Composite:** también se basa en composición recursiva, con otro objetivo.
- **Strategy:** cambia el comportamiento _por dentro_ del objeto; el Decorator lo cambia _por fuera_.

---

## 4. Patrones de comportamiento

### 4.1 Problemas que abordan los patrones de comportamiento

Los patrones de comportamiento se ocupan de cómo se **reparten las responsabilidades** entre objetos y de cómo **se comunican**. Resuelven problemas como:

- Un objeto necesita **avisar a otros** de lo que le ocurre sin conocerlos.
- Un mismo trabajo se puede hacer de **varias formas** y se quiere poder elegirlas sin llenar el código de condicionales.

En este manual se ven **Observer** (avisar a los interesados) y **Strategy** (algoritmos intercambiables).

### 4.2 Observer

#### 4.2.1 Nombre y categoría

**Observer** (observador). Patrón de **comportamiento**.

#### 4.2.2 Propósito

Definir una relación de **uno a muchos**: cuando un objeto cambia, todos los que dependen de él se enteran automáticamente, sin que el objeto los conozca por su clase concreta.

> **Vídeo de apoyo:** [Patrón de diseño Observer](https://www.youtube.com/watch?v=JIN--0m_V7Q&list=PL1YXwF4Lvrn1c9yrsoG3i0aKuYmIf0FjU&index=7), del canal Programando en JAVA.

#### 4.2.3 Motivación (problema sin patrón)

Cuando se publica una reseña de una película queremos hacer dos cosas: recalcular la **media** de puntuación y **alertar** si la nota es baja. Si el gestor de reseñas lo hace él mismo:

> **Paso 19.** Crea `patrones/comportamiento/observer/GestorDeResenasSinObserver.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Problema: el gestor conoce y llama directamente a cada interesado.
 * Para avisar a uno más hay que editar esta clase.
 */
public class GestorDeResenasSinObserver {

    private final List<Integer> listaDePuntuacionesRecibidas = new ArrayList<>();

    public void publicarResena(Resena resena) {
        // Aviso 1: recalcular la media
        listaDePuntuacionesRecibidas.add(resena.puntuacionSobreDiez());
        double media = listaDePuntuacionesRecibidas.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println(String.format(Locale.ROOT, "[MEDIA] %s: %.1f sobre 10", resena.pelicula().titulo(), media));

        // Aviso 2: alertar si la nota es baja
        if (resena.puntuacionSobreDiez() < 5) {
            System.out.println("[ALERTA] " + resena.pelicula().titulo() + ": reseña baja de " + resena.nombreDelCritico());
        }
    }
}
```

El gestor conoce y ejecuta cada aviso. Para añadir otro (por ejemplo, enviar un correo al director) hay que editar el gestor, y si algún día solo interesa uno de los avisos no hay forma de desactivar el otro sin tocar el código.

#### 4.2.4 Estructura

```mermaid
classDiagram
direction LR
    class ObservadorDeResenas {
        <<interface>>
        +alPublicarseUnaResena(Resena resena)
    }
    class PublicadorDeResenas {
        -List~ObservadorDeResenas~ listaDeObservadores
        +suscribir(ObservadorDeResenas observadorNuevo)
        +cancelarSuscripcion(ObservadorDeResenas observadorABorrar)
        +publicarResena(Resena resena)
    }
    class CalculadoraDeMediaDePuntuacion
    class AvisadorDeResenaBaja
    PublicadorDeResenas o--> ObservadorDeResenas : avisa a
    ObservadorDeResenas <|.. CalculadoraDeMediaDePuntuacion
    ObservadorDeResenas <|.. AvisadorDeResenaBaja
```

Secuencia de una publicación:

```mermaid
sequenceDiagram
    participant Main
    participant Publicador as PublicadorDeResenas
    participant Calculadora as CalculadoraDeMedia
    participant Avisador as AvisadorDeResenaBaja
    Main->>Publicador: publicarResena(resena)
    Publicador->>Calculadora: alPublicarseUnaResena(resena)
    Publicador->>Avisador: alPublicarseUnaResena(resena)
```

Hay un **sujeto** (`PublicadorDeResenas`, que guarda la lista de suscritos) y varios **observadores** que implementan una interfaz común.

#### 4.2.5 Implementación en Java

> **Paso 20.** Crea el contrato que cumplen los observadores, `patrones/comportamiento/observer/ObservadorDeResenas.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

/** Observer: quien quiera enterarse de nuevas reseñas implementa este contrato. */
public interface ObservadorDeResenas {

    void alPublicarseUnaResena(Resena resena);
}
```

> **Paso 21.** Crea el sujeto, `patrones/comportamiento/observer/PublicadorDeResenas.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

import java.util.ArrayList;
import java.util.List;

/** Subject: guarda la lista de observadores y los avisa cuando se publica una reseña. */
public class PublicadorDeResenas {

    private final List<ObservadorDeResenas> listaDeObservadores = new ArrayList<>();

    public void suscribir(ObservadorDeResenas observadorNuevo) {
        listaDeObservadores.add(observadorNuevo);
    }

    public void cancelarSuscripcion(ObservadorDeResenas observadorABorrar) {
        listaDeObservadores.remove(observadorABorrar);
    }

    public void publicarResena(Resena resena) {
        for (ObservadorDeResenas observadorActual : listaDeObservadores) {
            observadorActual.alPublicarseUnaResena(resena);
        }
    }
}
```

> **Paso 22.** Crea el primer observador concreto, `patrones/comportamiento/observer/CalculadoraDeMediaDePuntuacion.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Observer concreto: recuerda las puntuaciones recibidas y muestra la media. */
public class CalculadoraDeMediaDePuntuacion implements ObservadorDeResenas {

    private final List<Integer> listaDePuntuacionesRecibidas = new ArrayList<>();

    @Override
    public void alPublicarseUnaResena(Resena resena) {
        listaDePuntuacionesRecibidas.add(resena.puntuacionSobreDiez());
        double mediaDePuntuacion = listaDePuntuacionesRecibidas.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
        System.out.println(String.format(Locale.ROOT, "[MEDIA] %s: %.1f sobre 10",
                resena.pelicula().titulo(), mediaDePuntuacion));
    }
}
```

> **Paso 23.** Crea el segundo observador concreto, `patrones/comportamiento/observer/AvisadorDeResenaBaja.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Resena;

/** Observer concreto: alerta cuando la puntuación es inferior al umbral. */
public class AvisadorDeResenaBaja implements ObservadorDeResenas {

    private static final int PUNTUACION_MINIMA_ACEPTABLE = 5;

    @Override
    public void alPublicarseUnaResena(Resena resena) {
        if (resena.puntuacionSobreDiez() < PUNTUACION_MINIMA_ACEPTABLE) {
            System.out.println("[ALERTA] " + resena.pelicula().titulo()
                    + ": reseña baja de " + resena.nombreDelCritico());
        }
    }
}
```

- El publicador solo conoce la **interfaz** `ObservadorDeResenas`, nunca las clases concretas: ese es el bajo acoplamiento.
- `suscribir` y `cancelarSuscripcion` permiten cambiar los interesados en tiempo de ejecución.
- Cada observador decide qué hacer con la reseña: la calculadora guarda las puntuaciones y calcula la media, y el avisador comprueba el umbral (constante `PUNTUACION_MINIMA_ACEPTABLE`).

#### 4.2.6 Ejemplo de uso y salida

> **Paso 24.** Crea `patrones/comportamiento/observer/Main.java` y ejecútalo. Observa que la película se crea con el Builder del Paso 8:

```java
package com.mycompany.hollywood.patrones.comportamiento.observer;

import com.mycompany.hollywood.model.Director;
import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.model.Resena;
import com.mycompany.hollywood.patrones.creacionales.builder.ConstructorDePelicula;

/** Publica reseñas y comprueba que los observadores suscritos reciben el aviso. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        Pelicula peliculaOrigen = new ConstructorDePelicula()
                .conTitulo("Origen")
                .conAnioDeEstreno(2010)
                .dirigidaPor(new Director("Christopher Nolan", "Reino Unido"))
                .construir();

        System.out.println("=== SIN PATRÓN: el gestor llama directamente a cada aviso ===");
        new GestorDeResenasSinObserver().publicarResena(
                new Resena(peliculaOrigen, "Ana", 3, "Demasiado confusa"));

        System.out.println();
        System.out.println("=== CON OBSERVER: los interesados se suscriben ===");
        PublicadorDeResenas publicadorDeResenas = new PublicadorDeResenas();
        ObservadorDeResenas calculadoraDeMedia = new CalculadoraDeMediaDePuntuacion();
        publicadorDeResenas.suscribir(calculadoraDeMedia);
        publicadorDeResenas.suscribir(new AvisadorDeResenaBaja());

        publicadorDeResenas.publicarResena(new Resena(peliculaOrigen, "Luis", 4, "Esperaba más"));
        publicadorDeResenas.publicarResena(new Resena(peliculaOrigen, "Marta", 9, "Una obra maestra"));

        System.out.println("--- se cancela la suscripción de la calculadora ---");
        publicadorDeResenas.cancelarSuscripcion(calculadoraDeMedia);
        publicadorDeResenas.publicarResena(new Resena(peliculaOrigen, "Pablo", 2, "No me gustó"));
    }
}
```

Salida por consola:

```text
=== SIN PATRÓN: el gestor llama directamente a cada aviso ===
[MEDIA] Origen: 3.0 sobre 10
[ALERTA] Origen: reseña baja de Ana

=== CON OBSERVER: los interesados se suscriben ===
[MEDIA] Origen: 4.0 sobre 10
[ALERTA] Origen: reseña baja de Luis
[MEDIA] Origen: 6.5 sobre 10
--- se cancela la suscripción de la calculadora ---
[ALERTA] Origen: reseña baja de Pablo
```

Tras cancelar la suscripción de la calculadora, la reseña de Pablo solo activa la alerta. El publicador no se ha modificado en ningún momento.

#### 4.2.7 Ventajas e inconvenientes

**Ventajas**

- Bajo acoplamiento: el sujeto no conoce a los observadores concretos.
- Se añaden o quitan observadores sin tocar el sujeto (principio abierto/cerrado).
- Las suscripciones pueden cambiar mientras el programa se ejecuta.

**Inconvenientes**

- El orden de aviso no suele estar garantizado ni ser importante, pero puede serlo si hay dependencias entre observadores.
- Si no se cancela una suscripción, el observador sigue recibiendo avisos (fugas de memoria en programas largos).
- Una cadena de avisos que provoca más cambios es difícil de seguir al depurar.

#### 4.2.8 Cuándo usarlo y cuándo no

**Cuándo sí:** eventos de interfaz gráfica (clics, cambios de campo), notificaciones, sistemas de suscripción, actualización de varias vistas cuando cambia un dato.

**Cuándo no:** si solo hay un interesado fijo y no va a cambiar, una llamada directa es más simple; tampoco conviene cuando el orden exacto de las acciones es crítico.

#### 4.2.9 Patrones relacionados

- **Mediator:** también reduce el acoplamiento, pero centraliza la comunicación entre muchos objetos; el Observer es de uno a muchos.
- **MVVM:** arquitecturas que usan internamente la idea del Observer entre vista y modelo.
- En Java, `java.util.Observer` está obsoleto desde Java 9; hoy se suele implementar con interfaces propias, como aquí, o con `PropertyChangeListener`.

### 4.3 Strategy

#### 4.3.1 Nombre y categoría

**Strategy** (estrategia). Patrón de **comportamiento**.

#### 4.3.2 Propósito

Definir una familia de algoritmos, encapsular cada uno en su propia clase y hacerlos **intercambiables**, de modo que el cliente pueda elegir cuál usar sin condicionales.

> **Vídeo de apoyo:** [Patrones de diseño Strategy](https://www.youtube.com/watch?v=2uzmsS63-kQ), del canal Luigi Code.

#### 4.3.3 Motivación (problema sin patrón)

El catálogo de Hollywood debe poder ordenarse por título, por año de estreno o por recaudación. La solución ingenua es un método con un `if/else` por cada criterio:

```java
private static List<Pelicula> ordenarSinEstrategia(List<Pelicula> listaDePeliculas, String criterio) {
    if (criterio.equals("titulo")) {
        return listaDePeliculas.stream().sorted(Comparator.comparing(Pelicula::titulo)).toList();
    } else if (criterio.equals("anio")) {
        return listaDePeliculas.stream().sorted(Comparator.comparingInt(Pelicula::anioDeEstreno)).toList();
    } else {
        throw new IllegalArgumentException("Criterio desconocido: " + criterio);
    }
}
```

Cada criterio nuevo obliga a **editar este método**, que crece sin parar; los criterios se identifican con textos que un error de escritura rompe, y no se pueden reutilizar fuera.

#### 4.3.4 Estructura

```mermaid
classDiagram
direction LR
    class EstrategiaDeOrdenacion {
        <<interface>>
        +ordenar(List~Pelicula~ listaDePeliculas) List~Pelicula~
    }
    class OrdenarPorTitulo
    class OrdenarPorAnioDeEstreno
    class OrdenarPorRecaudacion
    class OrganizadorDeCatalogo {
        -EstrategiaDeOrdenacion estrategiaActual
        +establecerEstrategia(EstrategiaDeOrdenacion estrategiaNueva)
        +organizar(List~Pelicula~ listaDePeliculas) List~Pelicula~
    }
    EstrategiaDeOrdenacion <|.. OrdenarPorTitulo
    EstrategiaDeOrdenacion <|.. OrdenarPorAnioDeEstreno
    EstrategiaDeOrdenacion <|.. OrdenarPorRecaudacion
    OrganizadorDeCatalogo o--> EstrategiaDeOrdenacion : usa
```

Tres papeles: la **estrategia** (interfaz), las **estrategias concretas** (cada algoritmo) y el **contexto** (`OrganizadorDeCatalogo`), que usa la estrategia que tenga asignada sin saber cuál es.

#### 4.3.5 Implementación en Java

> **Paso 25.** Crea la interfaz común, `patrones/comportamiento/strategy/EstrategiaDeOrdenacion.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Strategy: contrato común de todos los criterios de ordenación. */
public interface EstrategiaDeOrdenacion {

    /** Devuelve una lista nueva ordenada; no modifica la original. */
    List<Pelicula> ordenar(List<Pelicula> listaDePeliculas);
}
```

> **Paso 26.** Crea la primera estrategia concreta, `patrones/comportamiento/strategy/OrdenarPorTitulo.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.Comparator;
import java.util.List;

/** Estrategia concreta: orden alfabético por título. */
public class OrdenarPorTitulo implements EstrategiaDeOrdenacion {

    @Override
    public List<Pelicula> ordenar(List<Pelicula> listaDePeliculas) {
        return listaDePeliculas.stream()
                .sorted(Comparator.comparing(Pelicula::titulo))
                .toList();
    }
}
```

> **Paso 27.** Crea `patrones/comportamiento/strategy/OrdenarPorAnioDeEstreno.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.Comparator;
import java.util.List;

/** Estrategia concreta: de la más antigua a la más reciente. */
public class OrdenarPorAnioDeEstreno implements EstrategiaDeOrdenacion {

    @Override
    public List<Pelicula> ordenar(List<Pelicula> listaDePeliculas) {
        return listaDePeliculas.stream()
                .sorted(Comparator.comparingInt(Pelicula::anioDeEstreno))
                .toList();
    }
}
```

> **Paso 28.** Crea `patrones/comportamiento/strategy/OrdenarPorRecaudacion.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.Comparator;
import java.util.List;

/** Estrategia concreta: de mayor a menor recaudación. */
public class OrdenarPorRecaudacion implements EstrategiaDeOrdenacion {

    @Override
    public List<Pelicula> ordenar(List<Pelicula> listaDePeliculas) {
        return listaDePeliculas.stream()
                .sorted(Comparator.comparingLong(Pelicula::recaudacionEnDolares).reversed())
                .toList();
    }
}
```

> **Paso 29.** Crea el contexto, `patrones/comportamiento/strategy/OrganizadorDeCatalogo.java`:

```java
package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;

import java.util.List;

/** Contexto: usa la estrategia que tenga asignada sin saber cuál es. */
public class OrganizadorDeCatalogo {

    private EstrategiaDeOrdenacion estrategiaActual;

    public OrganizadorDeCatalogo(EstrategiaDeOrdenacion estrategiaInicial) {
        this.estrategiaActual = estrategiaInicial;
    }

    /** Permite cambiar el criterio en tiempo de ejecución. */
    public void establecerEstrategia(EstrategiaDeOrdenacion estrategiaNueva) {
        this.estrategiaActual = estrategiaNueva;
    }

    public List<Pelicula> organizar(List<Pelicula> listaDePeliculas) {
        return estrategiaActual.ordenar(listaDePeliculas);
    }
}
```

- Cada estrategia es una clase pequeña con un único criterio.
- `OrganizadorDeCatalogo` delega en `estrategiaActual.ordenar(...)`; no contiene ningún `if`.
- `establecerEstrategia` permite cambiar de criterio mientras el programa se ejecuta.

#### 4.3.6 Ejemplo de uso y salida

> **Paso 30.** Crea `patrones/comportamiento/strategy/Main.java` y ejecútalo. Toma las películas del catálogo Singleton del Paso 6:

```java
package com.mycompany.hollywood.patrones.comportamiento.strategy;

import com.mycompany.hollywood.model.Pelicula;
import com.mycompany.hollywood.patrones.creacionales.singleton.CatalogoDePeliculas;

import java.util.Comparator;
import java.util.List;

/** Ordena el catálogo con if/else y después con estrategias intercambiables. */
public class Main {

    public static void main(String[] argumentosDeLaLinea) {
        List<Pelicula> listaDePeliculas = CatalogoDePeliculas.obtenerInstancia().obtenerPeliculas();

        System.out.println("=== SIN PATRÓN: un método con if/else por criterio ===");
        mostrar(ordenarSinEstrategia(listaDePeliculas, "titulo"));

        System.out.println();
        System.out.println("=== CON STRATEGY ===");
        OrganizadorDeCatalogo organizadorDeCatalogo = new OrganizadorDeCatalogo(new OrdenarPorTitulo());
        System.out.println("-- por título");
        mostrar(organizadorDeCatalogo.organizar(listaDePeliculas));

        organizadorDeCatalogo.establecerEstrategia(new OrdenarPorAnioDeEstreno());
        System.out.println("-- por año de estreno");
        mostrar(organizadorDeCatalogo.organizar(listaDePeliculas));

        organizadorDeCatalogo.establecerEstrategia(new OrdenarPorRecaudacion());
        System.out.println("-- por recaudación (mayor primero)");
        mostrar(organizadorDeCatalogo.organizar(listaDePeliculas));
    }

    /** Problema: cada criterio nuevo obliga a editar este método. */
    private static List<Pelicula> ordenarSinEstrategia(List<Pelicula> listaDePeliculas, String criterio) {
        if (criterio.equals("titulo")) {
            return listaDePeliculas.stream().sorted(Comparator.comparing(Pelicula::titulo)).toList();
        } else if (criterio.equals("anio")) {
            return listaDePeliculas.stream().sorted(Comparator.comparingInt(Pelicula::anioDeEstreno)).toList();
        } else {
            throw new IllegalArgumentException("Criterio desconocido: " + criterio);
        }
    }

    private static void mostrar(List<Pelicula> listaDePeliculas) {
        for (Pelicula peliculaActual : listaDePeliculas) {
            System.out.println("  " + peliculaActual.titulo() + " (" + peliculaActual.anioDeEstreno() + ")"
                    + " | " + peliculaActual.recaudacionEnDolares() + " $");
        }
    }
}
```

Salida por consola:

```text
  [CatalogoDePeliculas] Catálogo creado con 3 películas
=== SIN PATRÓN: un método con if/else por criterio ===
  Interstellar (2014) | 773000000 $
  Memento (2000) | 40000000 $
  Origen (2010) | 836000000 $

=== CON STRATEGY ===
-- por título
  Interstellar (2014) | 773000000 $
  Memento (2000) | 40000000 $
  Origen (2010) | 836000000 $
-- por año de estreno
  Memento (2000) | 40000000 $
  Origen (2010) | 836000000 $
  Interstellar (2014) | 773000000 $
-- por recaudación (mayor primero)
  Origen (2010) | 836000000 $
  Interstellar (2014) | 773000000 $
  Memento (2000) | 40000000 $
```

Para ordenar por otro criterio (por ejemplo, duración) basta crear una clase nueva que implemente `EstrategiaDeOrdenacion`; el organizador y el resto de estrategias no se modifican.

#### 4.3.7 Ventajas e inconvenientes

**Ventajas**

- Elimina los condicionales largos (`if/else` o `switch`).
- Añadir un criterio nuevo no modifica el código existente (principio abierto/cerrado).
- La estrategia se cambia en tiempo de ejecución.
- Cada algoritmo queda aislado en su propia clase.

**Inconvenientes**

- Aumenta el número de clases.
- El cliente debe conocer las estrategias disponibles para elegir una.

#### 4.3.8 Cuándo usarlo y cuándo no

**Cuándo sí:** cuando hay varias formas de hacer lo mismo y se quiere elegir en ejecución: ordenaciones, cálculo de descuentos, validaciones, formas de pago, algoritmos de compresión. En Java, la interfaz `Comparator` es exactamente una estrategia.

**Cuándo no:** si solo hay dos variantes que nunca van a cambiar, un simple `if` es más claro; y si los algoritmos cambian de forma continua según el estado del objeto, encaja mejor el patrón State.

#### 4.3.9 Patrones relacionados

- **State:** tiene la misma estructura, pero las clases representan _estados_ que el propio objeto cambia; en Strategy, las clases son algoritmos que elige el cliente.
- **Decorator:** cambia el comportamiento _por fuera_ (envolviendo); Strategy lo cambia _por dentro_ (sustituyendo el algoritmo).
- **Command:** convierte una acción en un objeto; Strategy encapsula _cómo_ se hace una tarea.
- **Template Method:** variante basada en herencia en lugar de composición.

---

## 5. Conclusión

Los patrones de diseño no son piezas aisladas ni siempre se utilizan de la misma forma. Ya vemos que en este proyecto las modificamos y las llegamos a trabajar juntas.

- El **Singleton** (`CatalogoDePeliculas`) es la fuente única de películas, y de él beben el **Adapter** y el **Strategy**.
- El **Adapter** convierte un supuesto CSV externo en un `ProveedorDePeliculas`, y el **Decorator** envuelve a ese adaptador para añadirle registro y caché sin modificarlo.
- El **Builder** crea la película que usa el **Observer**, cuyo publicador avisa a sus suscriptores: la calculadora de media, al avisador de reseñas bajas y a quien se suscriba después.
- El **Strategy** ordena el catálogo con el criterio que elija el cliente.

Lo que más me ha ayudado a entenderlos es compararlos con la versión «sin patrón» de cada ejemplo: en todos los casos el problema era el mismo, código que hay que editar cada vez que algo cambia. Los seis patrones apuntan al principio abierto/cerrado, que es añadir sin tocar lo que ya funciona. También me ha servido distinguir los parecidos: el Adapter cambia la interfaz y el Decorator la mantiene, y el Decorator cambia el objeto por fuera mientras que el Strategy cambia el algoritmo por dentro.

También he aprendido que los patronwa pueden tener costes: más clases y más piezas que seguir. Por eso hay que usarlos cuando el problema aparece, no por inercia.

---

## 6. Declaración de uso de IA

Ahora mismo estoy en una etapa de transición de Gemini a Claude. Su papel ha sido el de apoyo y de profesor: me explicó los patrones desde cero y escribió buena parte del código y de los apartados técnicos. Declaro con claridad que **el código de los seis patrones y los apartados 2 a 4 los redactó Claude**, y que mi trabajo ha sido decidir qué y cómo se hacía, revisarlo, aprenderlo, estudiarlo y prepararme para explicarlo y modificarlo en la defensa.

| Parte                                      | Ayuda de IA                                                                                                                                 | Autoría humana                                                                                                                      |
| :----------------------------------------- | :------------------------------------------------------------------------------------------------------------------------------------------ | :---------------------------------------------------------------------------------------------------------------------------------- |
| Planificación y selección de patrones      | Corrigió y propuso estructura del proyecto, `pom.xml` y metodología                                                                         | Elegí el dominio, los seis patrones y las normas de trabajo y la posibilidad de trabajar en MVVM                                    |
| Dominio (`Director`, `Pelicula`, `Resena`) | Propuso trabajar con tres `record` en memoria y sin Lombok                                                                                  | Dicté el modelo, le puse el ejemplo en el que me inspiraba y revisé el resultado                                                    |
| Introducción (1.1 a 1.7)                   | Explicó los conceptos con analogías, revisó mi texto y corrigió matices                                                                     | Redacté 1.1 a 1.7 con mis palabras tas lecturas                                                                                     |
| Patrones (apartados 2 a 4)                 | Escribió el código de los seis patrones, los diagramas Mermaid y los textos de cada apartado; compiló y ejecutó los ejemplos                | Decidí el modo de trabajo, la estrucura del documento y cómo querer los diagramas, luego revisé resultado                           |
| Comparación con fuentes                    | Contrastó cada patrón con Refactoring Guru y señaló las diferencias con nuestras versiones                                                  | Comparé nuestras versiones con las fuentes y elegí los vídeos de apoyo, y mandé revisar discrepancias de contenido de entre fuentes |
| Estudio y defensa                          | Dio las lecciones, generó el resumen de conceptos, posibles preguntas de defensa y un test de repaso; revisó mis modificaciones de práctica | Estudié, hice los ejercicios de modificación de código en directo y preparé la defensa                                              |
| Conclusión (5) y declaración (6)           | Revisó que todo fuera correcto y no hubiera fallos                                                                                          | Redactados a mano                                                                                                                   |

El proyecto no usa librerías ni pruebas automáticas: los ejemplos se comprueban ejecutando cada `Main`.

Se puede consultar el fichero CLAUDE.md.

---

## 7. Referencias

- Web Refactoring Guru. [Patrones de diseño](https://refactoring.guru/es/design-patterns).
- Programando en JAVA,canal de YouTube: [Vídeos sobre Singleton, Builder y Observer](https://www.youtube.com/@programando_en_java).
- Luigi Code, canal de YouTube: [Vídeos sobre Adapter, Decorator y Strategy](https://www.youtube.com/@luigicode1480).
