# Memento Pattern

## Propósito

El patrón **Memento** permite capturar y almacenar el estado interno de un objeto sin exponer su implementación, de manera que pueda restaurarse posteriormente.

## Problema

Una aplicación procesa registros desde un archivo de datos y genera sentencias SQL como resultado.

Si durante el procesamiento se encuentra un registro inválido, la ejecución debe detenerse. Al corregir el error y ejecutar nuevamente, el sistema debería continuar desde el último registro procesado correctamente en lugar de iniciar desde el principio.

## Solución

El patrón Memento permite guardar el estado de procesamiento y recuperarlo más adelante.

```text
+---------------+
| DataConverter |
+---------------+
        |
        | createMemento()
        v
+---------------+
|    Memento    |
+---------------+
        ^
        |
        | getMemento() / setMemento()
        |
+-----------------+
| MementoHandler  |
+-----------------+
```

El objeto `DataConverter` actúa como Originator, creando y restaurando su estado mediante un objeto `Memento`. La clase `MementoHandler` actúa como Caretaker, encargándose de persistir y recuperar dicho estado.

## Aplicación en este proyecto

La aplicación procesa registros contenidos en un archivo de entrada (`Data.txt`).

Cada registro válido genera una sentencia SQL que es almacenada en `SQL.txt`.

Cuando se detecta un registro inválido:

- El proceso se detiene.
- Se conserva el identificador del último registro procesado correctamente.
- Se genera un objeto `Memento`.
- El estado se almacena para una futura ejecución.

Cuando el programa se ejecuta nuevamente:

- Se recupera el estado almacenado.
- Se restaura el último identificador procesado.
- El procesamiento continúa desde ese punto.

## Participantes

| Clase | Responsabilidad |
|---------|---------|
| `Main` | Punto de entrada de la aplicación |
| `DataConverter` | Procesa los registros y administra el estado |
| `Memento` | Almacena el último identificador procesado |
| `MementoHandler` | Guarda y recupera el memento |
| `Customer` | Representa y valida los registros procesados |
| `FileUtil` | Realiza operaciones sobre archivos |

## Flujo de ejemplo

```text
Inicio
   |
   v
Recuperar Memento
   |
   v
Procesar registros
   |
   +--> Registro válido
   |        |
   |        v
   |    Generar SQL
   |
   +--> Registro inválido
            |
            v
      Crear Memento
            |
            v
      Guardar estado
            |
            v
           Fin
```

## Estado almacenado

El memento conserva el último identificador procesado exitosamente.

```java
private long lastProcessedID;
```

Este valor permite reanudar el procesamiento sin volver a recorrer los registros ya convertidos.

## Beneficios

- Permite recuperar el estado después de una falla.
- Evita reprocesar información ya tratada.
- Encapsula el estado interno del objeto.
- Mantiene separadas las responsabilidades de procesamiento y persistencia.
- Facilita la recuperación ante errores durante procesos largos.
