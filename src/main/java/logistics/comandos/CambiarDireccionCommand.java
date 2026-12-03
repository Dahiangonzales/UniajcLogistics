package logistics.comandos;

import logistics.domain.Pedido;

public class CambiarDireccionCommand implements ComandoPedido {

    private final Pedido pedido;
    private final String nuevaDireccion;
    private String direccionAnterior;

    public CambiarDireccionCommand(Pedido pedido, String nuevaDireccion) {
        this.pedido = pedido;
        this.nuevaDireccion = nuevaDireccion;
    }

    @Override
    public void ejecutar() {
        pedido.getEstado().validarModificable();
        validarDireccion();

        direccionAnterior = pedido.getDestino();
        pedido.setDestino(nuevaDireccion);
    }

    @Override
    public void undo() {
        pedido.getEstado().validarModificable();

        if (direccionAnterior == null) {
            throw new IllegalStateException("No se puede deshacer un cambio de dirección que nunca fue aplicado.");
        }

        pedido.setDestino(direccionAnterior);
        direccionAnterior = null;
    }

    private void validarDireccion() {
        if (nuevaDireccion == null || nuevaDireccion.isBlank()) {
            throw new IllegalArgumentException("La nueva dirección no puede estar vacía.");
        }
    }
}