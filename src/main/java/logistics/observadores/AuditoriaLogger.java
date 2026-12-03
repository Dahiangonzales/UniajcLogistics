package logistics.observadores;

import logistics.domain.Pedido;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AuditoriaLogger implements PedidoObserver {

    private static final DateTimeFormatter FORMATO_FECHA =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final List<String> historial;

    public AuditoriaLogger() {
        this.historial = new ArrayList<>();
    }

    @Override
    public void alPagar(Pedido pedido) {
        registrar(pedido, "Pagado");
    }

    @Override
    public void alPreparar(Pedido pedido) {
        registrar(pedido, "En Preparación");
    }

    @Override
    public void alEnviar(Pedido pedido) {
        registrar(pedido, "Enviado");
    }

    @Override
    public void alEntregar(Pedido pedido) {
        registrar(pedido, "Entregado");
    }

    @Override
    public void alCancelar(Pedido pedido) {
        registrar(pedido, "Cancelado");
    }

    private void registrar(Pedido pedido, String estadoNuevo) {
        String evento = String.format(
            "[%s] Pedido %s cambió a estado: %s",
            LocalDateTime.now().format(FORMATO_FECHA),
            pedido.getId(),
            estadoNuevo
        );

        historial.add(evento);
        System.out.println(evento);
    }

    public List<String> getHistorial() {
        return new ArrayList<>(historial);
    }
}