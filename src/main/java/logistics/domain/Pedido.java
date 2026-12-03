package logistics.domain;

import logistics.domain.envio.EnvioEstandar;
import logistics.domain.envio.EstrategiaEnvio;
import logistics.domain.states.PendienteState;
import logistics.observadores.PedidoObserver;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private final String id;
    private EstadoPedidoState estado;
    private EstrategiaEnvio estrategiaEnvio;
    private BigDecimal total;
    private boolean stockDisponible;
    private boolean historialCliente;
    private String destino;
    private final List<PedidoObserver> observadores;

    public Pedido(String id) {
        this.id = id;
        this.estado = new PendienteState();
        this.estrategiaEnvio = new EnvioEstandar();
        this.total = BigDecimal.ZERO;
        this.stockDisponible = true;
        this.historialCliente = false;
        this.destino = "Cali";
        this.observadores = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public EstadoPedidoState getEstado() {
        return estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public boolean tieneStockDisponible() {
        return stockDisponible;
    }

    public void setStockDisponible(boolean stockDisponible) {
        this.stockDisponible = stockDisponible;
    }

    public boolean tieneHistorialCliente() {
        return historialCliente;
    }

    public void setHistorialCliente(boolean historialCliente) {
        this.historialCliente = historialCliente;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public EstrategiaEnvio getEstrategiaEnvio() {
        return estrategiaEnvio;
    }

    public void cambiarEstado(EstadoPedidoState nuevoEstado) {
        this.estado = nuevoEstado;
        nuevoEstado.alEntrar(this);
    }

    public void cambiarEstrategiaEnvio(EstrategiaEnvio estrategia) {
        this.estrategiaEnvio = estrategia;
    }

    public BigDecimal calcularEnvio() {
        return estrategiaEnvio.calcularTarifa(this);
    }

    public BigDecimal calcularTotalConEnvio() {
        return total.add(calcularEnvio());
    }

    public void suscribir(PedidoObserver observador) {
        observadores.add(observador);
    }

    public void notificarPago() {
        for (PedidoObserver observador : observadores) {
            observador.alPagar(this);
        }
    }

    public void notificarPreparacion() {
        for (PedidoObserver observador : observadores) {
            observador.alPreparar(this);
        }
    }

    public void notificarEnvio() {
        for (PedidoObserver observador : observadores) {
            observador.alEnviar(this);
        }
    }

    public void notificarEntrega() {
        for (PedidoObserver observador : observadores) {
            observador.alEntregar(this);
        }
    }

    public void notificarCancelacion() {
        for (PedidoObserver observador : observadores) {
            observador.alCancelar(this);
        }
    }

    public void pagar() {
        estado.pagar(this);
    }

    public void preparar() {
        estado.preparar(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void entregar() {
        estado.entregar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }
}