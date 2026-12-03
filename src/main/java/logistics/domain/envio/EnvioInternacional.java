package logistics.domain.envio;

import logistics.domain.Pedido;

import java.math.BigDecimal;
import java.util.Map;

public class EnvioInternacional implements EstrategiaEnvio {

    private static final Map<String, BigDecimal> TARIFAS_POR_ZONA = Map.of(
        "Norteamérica", new BigDecimal("50000"),
        "Europa", new BigDecimal("60000"),
        "Asia", new BigDecimal("70000")
    );

    private static final BigDecimal RECARGO_ARANCELARIO = new BigDecimal("15000");

    @Override
    public BigDecimal calcularTarifa(Pedido pedido) {
        BigDecimal tarifaZona = TARIFAS_POR_ZONA.getOrDefault(
            pedido.getZona(),
            new BigDecimal("80000")
        );

        return tarifaZona.add(RECARGO_ARANCELARIO);
    }
}