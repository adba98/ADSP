# Observer Pattern

## Propósito

El patrón **Observer** define una relación uno a muchos entre objetos, de manera que cuando un objeto cambia su estado, todos sus observadores son notificados y actualizados automáticamente.

## Problema

Una aplicación cuenta con múltiples vistas que dependen de la misma información. Cuando los datos cambian, todas las vistas relacionadas deben actualizarse para reflejar el nuevo estado.

Actualizar cada vista manualmente genera un alto acoplamiento entre componentes y dificulta el mantenimiento de la aplicación.

## Solución

El patrón Observer permite que un objeto observable (Subject) mantenga una lista de observadores (Observers) y los notifique automáticamente cuando ocurre un cambio.

```text
                    +----------------+
                    | ReportManager  |
                    |   (Subject)    |
                    +----------------+
                             |
                     notifyObservers()
                             |
           +-----------------+-----------------+
           |                                   |
           v                                   v
+----------------------+      +------------------------+
| DepartmentMonthlyReport |      | DepartmentSalesChart |
|      (Observer)      |      |      (Observer)       |
+----------------------+      +------------------------+
```

## Aplicación en este proyecto

La aplicación permite seleccionar un departamento desde una ventana principal.

Cuando el usuario presiona el botón **OK**, el departamento seleccionado se establece en el sujeto (`ReportManager`) y se notifica automáticamente a todos los observadores registrados.

Cada observador actualiza su información de forma independiente:

- `DepartmentMonthlyReport` muestra las transacciones del mes actual.
- `DepartmentSalesChart` muestra el acumulado anual de ventas del departamento seleccionado.

## Participantes

| Clase | Responsabilidad |
|---------|---------|
| `Observable` | Define el contrato para registrar, eliminar y notificar observadores |
| `Observer` | Define el contrato para actualizar observadores |
| `ReportManager` | Actúa como Subject y notifica cambios |
| `DepartmentMonthlyReport` | Observer que muestra las transacciones mensuales |
| `DepartmentSalesChart` | Observer que muestra el gráfico anual |
| `FileUtil` | Obtiene los datos desde el archivo de transacciones |

## Flujo de ejemplo

```text
Usuario selecciona un departamento
                 |
                 v
        ReportManager
            setDepartment()
                 |
                 v
        notifyObservers()
                 |
       +---------+---------+
       |                   |
       v                   v
DepartmentMonthlyReport  DepartmentSalesChart
       |                   |
       v                   v
Actualizar reporte    Actualizar gráfico
```

## Registro de observadores

Los observadores se registran sobre el sujeto durante su creación.

```java
reportManager.register(this);
```

De esta forma reciben automáticamente las notificaciones cuando cambia el estado del sujeto.

## Notificación de cambios

Cuando el usuario presiona el botón **OK**, el sujeto actualiza su estado y notifica a todos los observadores registrados.

```java
subject.setDepartment(department);
subject.notifyObservers();
```

Cada observador recibe la actualización mediante:

```java
refreshData(Observable subject)
```

## Beneficios

- Reduce el acoplamiento entre el sujeto y sus vistas.
- Permite agregar nuevos observadores sin modificar el sujeto.
- Mantiene sincronizados múltiples componentes.
- Facilita la extensión y mantenimiento de la aplicación.
- Promueve una arquitectura basada en eventos y notificaciones.