# Pruebas de funcionamiento

Documentación de los 16 casos de prueba solicitados en la Fase 7 del proyecto.
Cada prueba cuenta con el caso, el resultado esperado y un espacio para colocar la captura de pantalla que evidencie el resultado obtenido.

| N.º | Caso | Resultado esperado | Resultado obtenido | Estado |
|:---:|---|---|---|:---:|
| 1 | Registrar animal válido | Registro exitoso | *[Captura 1](screenshots/1-Registrar%20animal%20v%C3%A1lido.jpg)* | [x] |
| 2 | ID existente | Rechazado | *[Captura 2](screenshots/2-ID%20existente.jpg)* | [x] |
| 3 | Edad negativa | Rechazada | *[Captura 3](screenshots/3-Edad%20negativa.jpg)* | [x] |
| 4 | Peso negativo | Rechazado | *[Captura 4](screenshots/4-Peso%20negativo.jpg)* | [x] |
| 5 | Buscar animal inexistente | Mensaje informativo | *[Captura 5](screenshots/5-Buscar%20animal%20inexistente.jpg)* | [x] |
| 6 | Pato vuela con energía 100 | Energía final 85 | *[Captura 6](screenshots/6-Pato%20vuela%20con%20energ%C3%ADa%20100%20%28Baja%20a%2085%29.jpg)* | [x] |
| 7 | Elefante intenta volar | Capacidad no soportada | *[Captura 7](screenshots/7-%20Elefante%20intenta%20volar.jpg)* | [x] |
| 8 | Delfín nada con energía 5 | Energía insuficiente | *[Captura 8](screenshots/8-Delf%C3%ADn%20nada%20con%20energ%C3%ADa%205.jpg)* | [x] |
| 9 | Alimentar sin parámetros con energía 90 | Energía final 100 | *[Captura 9](screenshots/9-Alimentar%20sin%20par%C3%A1metros%20con%20energ%C3%ADa%2090.jpg)* | [x] |
| 10 | Descansar 30 min con energía 80 | Energía final 100 | *[Captura 10](screenshots/10-Descansar%2030%20min%20con%20energ%C3%ADa%2080.jpg)* | [x] |
| 11 | Duplicar animal | Objeto independiente | *[Captura 11](screenshots/11-Duplicar%20animal.jpg)* | [x] |
| 12 | Modificar copia | Original sin cambios | *[Captura 12](screenshots/12-%20Modificar%20copia%2C%20original%20sin%20cambios.jpg)* | [x] |
| 13 | Eliminar animal | Colecciones actualizadas | *[Captura 13](screenshots/13-Eliminar%20animal%2C%20colecciones%20actualizadas.jpg)* | [x] |
| 14 | Clasificar varias capacidades | Listas correspondientes | *[Captura 14](screenshots/14-Clasificar%20varias%20capacidades.jpg)* | [x] |
| 15 | Estadísticas sin animales y con animales registrados | Sin errores | *[Captura 15](screenshots/15-%20Estad%C3%ADsticas.jpg)* | [x] |
| 16 | Opción inválida | Mensaje y retorno al menú | *[Captura 16](screenshots/16-Opci%C3%B3n%20inv%C3%A1lida.jpg)* | [x] |
> Las capturas se encuentran en la carpeta `documentacion/screenshots/` (una imagen `.jpg` por cada prueba, numerada del 1 al 16).

---

## Prueba 1 — Registrar animal válido

- **Procedimiento:** Opción 1: tipo 1 (Pato), ID 1, «Donald», edad 3, peso 2.5, energía 100, hábitat «Laguna», envergadura 0.9. Luego opción 2.
- **Resultado esperado:** Registro exitoso
- **Qué debe verse en la captura:** Mensaje «Animal registrado correctamente» (ID 1, Pato «Donald»).

![Captura 1](screenshots/1-Registrar%20animal%20v%C3%A1lido.jpg)

[Ver Captura 1](screenshots/1-Registrar%20animal%20v%C3%A1lido.jpg)

## Prueba 2 — ID existente

