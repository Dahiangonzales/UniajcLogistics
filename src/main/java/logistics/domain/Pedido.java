package logistics.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import logistics.domain.envio.EnvioEstandar;
import logistics.domain.envio.EstrategiaEnvio;
import logistics.domain.states.PendienteState;
import logistics.observadores.PedidoObserver;

public class Pedido {

    private final String id;
    private EstadoPedidoState estado;
    private EstadoPedidoState estadoAnterior;
    private EstrategiaEnvio estrategiaEnvio;
    private BigDecimal total;
    private BigDecimal pesoKg;
    private String zona;
    private boolean stockDisponible;
    private boolean historialCliente;
    private String destino;
    private final List<PedidoObserver> observadores;

    public Pedido(String id) {
        this.id = id;
        this.estado = new PendienteState();
        this.estadoAnterior = this.estado;
        this.estrategiaEnvio = new EnvioEstandar();
        this.total = BigDecimal.ZERO;
        this.pesoKg = BigDecimal.ONE;
        this.zona = "Nacional";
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

    public EstadoPedidoState getEstadoAnterior() {
        return estadoAnterior;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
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
        this.estadoAnterior = this.estado;
        this.estado = nuevoEstado;
        nuevoEstado.alEntrar(this);
    }

    public void cambiarEstrategiaEnvio(EstrategiaEnvio estrategia) {
        estado.validarCambioDeEnvio();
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