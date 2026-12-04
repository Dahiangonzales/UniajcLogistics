package logistics.domain.states;

import logistics.domain.EstadoPedidoState;
import logistics.domain.Pedido;
import logistics.domain.excepciones.TransicionInvalidaException;

public class EnviadoState implements EstadoPedidoState {

    @Override
    public void alEntrar(Pedido pedido) {
        pedido.notificarEnvio();
    }

    @Override
    public void pagar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "El pedido ya ha sido pagado."
        );
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede preparar un pedido que ya fue enviado."
        );
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "El pedido ya fue enviado."
        );
    }

    @Override
    public void entregar(Pedido pedido) {
        pedido.cambiarEstado(new EntregadoState());
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede cancelar un pedido que ya fue enviado."
        );
    }

    @Override
    public void validarModificable() {
        throw new IllegalStateException("No se puede modificar un pedido que ya fue enviado.");
    }

    @Override
    public void validarCambioDeEnvio() {
        throw new IllegalStateException(
            "No se puede cambiar la modalidad de envío porque el pedido ya fue pagado."
        );
    }

    @Override
    public String nombre() {
        return "Enviado";
    }
}