- **Procedimiento:** Registrar el Pato con ID 1; intentar registrar un Ganso (tipo 4) con ID 1; opción 2.
- **Resultado esperado:** Rechazado
- **Qué debe verse en la captura:** Mensaje «Registro rechazado: ya existe un animal con ID 1»; el parque conserva un solo animal.

![Captura 2](screenshots/2-ID%20existente.jpg)

[Ver Captura 2](screenshots/2-ID%20existente.jpg)

## Prueba 3 — Edad negativa

- **Procedimiento:** Opción 1: Pato con edad -3.
- **Resultado esperado:** Rechazada
- **Qué debe verse en la captura:** Mensaje «Registro rechazado: La edad no puede ser negativa.»; no se registra nada.

![Captura 3](screenshots/3-Edad%20negativa.jpg)

[Ver Captura 3](screenshots/3-Edad%20negativa.jpg)

## Prueba 4 — Peso negativo

- **Procedimiento:** Opción 1: Pato con peso -2.
- **Resultado esperado:** Rechazado
- **Qué debe verse en la captura:** Mensaje «Registro rechazado: El peso debe ser mayor que cero.»; no se registra nada.

![Captura 4](screenshots/4-Peso%20negativo.jpg)

[Ver Captura 4](screenshots/4-Peso%20negativo.jpg)

## Prueba 5 — Buscar animal inexistente

- **Procedimiento:** Opción 3 con ID 99 y opción 4 con el nombre «Zeus».
- **Resultado esperado:** Mensaje informativo
- **Qué debe verse en la captura:** Mensajes «No se encontró ningún animal con ID 99» y «No se encontraron animales con el nombre "Zeus"».

![Captura 5](screenshots/5-Buscar%20animal%20inexistente.jpg)

[Ver Captura 5](screenshots/5-Buscar%20animal%20inexistente.jpg)

## Prueba 6 — Pato vuela con energía 100

- **Procedimiento:** Registrar Pato con energía 100; opción 10 → 1 (Volar) → ID 1; opción 3 con ID 1.
- **Resultado esperado:** Energía final 85
- **Qué debe verse en la captura:** El Pato vuela y su energía pasa de 100 a 85.

![Captura 6](screenshots/6-Pato%20vuela%20con%20energ%C3%ADa%20100%20%28Baja%20a%2085%29.jpg)

[Ver Captura 6](screenshots/6-Pato%20vuela%20con%20energ%C3%ADa%20100%20%28Baja%20a%2085%29.jpg)

## Prueba 7 — Elefante intenta volar

- **Procedimiento:** Registrar Elefante «Dumbo» (ID 2); opción 10 → 1 (Volar) → ID 2.
- **Resultado esperado:** Capacidad no soportada
- **Qué debe verse en la captura:** Mensaje «Capacidad no soportada: Dumbo (Elefante) no puede volar.»

![Captura 7](screenshots/7-%20Elefante%20intenta%20volar.jpg)

[Ver Captura 7](screenshots/7-%20Elefante%20intenta%20volar.jpg)

## Prueba 8 — Delfín nada con energía 5

- **Procedimiento:** Registrar Delfín «Flipper» (ID 3) con energía 5; opción 10 → 2 (Nadar) → ID 3.
- **Resultado esperado:** Energía insuficiente
- **Qué debe verse en la captura:** Mensaje «Energía insuficiente: Flipper tiene 5 y la actividad necesita 10.»; la energía no cambia.

![Captura 8](screenshots/8-Delf%C3%ADn%20nada%20con%20energ%C3%ADa%205.jpg)

[Ver Captura 8](screenshots/8-Delf%C3%ADn%20nada%20con%20energ%C3%ADa%205.jpg)

## Prueba 9 — Alimentar sin parámetros con energía 90

- **Procedimiento:** Registrar Pato con energía 90; opción 11 → ID 1 → modo 1 (sin cantidad); opción 3.
- **Resultado esperado:** Energía final 100
- **Qué debe verse en la captura:** La energía pasa de 90 a 100 (límite máximo) y las alimentaciones suben a 1.

![Captura 9](screenshots/9-Alimentar%20sin%20par%C3%A1metros%20con%20energ%C3%ADa%2090.jpg)

