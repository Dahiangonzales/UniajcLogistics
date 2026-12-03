package logistics.domain.states;

import logistics.domain.EstadoPedidoState;
import logistics.domain.Pedido;
import logistics.domain.excepciones.TransicionInvalidaException;

public class EntregadoState implements EstadoPedidoState {

    @Override
    public void alEntrar(Pedido pedido) {
        pedido.notificarEntrega();
    }

    @Override
    public void pagar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede pagar un pedido entregado."
        );
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede preparar un pedido entregado."
        );
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede enviar un pedido entregado."
        );
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "El pedido ya fue entregado."
        );
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede cancelar un pedido entregado."
        );
    }

    @Override
    public boolean permiteModificacion() {
        return false;
    }

    @Override
    public String nombre() {
        return "Entregado";
    }
}