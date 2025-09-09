package Aula01.Factory.Ex02Factory;

public class CartaoDebito implements Pagamento {

    @Override
    public void realizarPagamento(double valor) {
        String mensagem = String.format("Pagamento no valor de R$%.2f realizado pelo Cartão de Débito", valor);
        System.out.println(mensagem);
    }
}