[Ver Captura 9](screenshots/9-Alimentar%20sin%20par%C3%A1metros%20con%20energ%C3%ADa%2090.jpg)

## Prueba 10 — Descansar 30 min con energía 80

- **Procedimiento:** Registrar Pato con energía 80; opción 12 → ID 1 → modo 2 (30 minutos); opción 3.
- **Resultado esperado:** Energía final 100
- **Qué debe verse en la captura:** La energía pasa de 80 a 100 (límite máximo).

![Captura 10](screenshots/10-Descansar%2030%20min%20con%20energ%C3%ADa%2080.jpg)

[Ver Captura 10](screenshots/10-Descansar%2030%20min%20con%20energ%C3%ADa%2080.jpg)

## Prueba 11 — Duplicar animal

- **Procedimiento:** Registrar Pato; opción 13 con ID 1; opción 2.
- **Resultado esperado:** Objeto independiente
- **Qué debe verse en la captura:** La copia es un Pato con los mismos datos y nuevo ID (2); el original conserva el ID 1.

![Captura 11](screenshots/11-Duplicar%20animal.jpg)

[Ver Captura 11](screenshots/11-Duplicar%20animal.jpg)

## Prueba 12 — Modificar copia

- **Procedimiento:** Registrar Pato «Donald»; duplicarlo (ID 2); opción 5 sobre ID 2: nombre «Daisy» y energía 10; opción 2.
- **Resultado esperado:** Original sin cambios
- **Qué debe verse en la captura:** Se cambia la copia (nombre «Daisy», energía 10); el original sigue como «Donald» con energía 100.

![Captura 12](screenshots/12-%20Modificar%20copia%2C%20original%20sin%20cambios.jpg)

[Ver Captura 12](screenshots/12-%20Modificar%20copia%2C%20original%20sin%20cambios.jpg)

## Prueba 13 — Eliminar animal

- **Procedimiento:** Registrar Pato (ID 1) y Ganso (ID 2); ver voladores y nadadores; opción 6 con ID 1; ver voladores, nadadores y el listado.
- **Resultado esperado:** Colecciones actualizadas
- **Qué debe verse en la captura:** Tras eliminar el ID 1, Voladores y Nadadores pasan de 2 a 1 y el animal ya no aparece en el listado.

![Captura 13](screenshots/13-Eliminar%20animal%2C%20colecciones%20actualizadas.jpg)

[Ver Captura 13](screenshots/13-Eliminar%20animal%2C%20colecciones%20actualizadas.jpg)

## Prueba 14 — Clasificar varias capacidades

- **Procedimiento:** Registrar Pato, Jaguar, Murciélago y Tortuga terrestre; opción 14; opción 9 revisando las seis capacidades.
- **Resultado esperado:** Listas correspondientes
- **Qué debe verse en la captura:** El Pato (3) y el Jaguar (4) aparecen con varias capacidades; las listas muestran voladores 2, nadadores 2, caminantes 3, trepadores 1, corredores 1, buceadores 0.

![Captura 14](screenshots/14-Clasificar%20varias%20capacidades.jpg)

[Ver Captura 14](screenshots/14-Clasificar%20varias%20capacidades.jpg)

## Prueba 15 — Estadísticas sin animales

- **Procedimiento:** Opción 15 con el parque vacío.
- **Resultado esperado:** Sin errores
- **Qué debe verse en la captura:** Muestra «Total de animales: 0» y un aviso; no lanza excepciones.

![Captura 15](screenshots/15-%20Estad%C3%ADsticas.jpg)

[Ver Captura 15](screenshots/15-%20Estad%C3%ADsticas.jpg)

## Prueba 16 — Opción inválida

- **Procedimiento:** Ingresar «99», «abc» y «20» en el menú principal.
- **Resultado esperado:** Mensaje y retorno al menú
- **Qué debe verse en la captura:** Con «99», «abc» y «20» responde «Opción inválida. Ingrese un número entre 0 y 15.» y vuelve al menú.

![Captura 16](screenshots/16-Opci%C3%B3n%20inv%C3%A1lida.jpg)

[Ver Captura 16](screenshots/16-Opci%C3%B3n%20inv%C3%A1lida.jpg)