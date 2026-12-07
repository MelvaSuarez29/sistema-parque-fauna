# Pruebas de funcionamiento

Documentación de los 16 casos de prueba solicitados en la Fase 7 del proyecto.
Cada prueba cuenta con el caso, el resultado esperado y un espacio para colocar la captura de pantalla que evidencie el resultado obtenido.

| N.º | Caso | Resultado esperado | Resultado obtenido | Estado |
|:---:|---|---|---|:---:|
| 1 | Registrar animal válido | Registro exitoso | *[Captura 1]* | ☐ |
| 2 | ID existente | Rechazado | *[Captura 2]* | ☐ |
| 3 | Edad negativa | Rechazada | *[Captura 3]* | ☐ |
| 4 | Peso negativo | Rechazado | *[Captura 4]* | ☐ |
| 5 | Buscar animal inexistente | Mensaje informativo | *[Captura 5]* | ☐ |
| 6 | Pato vuela con energía 100 | Energía final 85 | *[Captura 6]* | ☐ |
| 7 | Elefante intenta volar | Capacidad no soportada | *[Captura 7]* | ☐ |
| 8 | Delfín nada con energía 5 | Energía insuficiente | *[Captura 8]* | ☐ |
| 9 | Alimentar sin parámetros con energía 90 | Energía final 100 | *[Captura 9]* | ☐ |
| 10 | Descansar 30 min con energía 80 | Energía final 100 | *[Captura 10]* | ☐ |
| 11 | Duplicar animal | Objeto independiente | *[Captura 11]* | ☐ |
| 12 | Modificar copia | Original sin cambios | *[Captura 12]* | ☐ |
| 13 | Eliminar animal | Colecciones actualizadas | *[Captura 13]* | ☐ |
| 14 | Clasificar varias capacidades | Listas correspondientes | *[Captura 14]* | ☐ |
| 15 | Estadísticas sin animales | Sin errores | *[Captura 15]* | ☐ |
| 16 | Opción inválida | Mensaje y retorno al menú | *[Captura 16]* | ☐ |

---

## Detalle de cada prueba

### 1. Registrar animal válido
- **Pasos:** Opción `1` → tipo `1` (Pato) → ID `1` → nombre `Lucas` → edad `2` → peso `1.5` → energía `100` → hábitat `Estanque` → envergadura `0.8`.
- **Resultado obtenido:** *Reemplazar con la captura de pantalla mostrando "Registro exitoso: Pato 'Lucas'".*
- **Estado:** ☐

### 2. ID existente
- **Pasos:** Intentar registrar otro animal con el ID `1`.
- **Resultado obtenido:** *Reemplazar con la captura mostrando "ID existente. Registro rechazado."*
- **Estado:** ☐

### 3. Edad negativa
- **Pasos:** Registrar animal con edad `-5`.
- **Resultado obtenido:** *Reemplazar con la captura mostrando el mensaje de validación.*
- **Estado:** ☐

### 4. Peso negativo
- **Pasos:** Registrar animal con peso `-2`.
- **Resultado obtenido:** *Reemplazar con la captura mostrando el mensaje de validación.*
- **Estado:** ☐

### 5. Buscar animal inexistente
- **Pasos:** Opción `3` (Buscar por ID) → ID `999`.
- **Resultado obtenido:** *Reemplazar con la captura mostrando "No existe animal con ID 999".*
- **Estado:** ☐

### 6. Pato vuela con energía 100
- **Pasos:** Registrar un pato con energía `100` → Opción `10` (Actividad) → Volar → ID del pato.
- **Resultado obtenido:** *Reemplazar con la captura mostrando que vuela y su energía baja a 85.*
- **Estado:** ☐

### 7. Elefante intenta volar
- **Pasos:** Registrar un elefante → Opción `10` (Actividad) → Volar → ID del elefante.
- **Resultado obtenido:** *Reemplazar con la captura mostrando "Capacidad no soportada: este animal no vuela."*
- **Estado:** ☐

### 8. Delfín nada con energía 5
- **Pasos:** Registrar un delfín con energía `5` → Opción `10` (Actividad) → Nadar → ID.
- **Resultado obtenido:** *Reemplazar con la captura mostrando "energía insuficiente (requiere 10, tiene 5)".*
- **Estado:** ☐

### 9. Alimentar sin parámetros con energía 90
- **Pasos:** Registrar animal con energía `90` → Opción `11` (Alimentar) → Opción `1` → ID.
- **Resultado obtenido:** *Reemplazar con la captura mostrando "Energía actual: 100".*
- **Estado:** ☐

### 10. Descansar 30 min con energía 80
- **Pasos:** Registrar animal con energía `80` → Opción `12` (Descansar) → Opción `2` (Minutos) → ID → `30`.
- **Resultado obtenido:** *Reemplazar con la captura mostrando "Energía actual: 100".*
- **Estado:** ☐

### 11. Duplicar animal
- **Pasos:** Opción `13` (Duplicar) → ID original → ID nuevo. Luego buscar ambos.
- **Resultado obtenido:** *Reemplazar con la captura mostrando ambos animales registrados.*
- **Estado:** ☐

### 12. Modificar copia
- **Pasos:** Modificar el nombre de la copia → Opción `3` buscar el original → buscar la copia.
- **Resultado obtenido:** *Reemplazar con la captura mostrando que el original conserva su nombre.*
- **Estado:** ☐

### 13. Eliminar animal
- **Pasos:** Opción `6` (Eliminar) → ID de la copia → Opción `2` (Mostrar todos).
- **Resultado obtenido:** *Reemplazar con la captura mostrando que ya no aparece.*
- **Estado:** ☐

### 14. Clasificar varias capacidades
- **Pasos:** Opción `9` (Clasificar por capacidad) → elegir varias opciones (voladores, nadadores, etc.).
- **Resultado obtenido:** *Reemplazar con la captura mostrando las listas.*
- **Estado:** ☐

### 15. Estadísticas sin animales
- **Pasos:** Iniciar el sistema sin registrar nada → Opción `15` (Estadísticas).
- **Resultado obtenido:** *Reemplazar con la captura mostrando "Total de animales: 0" sin errores.*
- **Estado:** ☐

### 16. Opción inválida
- **Pasos:** En el menú principal ingresar `99`.
- **Resultado obtenido:** *Reemplazar con la captura mostrando "Opción inválida. Regresando al menú."*
- **Estado:** ☐

> *Autora: Melva P.Suarez*