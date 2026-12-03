package logistics.domain.excepciones;

public class ValidacionPedidoException extends RuntimeException {

    public ValidacionPedidoException(String motivo) {
        super(motivo);
    }
}