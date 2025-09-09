package Aula01.Factory.Ex02Factory;

public class PagamentoFactory {
    public static Pagamento createNewPagamento(String tipoPagamento) {
        return switch (tipoPagamento) {
            case "cartaoCredito" -> new CartaoCredito();
            case "cartaoDebito" -> new CartaoDebito();
            case "boleto" -> new Boleto();
            default -> throw new IllegalArgumentException("Tipo Inválido");
        };
    }
}
