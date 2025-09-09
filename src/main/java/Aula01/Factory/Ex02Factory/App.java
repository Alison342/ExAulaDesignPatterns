package Aula01.Factory.Ex02Factory;

public class App {
    public static void main(String[] args) {
        Pagamento pgtoCartaoCredito = PagamentoFactory.createNewPagamento("cartaoCredito");
        pgtoCartaoCredito.realizarPagamento(150.98);

        Pagamento pgtoCartaoDebito = PagamentoFactory.createNewPagamento("cartaoDebito");
        pgtoCartaoDebito.realizarPagamento(299.56);

        Pagamento pgtoBoleto = PagamentoFactory.createNewPagamento("boleto");
        pgtoBoleto.realizarPagamento(349.74);
    }
}
