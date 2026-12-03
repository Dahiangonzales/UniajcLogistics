package logistics;

import logistics.comandos.AplicarDescuentoCommand;
import logistics.comandos.CambiarDireccionCommand;
import logistics.domain.Pedido;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ComandosReversiblesTest {

    @Test
    void aplicarDescuentoModificaElTotal() {
        Pedido pedido = new Pedido("P-500");
        pedido.setTotal(new BigDecimal("100000"));

        AplicarDescuentoCommand comando =
            new AplicarDescuentoCommand(pedido, new BigDecimal("20"));

        comando.ejecutar();

        assertEquals(
            0,
            new BigDecimal("80000.00").compareTo(pedido.getTotal())
        );
    }

    @Test
    void aplicarDescuentoPuedeDeshacerse() {
        Pedido pedido = new Pedido("P-501");
        pedido.setTotal(new BigDecimal("100000"));

        AplicarDescuentoCommand comando =
            new AplicarDescuentoCommand(pedido, new BigDecimal("20"));

        comando.ejecutar();
        comando.undo();

        assertEquals(
            0,
            new BigDecimal("100000").compareTo(pedido.getTotal())
        );
    }

    @Test
    void noSePuedeDeshacerUnDescuentoNoAplicado() {
        Pedido pedido = new Pedido("P-502");

        AplicarDescuentoCommand comando =
            new AplicarDescuentoCommand(pedido, new BigDecimal("20"));

        assertThrows(
            IllegalStateException.class,
            () -> comando.undo()
        );
    }

    @Test
    void noSePuedeAplicarUnDescuentoInvalido() {
        Pedido pedido = new Pedido("P-503");

        AplicarDescuentoCommand comando =
            new AplicarDescuentoCommand(pedido, new BigDecimal("120"));

        assertThrows(
            IllegalArgumentException.class,
            () -> comando.ejecutar()
        );
    }

    @Test
    void noSePuedeAplicarDescuentoAUnPedidoEnviado() {
        Pedido pedido = new Pedido("P-504");

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        AplicarDescuentoCommand comando =
            new AplicarDescuentoCommand(pedido, new BigDecimal("10"));

        assertThrows(
            IllegalStateException.class,
            () -> comando.ejecutar()
        );
    }

    @Test
    void cambiarDireccionModificaElDestino() {
        Pedido pedido = new Pedido("P-505");

        CambiarDireccionCommand comando =
            new CambiarDireccionCommand(pedido, "Calle 10 # 5-20");

        comando.ejecutar();

        assertEquals("Calle 10 # 5-20", pedido.getDestino());
    }

    @Test
    void cambiarDireccionPuedeDeshacerse() {
        Pedido pedido = new Pedido("P-506");

        CambiarDireccionCommand comando =
            new CambiarDireccionCommand(pedido, "Calle 10 # 5-20");

        comando.ejecutar();
        comando.undo();

        assertEquals("Cali", pedido.getDestino());
    }

    @Test
    void noSePuedeCambiarDireccionAUnPedidoEnviado() {
        Pedido pedido = new Pedido("P-507");

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        CambiarDireccionCommand comando =
            new CambiarDireccionCommand(pedido, "Calle 10 # 5-20");

        assertThrows(
            IllegalStateException.class,
            () -> comando.ejecutar()
        );
    }

    @Test
    void noSePuedeDeshacerCambioDeDireccionEnPedidoEnviado() {
        Pedido pedido = new Pedido("P-508");

        CambiarDireccionCommand comando =
            new CambiarDireccionCommand(pedido, "Calle 10 # 5-20");
        comando.ejecutar();

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        assertThrows(
            IllegalStateException.class,
            () -> comando.undo()
        );
    }

    @Test
    void noSePuedeDeshacerDescuentoEnPedidoEnviado() {
        Pedido pedido = new Pedido("P-509");
        pedido.setTotal(new BigDecimal("100000"));

        AplicarDescuentoCommand comando =
            new AplicarDescuentoCommand(pedido, new BigDecimal("10"));
        comando.ejecutar();

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        assertThrows(
            IllegalStateException.class,
            () -> comando.undo()
        );
    }
}