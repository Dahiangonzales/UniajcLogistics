package logistics.domain.envio;

import logistics.domain.Pedido;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class EnvioExpress implements EstrategiaEnvio {

    private static final BigDecimal TARIFA_BASE = new BigDecimal("10000");
    private static final BigDecimal COSTO_POR_KILO = new BigDecimal("2000");
    private static final BigDecimal FACTOR_PRIORIDAD = new BigDecimal("1.8");
    private static final BigDecimal RECARGO_DESPACHO_PRIORITARIO = new BigDecimal("5000");

    @Override
    public BigDecimal calcularTarifa(Pedido pedido) {
        BigDecimal tarifaBase = TARIFA_BASE.add(COSTO_POR_KILO.multiply(pedido.getPesoKg()));

        return tarifaBase.multiply(FACTOR_PRIORIDAD)
            .add(RECARGO_DESPACHO_PRIORITARIO)
            .setScale(2, RoundingMode.HALF_UP);
    }
}