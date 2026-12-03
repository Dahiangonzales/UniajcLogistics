package logistics;

import logistics.domain.Pedido;
import logistics.domain.excepciones.TransicionInvalidaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CicloVidaPedidoTest {

    @Test
    void pedidoPuedePasarDePendienteAPagadoYPreparacion() {
        Pedido pedido = new Pedido("P-001");

        pedido.pagar();
        pedido.preparar();

        assertEquals("En Preparación", pedido.getEstado().nombre());
    }

    @Test
    void pedidoPuedePasarPorTodoElCicloExitoso() {
        Pedido pedido = new Pedido("P-002");

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertEquals("Entregado", pedido.getEstado().nombre());
    }

    @Test
    void pedidoPendienteNoPuedePrepararse() {
        Pedido pedido = new Pedido("P-003");

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.preparar()
        );
    }

    @Test
    void pedidoPendienteNoPuedeEnviarse() {
        Pedido pedido = new Pedido("P-004");

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.enviar()
        );
    }

    @Test
    void pedidoPendientePuedeCancelarse() {
        Pedido pedido = new Pedido("P-005");

        pedido.cancelar();

        assertEquals("Cancelado", pedido.getEstado().nombre());
    }

    @Test
    void pedidoPagadoPuedeCancelarse() {
        Pedido pedido = new Pedido("P-006");

        pedido.pagar();
        pedido.cancelar();

        assertEquals("Cancelado", pedido.getEstado().nombre());
    }

    @Test
    void pedidoEnPreparacionPuedeCancelarse() {
        Pedido pedido = new Pedido("P-007");

        pedido.pagar();
        pedido.preparar();
        pedido.cancelar();

        assertEquals("Cancelado", pedido.getEstado().nombre());
    }

    @Test
    void pedidoEnviadoNoPuedeCancelarse() {
        Pedido pedido = new Pedido("P-008");

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.cancelar()
        );
    }

    @Test
    void pedidoEntregadoEsTerminal() {
        Pedido pedido = new Pedido("P-009");

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.cancelar()
        );

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.pagar()
        );

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.preparar()
        );
    }
}