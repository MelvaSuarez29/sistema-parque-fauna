<div align="center">
  <h1 style="border-bottom: none; margin-bottom: 0;">Escuela Politécnica Nacional - EPN</h1>
  <h2 style="border-bottom: none; margin-top: 0; margin-bottom: 0;">Escuela de Formación de Tecnólogos - ESFOT</h2>
  <h3 style="margin-top: 10px;">Sistema de gestión de un parque de fauna</h3>
</div>

> **Estudiante:** Melva Patricia Suarez C.  
> **Asignatura:** Programación Orientada a Objetos  
> **Lenguaje:** Java (JDK 21 o superior · probado en JDK 21)

---
## Descripción
Aplicación Java de consola que administra animales de un parque, aplicando
encapsulamiento, herencia multinivel, clases abstractas, interfaces múltiples,
polimorfismo, casting, `instanceof`, `ArrayList`, `HashMap` y paquetes.
Incluye **27 clases concretas**, **6 interfaces**, **6 clases abstractas** y un
menú interactivo con 15 operaciones.

## 📁 Estructura del repositorio
```
ParqueFauna/
├── README.md
├── diagramas/
│   └── UML.png                     
├── documentacion/
│   ├── matriz_capacidades.csv
│   └── pruebas.md
└── src/
    ├── app/
    │   └── Main.java
    ├── contratos/
    │   ├── Volador.java
    │   ├── Nadador.java
    │   ├── Caminante.java
    │   ├── Trepador.java
    │   ├── Corredor.java
    │   └── Buceador.java
    ├── modelo/
    │   ├── Animal.java
    │   ├── Mamifero.java
    │   ├── Ave.java
    │   ├── Reptil.java
    │   ├── Pez.java
    │   ├── Invertebrado.java
    │   ├── Pato.java
    │   ├── Aguila.java
    │   ├── Pinguino.java
    │   ├── TortugaTerrestre.java
    │   ├── Delfin.java
    │   ├── Ganso.java
    │   ├── Cisne.java
    │   ├── Foca.java
    │   ├── Elefante.java
    │   ├── Murcielago.java
    │   ├── Avestruz.java
    │   ├── Tiburon.java
    │   ├── Cocodrilo.java
    │   ├── Hipopotamo.java
    │   ├── Flamenco.java
    │   ├── Perro.java
    │   ├── Orca.java
    │   ├── Pelicano.java
    │   ├── Lobo.java        
    │   ├── Caballo.java     
    │   ├── Buho.java        
    │   ├── Mono.java
    │   ├── Jaguar.java
    │   ├── Guepardo.java
    │   ├── Koala.java
    │   ├── Nutria.java
    │   └── Pulpo.java
    └── servicios/
        └── ParqueFauna.java

```

## 📊 Diagrama UML
> **Imagen:** [Diagrama de clases](Diagrama_parque_fauna.png)

