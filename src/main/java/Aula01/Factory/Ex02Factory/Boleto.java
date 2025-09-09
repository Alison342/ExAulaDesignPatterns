package Aula01.Factory.Ex02Factory;

public class Boleto implements Pagamento {

    @Override
    public void realizarPagamento(double valor) {
        String mensagem = String.format("Pagamento no valor de R$%.2f realizado pelo Boleto", valor);
        System.out.println(mensagem);
    }
}
