# Diagrama de Clases UML - UNIAJC Logistics

```mermaid
classDiagram
    class Pedido {
        -String id
        -EstadoPedidoState estado
        -EstrategiaEnvio estrategiaEnvio
        -BigDecimal total
        -boolean stockDisponible
        -String destino
        -List~PedidoObserver~ observadores
        +getId() String
        +getEstado() EstadoPedidoState
        +getTotal() BigDecimal
        +setTotal(BigDecimal)
        +tieneStockDisponible() boolean
        +setStockDisponible(boolean)
        +getDestino() String
        +setDestino(String)
        +cambiarEstado(EstadoPedidoState)
        +cambiarEstrategiaEnvio(EstrategiaEnvio)
        +calcularEnvio() BigDecimal
        +suscribir(PedidoObserver)
        +notificarPago()
        +notificarPreparacion()
        +notificarEnvio()
        +notificarEntrega()
        +notificarCancelacion()
        +pagar()
        +preparar()
        +enviar()
        +entregar()
        +cancelar()
    }

    class EstadoPedidoState {
        <<interface>>
        +alEntrar(Pedido)
        +pagar(Pedido)
        +preparar(Pedido)
        +enviar(Pedido)
        +entregar(Pedido)
        +cancelar(Pedido)
        +nombre() String
    }

    class PendienteState
    class PagadoState
    class EnPreparacionState
    class EnviadoState
    class EntregadoState
    class CanceladoState

    class EstrategiaEnvio {
        <<interface>>
        +calcularTarifa(Pedido) BigDecimal
    }

    class EnvioEstandar
    class EnvioExpress
    class EnvioInternacional

    class PedidoObserver {
        <<interface>>
        +alPagar(Pedido)
        +alPreparar(Pedido)
        +alEnviar(Pedido)
        +alEntregar(Pedido)
        +alCancelar(Pedido)
    }

    class ClienteNotificador
    class BodegaListener
    class AuditoriaLogger

    class ComandoPedido {
        <<interface>>
        +ejecutar()
        +deshacer()
    }

    class AplicarDescuentoCommand
    class CambiarDireccionCommand

    Pedido *-- "1" EstadoPedidoState : gestiona estado
    Pedido o-- "*" PedidoObserver : notifica a
    Pedido --> "1" EstrategiaEnvio : usa estrategia

    AplicarDescuentoCommand --> "1" Pedido : opera sobre
    CambiarDireccionCommand --> "1" Pedido : opera sobre

    EstadoPedidoState <|.. PendienteState
    EstadoPedidoState <|.. PagadoState
    EstadoPedidoState <|.. EnPreparacionState
    EstadoPedidoState <|.. EnviadoState
    EstadoPedidoState <|.. EntregadoState
    EstadoPedidoState <|.. CanceladoState

    EstrategiaEnvio <|.. EnvioEstandar
    EstrategiaEnvio <|.. EnvioExpress
    EstrategiaEnvio <|.. EnvioInternacional

    PedidoObserver <|.. ClienteNotificador
    PedidoObserver <|.. BodegaListener
    PedidoObserver <|.. AuditoriaLogger

    ComandoPedido <|.. AplicarDescuentoCommand
    ComandoPedido <|.. CambiarDireccionCommand
```