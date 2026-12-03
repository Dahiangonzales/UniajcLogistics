package logistics;

import logistics.domain.Pedido;
import logistics.domain.envio.EnvioEstandar;
import logistics.domain.envio.EnvioExpress;
import logistics.domain.envio.EnvioInternacional;
import logistics.domain.envio.EstrategiaEnvio;
import logistics.domain.envio.RetiroEnPunto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class EstrategiaEnvioTest {

    @Test
    void envioEstandarCalculaTarifa() {
        Pedido pedido = new Pedido("P-300");

        pedido.cambiarEstrategiaEnvio(new EnvioEstandar());

        assertNotNull(pedido.calcularEnvio());
    }

    @Test
    void envioExpressCalculaTarifa() {
        Pedido pedido = new Pedido("P-301");

        pedido.cambiarEstrategiaEnvio(new EnvioExpress());

        assertNotNull(pedido.calcularEnvio());
    }

    @Test
    void envioInternacionalCalculaTarifa() {
        Pedido pedido = new Pedido("P-302");

        pedido.cambiarEstrategiaEnvio(new EnvioInternacional());

        assertNotNull(pedido.calcularEnvio());
    }

    @Test
    void retiroEnPuntoCalculaTarifa() {
        Pedido pedido = new Pedido("P-303");

        pedido.cambiarEstrategiaEnvio(new RetiroEnPunto());

        assertNotNull(pedido.calcularEnvio());
    }

    @Test
    void cambiarEstrategiaCambiaLaTarifaDeEnvio() {
        Pedido pedido = new Pedido("P-304");

        pedido.cambiarEstrategiaEnvio(new EnvioEstandar());
        BigDecimal tarifaEstandar = pedido.calcularEnvio();

        pedido.cambiarEstrategiaEnvio(new EnvioExpress());
        BigDecimal tarifaExpress = pedido.calcularEnvio();

        assertNotEquals(tarifaEstandar, tarifaExpress);
    }

    @Test
    void cambiarEstrategiaRecalculaElTotalConEnvio() {
        Pedido pedido = new Pedido("P-305");
        pedido.setTotal(new BigDecimal("100000"));

        pedido.cambiarEstrategiaEnvio(new EnvioEstandar());
        BigDecimal totalEstandar = pedido.calcularTotalConEnvio();

        pedido.cambiarEstrategiaEnvio(new EnvioExpress());
        BigDecimal totalExpress = pedido.calcularTotalConEnvio();

        assertNotEquals(totalEstandar, totalExpress);
    }

    @Test
    void nuevaEstrategiaPuedeAgregarseSinModificarPedido() {
        Pedido pedido = new Pedido("P-306");

        EstrategiaEnvio nuevaEstrategia = pedidoPrueba ->
            new BigDecimal("50000");

        pedido.cambiarEstrategiaEnvio(nuevaEstrategia);

        assertEquals(
            new BigDecimal("50000"),
            pedido.calcularEnvio()
        );
    }

    @Test
    void envioEstandarCalculaTarifaConPeso() {
        Pedido pedido = new Pedido("P-310");
        pedido.setPesoKg(new BigDecimal("3"));

        pedido.cambiarEstrategiaEnvio(new EnvioEstandar());

        assertEquals(
            0,
            new BigDecimal("16000").compareTo(pedido.calcularEnvio())
        );
    }

    @Test
    void envioExpressCalculaTarifaConPrioridad() {
        Pedido pedido = new Pedido("P-311");
        pedido.setPesoKg(new BigDecimal("3"));

        pedido.cambiarEstrategiaEnvio(new EnvioExpress());

        assertEquals(
            0,
            new BigDecimal("33800.00").compareTo(pedido.calcularEnvio())
        );
    }
}