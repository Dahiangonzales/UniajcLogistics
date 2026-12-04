package logistics;

import java.math.BigDecimal;
import java.util.Set;

import logistics.domain.Pedido;
import logistics.domain.envio.EnvioExpress;
import logistics.domain.excepciones.ValidacionPedidoException;
import logistics.observadores.AuditoriaLogger;
import logistics.observadores.BodegaListener;
import logistics.observadores.ClienteNotificador;
import logistics.validacion.ValidadorCobertura;
import logistics.validacion.ValidadorFraude;
import logistics.validacion.ValidadorStock;

public class Application {

    public static void main(String[] args) {
        Pedido pedido = new Pedido("P-001");
        pedido.setTotal(new BigDecimal("50000"));
        pedido.setPesoKg(new BigDecimal("3"));
        pedido.setZona("Nacional");
        pedido.setDestino("Cali");

        pedido.suscribir(new ClienteNotificador());
        pedido.suscribir(new BodegaListener());
        pedido.suscribir(new AuditoriaLogger());

        ValidadorStock validadorStock = new ValidadorStock();
        ValidadorFraude validadorFraude = new ValidadorFraude(new BigDecimal("100000"));
        ValidadorCobertura validadorCobertura = new ValidadorCobertura(Set.of("Cali", "Bogota"));

        validadorStock.conectarCon(validadorFraude).conectarCon(validadorCobertura);
        try {
            validadorStock.validar(pedido);
        } catch (ValidacionPedidoException excepcion) {
            System.out.println("Pedido rechazado: " + excepcion.getMessage());
            return;
        }

        pedido.cambiarEstrategiaEnvio(new EnvioExpress());
        System.out.println("Total con envío: " + pedido.calcularTotalConEnvio());

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();
    }
}