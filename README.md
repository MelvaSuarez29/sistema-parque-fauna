<div align="center">
  <h1 style="border-bottom: none; margin-bottom: 0;">Escuela Politécnica Nacional - EPN</h1>
  <h2 style="border-bottom: none; margin-top: 0; margin-bottom: 0;">Escuela de Formación de Tecnólogos - ESFOT</h2>
  <h3 style="margin-top: 10px;">Sistema de gestión de un parque de fauna</h3>
</div>

> **Estudiante:** Melva Patricia Suarez C.  
> **Asignatura:** Programación Orientada a Objetos  
> **Lenguaje:** Java (JDK 21 o superior · probado en JDK 21)

---

## Tabla de contenido

1. [Descripción](#1-descripción)
2. [Objetivos](#2-objetivos)
3. [Estructura del proyecto](#3-estructura-del-proyecto)
4. [Diagrama UML](#4-diagrama-uml)
5. [Diseño del modelo](#5-diseño-del-modelo)
6. [Matriz de capacidades](#6-matriz-de-capacidades)
7. [Reglas de negocio](#7-reglas-de-negocio)
8. [Compilación](#8-compilación)
9. [Ejecución](#9-ejecución)
10. [Menú interactivo](#10-menú-interactivo)
11. [Pruebas de funcionamiento](#11-pruebas-de-funcionamiento)
12. [Preguntas de análisis](#12-preguntas-de-análisis)
13. [Aportes de cada integrante](#13-aportes-de-cada-integrante)
14. [Conclusiones](#14-conclusiones)

---

## 1. Descripción

**ParqueFauna** es una aplicación de consola desarrollada en Java que permite a un parque de fauna **registrar, consultar, clasificar y administrar** sus animales, controlar su **energía y alimentación**, ejecutar **actividades** (volar, nadar, caminar, trepar, correr y bucear) y generar **estadísticas** actualizadas.

El proyecto amplía el trabajo realizado en clase y aplica los siguientes conceptos de la Programación Orientada a Objetos:

- Clases y objetos, encapsulamiento y constructores.
- Sobrecarga y sobrescritura de métodos.
- Herencia simple y multinivel.
- Clases abstractas y retorno covariante.
- Interfaces múltiples.
- Polimorfismo, casting explícito e `instanceof`.
- Colecciones `ArrayList` y `HashMap`.
- Organización en paquetes.

> No utiliza interfaz gráfica, base de datos ni bibliotecas externas.

## 2. Objetivos

**General:** ampliar el proyecto de clase para construir un sistema de gestión de fauna aplicando los pilares de la POO.

**Específicos:**

- Modelar una jerarquía de animales con herencia multinivel (`Animal` → clase intermedia → clase concreta).
- Representar las capacidades de cada especie mediante seis interfaces.
- Administrar los animales con colecciones que se mantienen sincronizadas.
- Implementar un menú interactivo con validaciones y reglas de negocio.
- Documentar el diseño (UML), las pruebas y las respuestas de análisis.
## 📁 Estructura del repositorio
```
parqueFauna/
├── README.md
├── .gitignore
├── diagramas/
│   └── Diagrama_parque_fauna.png
├── documentacion/
│   ├── matriz_capacidades.csv
│   └── pruebas.md
└── src/
    ├── app/
    │   └── Main.java
    ├── contratos/                  # 6 interfaces (capacidades)
    │   ├── Buceador.java
    │   ├── Caminante.java
    │   ├── Corredor.java
    │   ├── Nadador.java
    │   ├── Trepador.java
    │   └── Volador.java
    ├── modelo/                     # 6 abstractas + 27 concretas
    │   ├── Animal.java             # abstracta (base)
    │   ├── Mamifero.java           # abstracta
    │   ├── Ave.java                # abstracta
    │   ├── Reptil.java             # abstracta
    │   ├── Pez.java                # abstracta
    │   ├── Invertebrado.java       # abstracta
    │   ├── Aguila.java
    │   ├── Avestruz.java
    │   ├── Buho.java
    │   ├── Caballo.java
    │   ├── Cisne.java
    │   ├── Cocodrilo.java
    │   ├── Delfin.java
    │   ├── Elefante.java
    │   ├── Flamenco.java
    │   ├── Foca.java
    │   ├── Ganso.java
    │   ├── Guepardo.java
    │   ├── Hipopotamo.java
    │   ├── Jaguar.java
    │   ├── Koala.java
    │   ├── Lobo.java
    │   ├── Mono.java
    │   ├── Murcielago.java
    │   ├── Nutria.java
    │   ├── Orca.java
    │   ├── Pato.java
    │   ├── Pelicano.java
    │   ├── Perro.java
    │   ├── Pinguino.java
    │   ├── Pulpo.java
    │   ├── Tiburon.java
    │   └── TortugaTerrestre.java
    └── servicios/
        └── ParqueFauna.java

```

### Resumen de componentes

| Paquete | Contenido | Cantidad |
|---|---|---|
| `app` | Punto de entrada (`Main`) con el menú interactivo | 1 clase |
| `contratos` | Interfaces de capacidades | 6 interfaces |
| `modelo` | `Animal`, clases abstractas intermedias y clases concretas | 1 + 5 abstractas + 27 concretas |
| `servicios` | Lógica de administración del parque (`ParqueFauna`) | 1 clase |

## 4. Diagrama UML

> El diagrama incluye clases abstractas, clases concretas, interfaces y sus relaciones (herencia, implementación y asociación con `ParqueFauna`).  
> También se incluye la versión en imagen:
> [Diagrama UML del parque de fauna](diagramas/Diagrama_parque_fauna.png)

**Leyenda:**   
<|--` herencia (`extends`) · `..|>` implementación (`implements`) · `o--` agregación · `-->` uso · `*` método abstracto · `-` privado · `+` público.

```mermaid
classDiagram
    direction TB

    %% ===== INTERFACES (contratos) =====
    class Volador {
        <<interface>>
        +volar() void
    }
    class Nadador {
        <<interface>>
        +nadar() void
    }
    class Caminante {
        <<interface>>
        +caminar() void
    }
    class Trepador {
        <<interface>>
        +trepar() void
    }
    class Corredor {
        <<interface>>
        +correr() void
    }
    class Buceador {
        <<interface>>
        +bucear() void
    }

    %% ===== CLASE BASE =====
    class Animal {
        <<abstract>>
        -int id
        -String nombre
        -int edad
        -double peso
        -int energia
        -String habitat
        -int cantidadAlimentos
        +Animal(int id, String nombre, int edad, double peso, int energia, String habitat)
        +getId() int
        +setId(int id) void
        +getNombre() String
        +setNombre(String nombre) void
        +getEdad() int
        +setEdad(int edad) void
        +getPeso() double
        +setPeso(double peso) void
        +getEnergia() int
        +setEnergia(int energia) void
        +getHabitat() String
        +setHabitat(String habitat) void
        +getCantidadAlimentos() int
        +emitirSonido() void*
        +obtenerTipoAnimal() String*
        +copia() Animal*
        +mostrarInformacion() void
        +descansar() void
        +descansar(int minutos) void
        +alimentar() void
        +alimentar(int cantidad) void
    }

    %% ===== CLASES ABSTRACTAS INTERMEDIAS =====
    class Mamifero {
        <<abstract>>
        -String tipoPelaje
        +getTipoPelaje() String
        +setTipoPelaje(String tipoPelaje) void
    }
    class Ave {
        <<abstract>>
        -double envergaduraAlas
        +getEnvergaduraAlas() double
        +setEnvergaduraAlas(double envergaduraAlas) void
    }
    class Reptil {
        <<abstract>>
        -double temperaturaCorporal
        +getTemperaturaCorporal() double
        +setTemperaturaCorporal(double temperaturaCorporal) void
    }
    class Pez {
        <<abstract>>
        -String tipoAgua
        +getTipoAgua() String
        +setTipoAgua(String tipoAgua) void
    }
    class Invertebrado {
        <<abstract>>
        -int numeroBrazos
        +getNumeroBrazos() int
        +setNumeroBrazos(int numeroBrazos) void
    }

    %% ===== CLASES CONCRETAS =====
    class Pato {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Pato
        +volar() void
        +nadar() void
        +caminar() void
    }
    class Aguila {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Aguila
        +volar() void
        +caminar() void
    }
    class Pinguino {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Pinguino
        +nadar() void
        +caminar() void
        +bucear() void
    }
    class Ganso {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Ganso
        +volar() void
        +nadar() void
        +caminar() void
    }
    class Cisne {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Cisne
        +volar() void
        +nadar() void
        +caminar() void
    }
    class Avestruz {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Avestruz
        +caminar() void
        +correr() void
    }
    class Flamenco {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Flamenco
        +volar() void
        +caminar() void
    }
    class Pelicano {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Pelicano
        +volar() void
        +nadar() void
        +caminar() void
    }
    class Buho {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Buho
        +volar() void
        +caminar() void
    }
    class Delfin {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Delfin
        +nadar() void
        +bucear() void
    }
    class Foca {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Foca
        +nadar() void
        +caminar() void
        +bucear() void
    }
    class Elefante {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Elefante
        +nadar() void
        +caminar() void
    }
    class Murcielago {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Murcielago
        +volar() void
    }
    class Hipopotamo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Hipopotamo
        +nadar() void
        +caminar() void
    }
    class Perro {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Perro
        +nadar() void
        +caminar() void
        +correr() void
    }
    class Orca {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Orca
        +nadar() void
        +bucear() void
    }
    class Caballo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Caballo
        +caminar() void
        +correr() void
    }
    class Lobo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Lobo
        +nadar() void
        +caminar() void
        +correr() void
    }
    class Mono {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Mono
        +caminar() void
        +trepar() void
    }
    class Jaguar {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Jaguar
        +nadar() void
        +caminar() void
        +trepar() void
        +correr() void
    }
    class Guepardo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Guepardo
        +caminar() void
        +correr() void
    }
    class Koala {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Koala
        +caminar() void
        +trepar() void
    }
    class Nutria {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Nutria
        +nadar() void
        +caminar() void
        +bucear() void
    }
    class TortugaTerrestre {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() TortugaTerrestre
        +caminar() void
    }
    class Cocodrilo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Cocodrilo
        +nadar() void
        +caminar() void
    }
    class Tiburon {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Tiburon
        +nadar() void
    }
    class Pulpo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Pulpo
        +nadar() void
        +bucear() void
    }

    %% ===== SERVICIO Y PUNTO DE ENTRADA =====
    class ParqueFauna {
        -ArrayList~Animal~ animales
        -HashMap~Integer,Animal~ animalesPorId
        -ArrayList~Volador~ voladores
        -ArrayList~Nadador~ nadadores
        -ArrayList~Caminante~ caminantes
        -ArrayList~Trepador~ trepadores
        -ArrayList~Corredor~ corredores
        -ArrayList~Buceador~ buceadores
        +registrarAnimal(Animal animal) boolean
        +eliminarAnimal(int id) boolean
        +buscarPorId(int id) Animal
        +buscarPorNombre(String nombre) ArrayList~Animal~
        +duplicarAnimal(int id) Animal
        +clasificarPorCapacidad(Animal animal) void
        +ejecutarActividad(int id, String actividad) void
        +mostrarEstadisticas() void
    }
    class Main {
        +main(String[] args) void$
        -mostrarMenu() void$
    }

    %% ===== HERENCIA =====
    Animal <|-- Mamifero
    Animal <|-- Ave
    Animal <|-- Reptil
    Animal <|-- Pez
    Animal <|-- Invertebrado
    Ave <|-- Pato
    Ave <|-- Aguila
    Ave <|-- Pinguino
    Ave <|-- Ganso
    Ave <|-- Cisne
    Ave <|-- Avestruz
    Ave <|-- Flamenco
    Ave <|-- Pelicano
    Ave <|-- Buho
    Mamifero <|-- Delfin
    Mamifero <|-- Foca
    Mamifero <|-- Elefante
    Mamifero <|-- Murcielago
    Mamifero <|-- Hipopotamo
    Mamifero <|-- Perro
    Mamifero <|-- Orca
    Mamifero <|-- Caballo
    Mamifero <|-- Lobo
    Mamifero <|-- Mono
    Mamifero <|-- Jaguar
    Mamifero <|-- Guepardo
    Mamifero <|-- Koala
    Mamifero <|-- Nutria
    Reptil <|-- TortugaTerrestre
    Reptil <|-- Cocodrilo
    Pez <|-- Tiburon
    Invertebrado <|-- Pulpo

    %% ===== IMPLEMENTACION DE INTERFACES =====
    Pato ..|> Volador
    Pato ..|> Nadador
    Pato ..|> Caminante
    Aguila ..|> Volador
    Aguila ..|> Caminante
    Pinguino ..|> Nadador
    Pinguino ..|> Caminante
    Pinguino ..|> Buceador
    Ganso ..|> Volador
    Ganso ..|> Nadador
    Ganso ..|> Caminante
    Cisne ..|> Volador
    Cisne ..|> Nadador
    Cisne ..|> Caminante
    Avestruz ..|> Caminante
    Avestruz ..|> Corredor
    Flamenco ..|> Volador
    Flamenco ..|> Caminante
    Pelicano ..|> Volador
    Pelicano ..|> Nadador
    Pelicano ..|> Caminante
    Buho ..|> Volador
    Buho ..|> Caminante
    Delfin ..|> Nadador
    Delfin ..|> Buceador
    Foca ..|> Nadador
    Foca ..|> Caminante
    Foca ..|> Buceador
    Elefante ..|> Nadador
    Elefante ..|> Caminante
    Murcielago ..|> Volador
    Hipopotamo ..|> Nadador
    Hipopotamo ..|> Caminante
    Perro ..|> Nadador
    Perro ..|> Caminante
    Perro ..|> Corredor
    Orca ..|> Nadador
    Orca ..|> Buceador
    Caballo ..|> Caminante
    Caballo ..|> Corredor
    Lobo ..|> Nadador
    Lobo ..|> Caminante
    Lobo ..|> Corredor
    Mono ..|> Caminante
    Mono ..|> Trepador
    Jaguar ..|> Nadador
    Jaguar ..|> Caminante
    Jaguar ..|> Trepador
    Jaguar ..|> Corredor
    Guepardo ..|> Caminante
    Guepardo ..|> Corredor
    Koala ..|> Caminante
    Koala ..|> Trepador
    Nutria ..|> Nadador
    Nutria ..|> Caminante
    Nutria ..|> Buceador
    TortugaTerrestre ..|> Caminante
    Cocodrilo ..|> Nadador
    Cocodrilo ..|> Caminante
    Tiburon ..|> Nadador
    Pulpo ..|> Nadador
    Pulpo ..|> Buceador

    %% ===== ASOCIACIONES =====
    Main --> ParqueFauna : usa
    ParqueFauna o-- Animal : animales / animalesPorId
    ParqueFauna o-- Volador
    ParqueFauna o-- Nadador
    ParqueFauna o-- Caminante
    ParqueFauna o-- Trepador
    ParqueFauna o-- Corredor
    ParqueFauna o-- Buceador
```

## 5. Diseño del modelo

### 5.1 Clase base `Animal` (abstracta)

Todos los atributos son **privados** y se acceden mediante getters y setters con validaciones.

| Atributo | Tipo | Validación |
|---|---|---|
| `id` | `int` | Positivo y único en el parque |
| `nombre` | `String` | No vacío |
| `edad` | `int` | No negativa |
| `peso` | `double` | Mayor que cero |
| `energia` | `int` | Entre 0 y 100 |
| `habitat` | `String` | Hábitat asignado |
| `cantidadAlimentos` | `int` | No negativa |

**Métodos abstractos** (cada clase concreta los implementa):

```java
public abstract void emitirSonido();
public abstract String obtenerTipoAnimal();
public abstract Animal copia();
```

**Métodos concretos** (con sobrecarga en `descansar` y `alimentar`):

```java
public void mostrarInformacion();
public void descansar();
public void descansar(int minutos);
public void alimentar();
public void alimentar(int cantidad);
```

### 5.2 Herencia multinivel

Las clases abstractas intermedias definen un atributo propio y usan `super()` en sus constructores.

| Clase abstracta | Atributo propio | Animales |
|---|---|---|
| `Mamifero` | `tipoPelaje` | Delfín, Foca, Elefante, Murciélago, Hipopótamo, Perro, Orca, Lobo, Caballo, Mono, Jaguar, Guepardo, Koala, Nutria |
| `Ave` | `envergaduraAlas` | Pato, Águila, Pingüino, Ganso, Cisne, Avestruz, Flamenco, Pelícano, Búho |
| `Reptil` | `temperaturaCorporal` | Tortuga terrestre, Cocodrilo |
| `Pez` | `tipoAgua` | Tiburón |
| `Invertebrado` | _atributo propio_ | Pulpo |

```text
Animal (abstracta)
 ├── Mamifero (abstracta) ── Delfín, Foca, Elefante, Murciélago, Hipopótamo, Perro, Orca,
 │                           Lobo, Caballo, Mono, Jaguar, Guepardo, Koala, Nutria
 ├── Ave (abstracta) ─────── Pato, Águila, Pingüino, Ganso, Cisne, Avestruz, Flamenco,
 │                           Pelícano, Búho
 ├── Reptil (abstracta) ──── Tortuga terrestre, Cocodrilo
 ├── Pez (abstracta) ─────── Tiburón
 └── Invertebrado (abstracta) ── Pulpo
```

### 5.3 Interfaces (capacidades)

```java
public interface Volador   { void volar();   }
public interface Nadador   { void nadar();   }
public interface Caminante { void caminar(); }
public interface Trepador  { void trepar();  }
public interface Corredor  { void correr();  }
public interface Buceador  { void bucear();  }
```

Cada animal implementa **únicamente** las interfaces de sus capacidades habituales; no existen métodos vacíos para capacidades inexistentes.

### 5.4 Animales implementados (27 clases concretas)

| N.º | Animal | Origen |
|---|---|---|
| 1 | Pato | Fase 1 |
| 2 | Águila | Fase 1 |
| 3 | Pingüino | Fase 1 |
| 4 | Tortuga terrestre | Fase 1 |
| 5 | Delfín | Fase 1 |
| 6 | Ganso | Fase 1 |
| 7 | Cisne | Fase 1 |
| 8 | Foca | Fase 1 |
| 9 | Elefante | Fase 1 |
| 10 | Murciélago | Fase 1 |
| 11 | Avestruz | Fase 1 |
| 12 | Tiburón | Fase 1 |
| 13 | Cocodrilo | Fase 1 |
| 14 | Hipopótamo | Fase 1 |
| 15 | Flamenco | Fase 1 |
| 16 | Perro | Fase 1 |
| 17 | Orca | Fase 1 |
| 18 | Pelícano | Fase 1 |
| 19 | Búho | Libre elección |
| 20 | Caballo | Libre elección |
| 21 | Lobo | Libre elección |
| 22 | Mono | Fase 4 |
| 23 | Jaguar | Fase 4 |
| 24 | Guepardo | Fase 4 |
| 25 | Koala | Fase 4 |
| 26 | Nutria | Fase 4 |
| 27 | Pulpo | Fase 4 |

## 6. Matriz de capacidades

> La matriz también se conserva en [documentacion/matriz_capacidades.csv](documentacion/matriz_capacidades.csv).  
> ✔ = capacidad habitual de la especie (implementa la interfaz) · · = no la tiene (no implementa la interfaz).

| N.º | Animal | Clase | Volar | Nadar | Caminar | Trepar | Correr | Bucear | Total |
|:--:|---|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| 1 | Pato | Ave | ✔ | ✔ | ✔ | · | · | · | 3 |
| 2 | Águila | Ave | ✔ | · | ✔ | · | · | · | 2 |
| 3 | Pingüino | Ave | · | ✔ | ✔ | · | · | ✔ | 3 |
| 4 | Ganso | Ave | ✔ | ✔ | ✔ | · | · | · | 3 |
| 5 | Cisne | Ave | ✔ | ✔ | ✔ | · | · | · | 3 |
| 6 | Avestruz | Ave | · | · | ✔ | · | ✔ | · | 2 |
| 7 | Flamenco | Ave | ✔ | · | ✔ | · | · | · | 2 |
| 8 | Pelícano | Ave | ✔ | ✔ | ✔ | · | · | · | 3 |
| 9 | Loro | Ave | ✔ | · | ✔ | · | · | · | 2 |
| 10 | Delfín | Mamifero | · | ✔ | · | · | · | ✔ | 2 |
| 11 | Foca | Mamifero | · | ✔ | ✔ | · | · | ✔ | 3 |
| 12 | Elefante | Mamifero | · | ✔ | ✔ | · | · | · | 2 |
| 13 | Murciélago | Mamifero | ✔ | · | · | · | · | · | 1 |
| 14 | Hipopótamo | Mamifero | · | ✔ | ✔ | · | · | · | 2 |
| 15 | Perro | Mamifero | · | ✔ | ✔ | · | ✔ | · | 3 |
| 16 | Orca | Mamifero | · | ✔ | · | · | · | ✔ | 2 |
| 17 | Lobo | Mamifero | · | ✔ | ✔ | · | ✔ | · | 3 |
| 18 | Mono | Mamifero | · | · | ✔ | ✔ | · | · | 2 |
| 19 | Jaguar | Mamifero | · | ✔ | ✔ | ✔ | ✔ | · | 4 |
| 20 | Guepardo | Mamifero | · | · | ✔ | · | ✔ | · | 2 |
| 21 | Koala | Mamifero | · | · | ✔ | ✔ | · | · | 2 |
| 22 | Nutria | Mamifero | · | ✔ | ✔ | · | · | ✔ | 3 |
| 23 | Tortuga terrestre | Reptil | · | · | ✔ | · | · | · | 1 |
| 24 | Cocodrilo | Reptil | · | ✔ | ✔ | · | · | · | 2 |
| 25 | Lagarto | Reptil | · | · | ✔ | ✔ | · | · | 2 |
| 26 | Tiburón | Pez | · | ✔ | · | · | · | · | 1 |
| 27 | Pulpo | Invertebrado | · | ✔ | · | · | · | ✔ | 2 |
| | **Total** | | **8** | **17** | **22** | **4** | **5** | **6** | **62** |



## 7. Reglas de negocio

### 7.1 Efecto de las actividades sobre la energía

| Actividad | Efecto sobre la energía |
|---|---|
| Alimentar sin parámetros | +20 |
| Alimentar con cantidad | +5 por unidad |
| Descansar sin parámetros | +10 |
| Descansar con minutos | +1 por minuto |
| Volar | −15 |
| Nadar | −10 |
| Caminar | −5 |
| Trepar | −12 |
| Correr | −20 |
| Bucear | −18 |

- La energía siempre se limita al rango **0–100**.
- Si la energía es **insuficiente**, la actividad se rechaza.
- Cada llamada válida a `alimentar` incrementa en uno el contador `cantidadAlimentos`.
- Los valores son de **simulación**, no biológicos.

### 7.2 Colecciones del servicio `ParqueFauna`

```java
ArrayList<Animal> animales = new ArrayList<>();
HashMap<Integer, Animal> animalesPorId = new HashMap<>();
ArrayList<Volador> voladores = new ArrayList<>();
ArrayList<Nadador> nadadores = new ArrayList<>();
ArrayList<Caminante> caminantes = new ArrayList<>();
ArrayList<Trepador> trepadores = new ArrayList<>();
ArrayList<Corredor> corredores = new ArrayList<>();
ArrayList<Buceador> buceadores = new ArrayList<>();
```

- Los animales se **clasifican automáticamente** con `instanceof` y casting explícito al registrarlos.
- Las colecciones se mantienen actualizadas al **registrar, eliminar o duplicar**.
- **No se permiten IDs repetidos.**

### 7.3 Duplicación con retorno covariante

Cada clase concreta sobrescribe `copia()` retornando su propio tipo:

```java
@Override
public Pato copia() {
    // Crea y retorna una copia independiente del objeto
}
```

- La copia conserva los atributos y el tipo concreto.
- Recibe un **nuevo ID** antes de registrarse.
- Modificar la copia **no altera** el original.

## 8. Compilación

**Requisitos:** JDK 17 o superior (compatible con versiones anteriores desde JDK 8).

Verificar la instalación:

```bash
java -version
javac -version
```

Desde la carpeta raíz del proyecto (`parqueFauna/`):

**Linux / macOS**

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

**Windows (PowerShell)**

```powershell
mkdir out -Force
javac -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
```

**Windows (CMD)**

```cmd
mkdir out
dir /s /B src\*.java > fuentes.txt
javac -d out @fuentes.txt
```

## 9. Ejecución

```bash
java -cp out app.Main
```

**Desde IntelliJ IDEA:** 
abrir el proyecto, ubicar `src/app/Main.java` y ejecutar con ▶ _Run 'Main.main()'

## 11. Pruebas de funcionamiento

El detalle completo (entradas, salidas y evidencias) está en:
[`documentacion/pruebas.md`](documentacion/pruebas.md).

---

## 12. Preguntas de análisis

**1. ¿Qué ventajas proporciona la herencia multinivel?**
Permite reutilizar código y colocar cada atributo en el nivel que le corresponde: `Animal` guarda lo común a todos (id, nombre, edad, peso, energía), `Ave` agrega `envergaduraAlas` y `Pato` solo define lo propio de su especie. Si se cambia una validación en `Animal`, las 27 clases la heredan sin tocar nada más. Además, la jerarquía refleja la clasificación biológica (mamíferos, aves, reptiles, peces e invertebrados) y permite tratar a cualquier especie como `Animal` mediante polimorfismo.

**2. ¿Por qué las capacidades son interfaces?**
Porque volar, nadar o caminar son habilidades que comparten animales de ramas distintas (un `Pato` y un `Murcielago` vuelan, pero no tienen la misma clase padre) y Java no permite heredar de varias clases. Con interfaces, cada animal combina solo las capacidades que tiene (`Pato` implementa tres, `Jaguar` cuatro, `Murcielago` una) sin escribir métodos vacíos para lo que no puede hacer, y el parque puede agruparlos por capacidad.

**3. ¿Qué diferencia existe entre `extends` e `implements`?**
`extends` expresa herencia entre clases: la subclase recibe atributos y métodos de **una sola** superclase (`Pato extends Ave`). `implements` expresa que la clase cumple un contrato de una interfaz y está obligada a escribir sus métodos; una clase puede implementar **varias** (`implements Volador, Nadador, Caminante`).

**4. ¿Por qué un animal puede pertenecer a varias colecciones?**
Cada lista es una vista distinta de los mismos objetos y guarda **referencias**, no copias. Un `Pato` es a la vez un `Animal`, un `Volador`, un `Nadador` y un `Caminante`, así que aparece en `animales`, en `animalesPorId` y en las listas de esas tres capacidades. Por eso, al eliminar un animal hay que quitarlo de todas las colecciones.

**5. ¿Qué ventaja proporciona el retorno covariante?**
Permite que `copia()` de `Pato` devuelva un `Pato` aunque en `Animal` esté declarada como `Animal copia()`. Quien trabaja con la clase concreta obtiene el tipo exacto sin casting (`Pato otro = pato.copia();`), y quien trabaja con `Animal` sigue usando el método de forma polimórfica, como hace `ParqueFauna.duplicarAnimal()`.

**6. ¿Por qué usar `instanceof` antes de un casting?**
Porque convertir un objeto a un tipo que no es lanza `ClassCastException`. Con `if (animal instanceof Volador)` se comprueba que el animal realmente implemente la interfaz antes de hacer `(Volador) animal`; así el programa puede rechazar con un mensaje «capacidad no soportada» en lugar de fallar.

**7. ¿Qué ventajas ofrece `HashMap` frente a `ArrayList` al buscar por ID?**
`HashMap<Integer, Animal>` encuentra un animal por su clave en tiempo prácticamente constante (`get`, `containsKey`), mientras que en un `ArrayList` hay que recorrer los elementos uno a uno. Con muchos animales la diferencia es notable, y además `containsKey` permite validar rápido que un ID no esté repetido. El `ArrayList` se conserva para mantener el orden de registro y recorrer todos los animales.

**8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?**
Se crea una clase nueva que extienda la abstracta que corresponda (por ejemplo `Ave`), implemente las interfaces de sus capacidades y sobrescriba `emitirSonido()`, `obtenerTipoAnimal()` y `copia()`. `ParqueFauna` no cambia, porque trabaja con `Animal` y con las interfaces, y clasifica a la nueva especie automáticamente con `instanceof`. Solo si se quiere registrar desde el teclado habría que añadir una opción en la lista de especies del menú de `Main`.


> ***Autora:** Melva Suarez*  
> ***Link del repositorio:** [Parque Fauna](https://github.com/MelvaSuarez29/sistema-parque-fauna.git)*  
> El proyecto académico fue desarrollado con fines educativos como actividad de  implementación de
