# UNIAJC Logistics Core

Proyecto de Ingeniería de Software II que implementa un motor de procesamiento de pedidos aplicando patrones de diseño de comportamiento.

## Patrones implementados

- **Chain of Responsibility:** validación de stock, fraude y cobertura logística.
- **State:** ciclo de vida del pedido.
- **Strategy:** cálculo dinámico de tarifas de envío.
- **Observer:** notificaciones, alistamiento en bodega y auditoría.
- **Command:** operaciones reversibles de descuento y cambio de dirección.

## Tecnologías

- Java 17
- Maven
- JUnit 5

## Ejecución

```bat
mvn clean test
```

## Resultado de pruebas

```text
Tests run: 35, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Diagramas UML

### Diagrama de clases

![Diagrama de clases UML](docs/diagrama-clases.png)

### Diagrama de secuencia

![Diagrama de secuencia UML](docs/diagrama-secuencia.png)