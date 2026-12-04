package logistics.domain.states;

import logistics.domain.EstadoPedidoState;
import logistics.domain.Pedido;
import logistics.domain.excepciones.TransicionInvalidaException;

public class PagadoState implements EstadoPedidoState {

    @Override
    public void alEntrar(Pedido pedido) {
        pedido.notificarPago();
    }

    @Override
    public void pagar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "El pedido ya ha sido pagado."
        );
    }

    @Override
    public void preparar(Pedido pedido) {
        pedido.cambiarEstado(new EnPreparacionState());
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede enviar un pedido que no está en preparación."
        );
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede entregar un pedido que no ha sido enviado."
        );
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.cambiarEstado(new CanceladoState());
    }

    @Override
    public void validarModificable() {
    }

    @Override
    public void validarCambioDeEnvio() {
        throw new IllegalStateException(
            "No se puede cambiar la modalidad de envío porque el pedido ya fue pagado."
        );
    }

    @Override
    public String nombre() {
        return "Pagado";
    }
}