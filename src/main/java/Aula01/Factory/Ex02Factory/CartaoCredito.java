package Aula01.Factory.Ex02Factory;

public class CartaoCredito implements Pagamento {

    @Override
    public void realizarPagamento(double valor) {
        String mensagem = String.format("Pagamento no valor de R$%.2f realizado pelo Cartão de Crédito", valor);
        System.out.println(mensagem);
    }
}
