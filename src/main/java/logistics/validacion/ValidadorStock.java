package logistics.validacion;

import logistics.domain.Pedido;

public class ValidadorStock extends ValidadorPedido {

    @Override
    protected boolean esValido(Pedido pedido) {
        return pedido.tieneStockDisponible();
    }

    @Override
    protected String motivoRechazo(Pedido pedido) {
        return "Stock insuficiente para el pedido " + pedido.getId();
    }
}