package logistics.domain.states;

import logistics.domain.EstadoPedidoState;
import logistics.domain.Pedido;
import logistics.domain.excepciones.TransicionInvalidaException;

public class PendienteState implements EstadoPedidoState {

    @Override
    public void alEntrar(Pedido pedido) {
        // El estado inicial no genera evento.
    }

    @Override
    public void pagar(Pedido pedido) {
        pedido.cambiarEstado(new PagadoState());
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede preparar un pedido que no ha sido pagado."
        );
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new TransicionInvalidaException(
            "No se puede enviar un pedido que no ha sido pagado."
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
    public boolean permiteModificacion() {
        return true;
    }

    @Override
    public String nombre() {
        return "Pendiente";
    }
}