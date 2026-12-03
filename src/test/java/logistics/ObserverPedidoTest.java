package logistics;

import logistics.domain.Pedido;
import logistics.domain.excepciones.TransicionInvalidaException;
import logistics.observadores.AuditoriaLogger;
import logistics.observadores.BodegaListener;
import logistics.observadores.ClienteNotificador;
import logistics.observadores.PedidoObserver;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ObserverPedidoTest {

    @Test
    void clienteEsNotificadoAlPagar() {
        Pedido pedido = new Pedido("P-100");
        ClienteNotificador cliente = new ClienteNotificador();

        pedido.suscribir(cliente);

        assertDoesNotThrow(() -> pedido.pagar());
    }

    @Test
    void bodegaSeActivaAlPagar() {
        Pedido pedido = new Pedido("P-101");
        BodegaListener bodega = new BodegaListener();

        pedido.suscribir(bodega);

        assertDoesNotThrow(() -> pedido.pagar());
    }

    @Test
    void auditoriaRegistraTransiciones() {
        Pedido pedido = new Pedido("P-102");
        AuditoriaLogger auditoria = new AuditoriaLogger();

        pedido.suscribir(auditoria);

        assertDoesNotThrow(() -> pedido.pagar());
        assertDoesNotThrow(() -> pedido.preparar());
    }

    @Test
    void todosLosObservadoresRecibenEventoDePago() {
        Pedido pedido = new Pedido("P-103");

        List<String> eventosRecibidos = new ArrayList<>();

        PedidoObserver observadorDePrueba = new PedidoObserver() {
            @Override
            public void alPagar(Pedido pedido) {
                eventosRecibidos.add("PAGADO");
            }
        };

        pedido.suscribir(observadorDePrueba);
        pedido.suscribir(new ClienteNotificador());
        pedido.suscribir(new BodegaListener());
        pedido.suscribir(new AuditoriaLogger());

        pedido.pagar();

        assertEquals(1, eventosRecibidos.size());
        assertEquals("PAGADO", eventosRecibidos.get(0));
    }

    @Test
    void transicionInvalidaNoCambiaEstadoNiNotifica() {
        Pedido pedido = new Pedido("P-104");

        List<String> eventosRecibidos = new ArrayList<>();

        PedidoObserver observadorDePrueba = new PedidoObserver() {
            @Override
            public void alPagar(Pedido pedido) {
                eventosRecibidos.add("PAGADO");
            }

            @Override
            public void alPreparar(Pedido pedido) {
                eventosRecibidos.add("EN_PREPARACION");
            }
        };

        pedido.suscribir(observadorDePrueba);

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.preparar()
        );

        assertEquals(0, eventosRecibidos.size());
        assertEquals("Pendiente", pedido.getEstado().nombre());
    }

    @Test
    void observadoresRecibenEventosDeEnvioYEntrega() {
        Pedido pedido = new Pedido("P-105");

        List<String> eventosRecibidos = new ArrayList<>();

        PedidoObserver observadorDePrueba = new PedidoObserver() {
            @Override
            public void alEnviar(Pedido pedido) {
                eventosRecibidos.add("ENVIADO");
            }

            @Override
            public void alEntregar(Pedido pedido) {
                eventosRecibidos.add("ENTREGADO");
            }
        };

        pedido.suscribir(observadorDePrueba);

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertEquals(2, eventosRecibidos.size());
        assertEquals("ENVIADO", eventosRecibidos.get(0));
        assertEquals("ENTREGADO", eventosRecibidos.get(1));
    }

    @Test
    void auditoriaGuardaEstadoAnteriorYNuevoEnElHistorial() {
        Pedido pedido = new Pedido("P-106");
        AuditoriaLogger auditoria = new AuditoriaLogger();
        pedido.suscribir(auditoria);

        pedido.pagar();

        assertEquals(1, auditoria.getHistorial().size());
        String registro = auditoria.getHistorial().get(0);
        assertEquals(true, registro.contains("Estado anterior: Pendiente"));
        assertEquals(true, registro.contains("Estado nuevo: Pagado"));
    }
}