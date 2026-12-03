package logistics.observadores;

import logistics.domain.Pedido;

public class ClienteNotificador implements PedidoObserver {

    @Override
    public void alPagar(Pedido pedido) {
        System.out.println(
            "Cliente notificado: el pedido " + pedido.getId()
                + " fue pagado correctamente."
        );
    }

    @Override
    public void alPreparar(Pedido pedido) {
        System.out.println(
            "Cliente notificado: el pedido " + pedido.getId()
                + " está en preparación."
        );
    }

    @Override
    public void alEnviar(Pedido pedido) {
        System.out.println(
            "Cliente notificado: el pedido " + pedido.getId()
                + " fue enviado."
        );
    }

    @Override
    public void alEntregar(Pedido pedido) {
        System.out.println(
            "Cliente notificado: el pedido " + pedido.getId()
                + " fue entregado."
        );
    }

    @Override
    public void alCancelar(Pedido pedido) {
        System.out.println(
            "Cliente notificado: el pedido " + pedido.getId()
                + " fue cancelado."
        );
    }
}