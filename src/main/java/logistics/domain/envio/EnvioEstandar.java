package logistics.domain.envio;

import logistics.domain.Pedido;

import java.math.BigDecimal;

public class EnvioEstandar implements EstrategiaEnvio {

    private static final BigDecimal TARIFA_BASE = new BigDecimal("10000");
    private static final BigDecimal COSTO_POR_KILO = new BigDecimal("2000");

    @Override
    public BigDecimal calcularTarifa(Pedido pedido) {
        return TARIFA_BASE.add(COSTO_POR_KILO.multiply(pedido.getPesoKg()));
    }
}