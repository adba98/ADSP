# Mediator Pattern

## Propósito

El patrón **Mediator** centraliza la comunicación entre varios objetos para evitar dependencias directas entre ellos.

## Problema

En una implementación tradicional, los componentes de la interfaz se comunican directamente entre sí.

```text
UploadButton --> LocalList
UploadButton --> RemoteList

DownloadButton --> LocalList
DownloadButton --> RemoteList
```

Esto genera un alto acoplamiento y hace más difícil modificar o ampliar el comportamiento de la aplicación.

## Solución

Se introduce una clase `Mediator` que actúa como intermediario entre los componentes.

```text
                 +-----------+
                 | Mediator  |
                 +-----------+
                  /    |    \
                 /     |     \
                /      |      \
               v       v       v
        LocalList  RemoteList  Buttons
```

Los componentes ya no se comunican entre sí, sino que delegan sus acciones al mediador.

## Aplicación en este proyecto

Este ejemplo simula una interfaz FTP con dos listas:

- Archivos locales (`LocalList`)
- Archivos remotos (`RemoteList`)

Y tres acciones:

- Upload
- Download
- Delete

### Antes

Los botones recibían referencias directas a las listas:

```java
new UploadButton(
    "Upload",
    localList,
    remoteList
);
```

Cada botón era responsable de conocer y manipular los componentes involucrados.

### Después

Los botones sólo conocen al mediador:

```java
new UploadButton("Upload", mediator);
```

Cuando ocurre una acción, esta es delegada al mediador:

```java
public void processEvent() {
    mediator.uploadItem();
}
```

Y el mediador coordina la operación:

```java
public void uploadItem() {
    // mover elemento de LocalList a RemoteList
}
```

## Participantes

| Clase | Responsabilidad |
|---------|---------|
| `Mediator` | Centraliza la comunicación entre los componentes |
| `UploadButton` | Solicita una carga de archivo |
| `DownloadButton` | Solicita una descarga de archivo |
| `DeleteButton` | Solicita eliminar un archivo |
| `LocalList` | Notifica la selección local |
| `RemoteList` | Notifica la selección remota |
| `ButtonHandler` | Ejecuta comandos asociados a botones |
| `ListHandler` | Ejecuta acciones cuando cambia una selección |

## Flujo de ejemplo

Cuando el usuario selecciona un elemento de la lista local:

```text
LocalList
    |
    v
Mediator.LocalListSelect()
    |
    +--> Enable Upload
    +--> Enable Delete
    +--> Disable Download
```

Cuando el usuario presiona Upload:

```text
UploadButton
    |
    v
Mediator.UploadItem()
    |
    +--> Mover archivo
    +--> Actualizar listas
    +--> Deshabilitar botones
```

## Beneficios

- Reduce el acoplamiento entre componentes.
- Centraliza las reglas de interacción.
- Facilita el mantenimiento.
- Simplifica la incorporación de nuevos componentes.
- Evita dependencias directas entre objetos de la interfaz.

## Resultado

La interfaz mantiene el mismo comportamiento funcional, pero ahora la coordinación entre listas y botones está centralizada en una única clase (`Mediator`), reduciendo las dependencias entre los componentes de la aplicación.