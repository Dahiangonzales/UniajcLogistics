package logistics;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import logistics.domain.Pedido;
import logistics.domain.excepciones.ValidacionPedidoException;
import logistics.validacion.ValidadorCobertura;
import logistics.validacion.ValidadorFraude;
import logistics.validacion.ValidadorStock;

public class ValidacionPedidoTest {

    @Test
    void pedidoValidoPasaLaCadena() {
        Pedido pedido = new Pedido("P010");
        pedido.setTotal(new BigDecimal("5000"));
        pedido.setDestino("Cali");

        ValidadorStock stock = new ValidadorStock();
        ValidadorFraude fraude = new ValidadorFraude(new BigDecimal("10000"));
        ValidadorCobertura cobertura = new ValidadorCobertura(Set.of("Cali", "Bogota"));

        stock.conectarCon(fraude).conectarCon(cobertura);

        assertDoesNotThrow(() -> stock.validar(pedido));
    }

    @Test
    void pedidoSinStockEsRechazado() {
        Pedido pedido = new Pedido("P011");
        pedido.setStockDisponible(false);

        ValidadorStock stock = new ValidadorStock();

        ValidacionPedidoException excepcion = assertThrows(
                ValidacionPedidoException.class,
                () -> stock.validar(pedido)
        );

        assertTrue(excepcion.getMessage().contains("Stock insuficiente"));
    }

    @Test
    void pedidoConMontoSospechosoEsRechazado() {
        Pedido pedido = new Pedido("P012");
        pedido.setTotal(new BigDecimal("20000"));
        pedido.setHistorialCliente(false);

        ValidadorFraude fraude = new ValidadorFraude(new BigDecimal("10000"));

        ValidacionPedidoException excepcion = assertThrows(
                ValidacionPedidoException.class,
                () -> fraude.validar(pedido)
        );

        assertTrue(excepcion.getMessage().contains("Posible fraude"));
    }

    @Test
    void pedidoSinCoberturaEsRechazado() {
        Pedido pedido = new Pedido("P013");
        pedido.setDestino("Pasto");

        ValidadorCobertura cobertura = new ValidadorCobertura(Set.of("Cali", "Bogota"));

        ValidacionPedidoException excepcion = assertThrows(
                ValidacionPedidoException.class,
                () -> cobertura.validar(pedido)
        );

        assertTrue(excepcion.getMessage().contains("Zona sin cobertura"));
    }

    @Test
    void clienteConHistorialPuedeSuperarElUmbral() {
        Pedido pedido = new Pedido("P014");
        pedido.setTotal(new BigDecimal("20000"));
        pedido.setHistorialCliente(true);

        ValidadorFraude fraude = new ValidadorFraude(new BigDecimal("10000"));

        assertDoesNotThrow(() -> fraude.validar(pedido));
    }

    @Test
    void cadenaSeDetieneEnElPrimerValidadorQueRechaza() {
        Pedido pedido = new Pedido("P015");
        pedido.setTotal(new BigDecimal("20000"));
        pedido.setHistorialCliente(false);
        pedido.setDestino("Pasto");

        ValidadorStock stock = new ValidadorStock();
        ValidadorFraude fraude = new ValidadorFraude(new BigDecimal("10000"));
        ValidadorCobertura cobertura = new ValidadorCobertura(Set.of("Cali", "Bogota"));
        stock.conectarCon(fraude).conectarCon(cobertura);

        ValidacionPedidoException excepcion = assertThrows(
                ValidacionPedidoException.class,
                () -> stock.validar(pedido)
        );

        assertTrue(excepcion.getMessage().contains("Posible fraude"));
        assertFalse(excepcion.getMessage().contains("Zona sin cobertura"));
    }
}