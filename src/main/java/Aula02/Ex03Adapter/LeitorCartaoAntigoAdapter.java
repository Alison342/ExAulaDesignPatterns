package Aula02.Ex03Adapter;

public class LeitorCartaoAntigoAdapter implements LeitorCartao {

    private LeitorCartaoAntigo leitorCartaoAntigo;

    public LeitorCartaoAntigoAdapter(LeitorCartaoAntigo leitorCartaoAntigo) {
        this.leitorCartaoAntigo = leitorCartaoAntigo;
    }

    @Override
    public void lerDados(String dados) {
        leitorCartaoAntigo.lerTarjaMagnetica(dados);
    }
}
