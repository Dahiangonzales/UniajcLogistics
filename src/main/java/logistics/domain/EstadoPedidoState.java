package logistics.domain;

public interface EstadoPedidoState {

    void alEntrar(Pedido pedido);

    void pagar(Pedido pedido);

    void preparar(Pedido pedido);

    void enviar(Pedido pedido);

    void entregar(Pedido pedido);

    void cancelar(Pedido pedido);

    void validarModificable();

    void validarCambioDeEnvio();

    String nombre();
}