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
        registrar(pedido);
    }

    @Override
    public void alPreparar(Pedido pedido) {
        registrar(pedido);
    }

    @Override
    public void alEnviar(Pedido pedido) {
        registrar(pedido);
    }

    @Override
    public void alEntregar(Pedido pedido) {
        registrar(pedido);
    }

    @Override
    public void alCancelar(Pedido pedido) {
        registrar(pedido);
    }

    public List<String> getHistorial() {
        return new ArrayList<>(historial);
    }

    private void registrar(Pedido pedido) {
        String registro = FORMATO_FECHA.format(LocalDateTime.now())
            + " | Pedido " + pedido.getId()
            + " | Estado anterior: " + pedido.getEstadoAnterior().nombre()
            + " | Estado nuevo: " + pedido.getEstado().nombre();

        historial.add(registro);
        System.out.println(registro);
    }
}