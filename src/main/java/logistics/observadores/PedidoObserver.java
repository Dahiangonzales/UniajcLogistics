package logistics.observadores;

import logistics.domain.Pedido;

public interface PedidoObserver {

    default void alPagar(Pedido pedido) {
    }

    default void alPreparar(Pedido pedido) {
    }

    default void alEnviar(Pedido pedido) {
    }

    default void alEntregar(Pedido pedido) {
    }

    default void alCancelar(Pedido pedido) {
    }
}