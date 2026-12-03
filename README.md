# UNIAJC Logistics Core

Prototipo funcional de un motor de procesamiento de pedidos para una plataforma de comercio electrónico. El proyecto aplica patrones de diseño de comportamiento y principios SOLID para reducir el acoplamiento y facilitar la extensión del sistema.

## Patrones aplicados

- **Chain of Responsibility:** validación del pedido mediante una cadena de validadores.
- **State:** gestión del ciclo de vida del pedido.
- **Strategy:** cálculo dinámico de tarifas de envío.
- **Observer:** notificaciones, alistamiento y auditoría.
- **Command:** operaciones administrativas reversibles.

## Diagramas UML

### Diagrama de clases

![Diagrama de clases UML del sistema UNIAJC Logistics Core](docs/diagrama-clases.png)

### Diagrama de secuencia

![Diagrama de secuencia del procesamiento de un pedido](docs/diagrama-secuencia.png)

## Tecnologías

- Java 17
- Maven
- JUnit 5

## Ejecución del proyecto

Para compilar y ejecutar las pruebas unitarias:

```bat
mvn clean test
```

## Resultado de las pruebas

El proyecto cuenta con 40 pruebas unitarias que cubren el ciclo de vida del pedido, la validación, las estrategias de envío, los observadores, los comandos reversibles y la extensibilidad del sistema.

```text
Tests run: 40, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

