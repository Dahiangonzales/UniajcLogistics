package logistics.comandos;

import logistics.domain.Pedido;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AplicarDescuentoCommand implements ComandoPedido {

    private static final BigDecimal CIEN = new BigDecimal("100");
    private static final int ESCALA_MONETARIA = 2;

    private final Pedido pedido;
    private final BigDecimal porcentaje;
    private BigDecimal totalAnterior;

    public AplicarDescuentoCommand(Pedido pedido, BigDecimal porcentaje) {
        this.pedido = pedido;
        this.porcentaje = porcentaje;
    }

    @Override
    public void ejecutar() {
        validarModificacion();
        validarPorcentaje();

        totalAnterior = pedido.getTotal();

        BigDecimal factorDescuento = BigDecimal.ONE.subtract(
            porcentaje.divide(CIEN, ESCALA_MONETARIA, RoundingMode.HALF_UP)
        );

        BigDecimal nuevoTotal = totalAnterior.multiply(factorDescuento)
            .setScale(ESCALA_MONETARIA, RoundingMode.HALF_UP);

        pedido.setTotal(nuevoTotal);
    }

    @Override
    public void undo() {
        if (totalAnterior == null) {
            throw new IllegalStateException(
                "No se puede deshacer un descuento que nunca fue aplicado."
            );
        }

        pedido.setTotal(totalAnterior);
        totalAnterior = null;
    }

    private void validarModificacion() {
        if (!pedido.getEstado().permiteModificacion()) {
            throw new IllegalStateException(
                "No se puede aplicar un descuento a un pedido en estado "
                    + pedido.getEstado().nombre() + "."
            );
        }
    }

    private void validarPorcentaje() {
        if (porcentaje == null
                || porcentaje.compareTo(BigDecimal.ZERO) <= 0
                || porcentaje.compareTo(CIEN) >= 0) {
            throw new IllegalArgumentException(
                "El porcentaje de descuento debe ser mayor a 0 y menor a 100."
            );
        }
    }
}