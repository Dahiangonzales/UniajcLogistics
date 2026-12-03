package logistics.domain.envio;

import logistics.domain.Pedido;

import java.math.BigDecimal;


public class RetiroEnPunto implements EstrategiaEnvio {

    private static final BigDecimal TARIFA_RETIRO = new BigDecimal("5000");

    @Override
    public BigDecimal calcularTarifa(Pedido pedido) {
        return TARIFA_RETIRO;
    }
}