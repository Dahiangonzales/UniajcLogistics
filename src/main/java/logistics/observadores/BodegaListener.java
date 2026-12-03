package logistics.observadores;

import logistics.domain.Pedido;

public class BodegaListener implements PedidoObserver {

    @Override
    public void alPagar(Pedido pedido) {
        System.out.println(
            "Generando orden de alistamiento para " + pedido.getId()
        );
    }
}