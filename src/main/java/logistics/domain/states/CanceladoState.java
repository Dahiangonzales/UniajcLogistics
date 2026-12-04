package logistics.domain.states;

import logistics.domain.EstadoPedidoState;
import logistics.domain.Pedido;
import logistics.domain.excepciones.TransicionInvalidaException;

public class CanceladoState implements EstadoPedidoState {

    @Override
    public void alEntrar(Pedido pedido) {
        pedido.notificarCancelacion();
    }

    @Override
    public void pagar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede pagar un pedido cancelado."
        );
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede preparar un pedido cancelado."
        );
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede enviar un pedido cancelado."
        );
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede entregar un pedido cancelado."
        );
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "El pedido ya fue cancelado."
        );
    }

    @Override
    public void validarModificable() {
        throw new IllegalStateException("No se puede modificar un pedido cancelado.");
    }

    @Override
    public void validarCambioDeEnvio() {
        throw new IllegalStateException(
            "No se puede cambiar la modalidad de envío porque el pedido está cancelado."
        );
    }

    @Override
    public String nombre() {
        return "Cancelado";
    }
}