```mermaid
classDiagram
    direction TB

    class Animal {
        <<abstract>>
        -int id
        -String nombre
        -int edad
        -double peso
        -int energia
        -String habitat
        -int cantidadAlimentos
        +emitirSonido()*
        +obtenerTipoAnimal()* String
        +copia()* Animal
        +mostrarInformacion()
        +descansar()
        +descansar(int)
        +alimentar()
        +alimentar(int)
        #consumirEnergia(int) boolean
    }

    class Mamifero {
        <<abstract>>
        -String tipoPelaje
        +mostrarInformacion()
    }
    class Ave {
        <<abstract>>
        -double envergaduraAlas
        +mostrarInformacion()
    }
    class Reptil {
        <<abstract>>
        -double temperaturaCorporal
        +mostrarInformacion()
    }
    class Pez {
        <<abstract>>
        -String tipoAgua
        +mostrarInformacion()
    }
    class Invertebrado {
        <<abstract>>
        -String tipoExoesqueleto
        +mostrarInformacion()
    }

    class Volador {
        <<interface>>
        +volar()
    }
    class Nadador {
        <<interface>>
        +nadar()
    }
    class Caminante {
        <<interface>>
        +caminar()
    }
    class Trepador {
        <<interface>>
        +trepar()
    }
    class Corredor {
        <<interface>>
        +correr()
    }
    class Buceador {
        <<interface>>
        +bucear()
    }

    class Pato
    class Aguila
    class Pinguino
    class TortugaTerrestre
    class Delfin
    class Ganso
    class Cisne
    class Foca
    class Elefante
    class Murcielago
    class Avestruz
    class Tiburon
    class Cocodrilo
    class Hipopotamo
    class Flamenco
    class Perro
    class Orca
    class Pelicano
    class Lobo
    class Caballo
    class Buho
    class Mono
    class Jaguar
    class Guepardo
    class Koala
    class Nutria
    class Pulpo

    class ParqueFauna {
        -ArrayList~Animal~ animales
        -HashMap~Integer,Animal~ animalesPorId
        -ArrayList~Volador~ voladores
        -ArrayList~Nadador~ nadadores
        -ArrayList~Caminante~ caminantes
        -ArrayList~Trepador~ trepadores
        -ArrayList~Corredor~ corredores
        -ArrayList~Buceador~ buceadores
        +registrar(Animal)
        +eliminar(int)
        +buscarPorId(int) Animal
        +buscarPorNombre(String) List
        +duplicar(int, int)
        +mostrarEstadisticas()
    }

    Animal <|-- Mamifero
    Animal <|-- Ave
    Animal <|-- Reptil
    Animal <|-- Pez
    Animal <|-- Invertebrado

    Mamifero <|-- Delfin
    Mamifero <|-- Foca
    Mamifero <|-- Elefante
    Mamifero <|-- Murcielago
    Mamifero <|-- Hipopotamo
    Mamifero <|-- Perro
    Mamifero <|-- Orca
    Mamifero <|-- Lobo
    Mamifero <|-- Caballo
    Mamifero <|-- Mono
    Mamifero <|-- Jaguar
    Mamifero <|-- Guepardo
    Mamifero <|-- Koala
    Mamifero <|-- Nutria

    Ave <|-- Pato
    Ave <|-- Aguila
    Ave <|-- Pinguino
    Ave <|-- Ganso
    Ave <|-- Cisne
    Ave <|-- Avestruz
    Ave <|-- Flamenco
    Ave <|-- Pelicano
    Ave <|-- Buho

    Reptil <|-- TortugaTerrestre
    Reptil <|-- Cocodrilo
    Pez <|-- Tiburon
    Invertebrado <|-- Pulpo

    Volador <|.. Pato
    Volador <|.. Aguila
    Volador <|.. Ganso
    Volador <|.. Cisne
    Volador <|.. Murcielago
    Volador <|.. Flamenco
    Volador <|.. Pelicano
    Volador <|.. Buho

    Nadador <|.. Pato
    Nadador <|.. Pinguino
    Nadador <|.. Ganso
    Nadador <|.. Cisne
    Nadador <|.. Delfin
    Nadador <|.. Foca
    Nadador <|.. Orca
    Nadador <|.. Tiburon
    Nadador <|.. Cocodrilo
    Nadador <|.. Hipopotamo
    Nadador <|.. Jaguar
    Nadador <|.. Nutria
    Nadador <|.. Pulpo
    Nadador <|.. Pelicano

    Caminante <|.. Pato
    Caminante <|.. Aguila
    Caminante <|.. Pinguino
    Caminante <|.. TortugaTerrestre
    Caminante <|.. Ganso
    Caminante <|.. Cisne
    Caminante <|.. Foca
    Caminante <|.. Elefante
    Caminante <|.. Murcielago
    Caminante <|.. Avestruz
    Caminante <|.. Cocodrilo
    Caminante <|.. Hipopotamo
    Caminante <|.. Flamenco
    Caminante <|.. Perro
    Caminante <|.. Pelicano
    Caminante <|.. Lobo
    Caminante <|.. Caballo
    Caminante <|.. Buho
    Caminante <|.. Mono
    Caminante <|.. Jaguar
    Caminante <|.. Guepardo
    Caminante <|.. Koala
    Caminante <|.. Nutria

    Trepador <|.. Murcielago
    Trepador <|.. Buho
    Trepador <|.. Mono
    Trepador <|.. Jaguar
    Trepador <|.. Koala

    Corredor <|.. Avestruz
    Corredor <|.. Perro
    Corredor <|.. Lobo
    Corredor <|.. Caballo
    Corredor <|.. Jaguar
    Corredor <|.. Guepardo

    Buceador <|.. Pinguino
    Buceador <|.. Delfin
    Buceador <|.. Foca
    Buceador <|.. Orca
    Buceador <|.. Tiburon
    Buceador <|.. Nutria
    Buceador <|.. Pulpo

    ParqueFauna o-- Animal : gestiona
```

---
> ***Autora:** Melva Suarez*  
> ***Link del repositorio:** [Parque Fauna](https://github.com/MelvaSuarez29/sistema-parque-fauna.git)*  
> El proyecto académico fue desarrollado con fines educativos como actividad de  implementación de
