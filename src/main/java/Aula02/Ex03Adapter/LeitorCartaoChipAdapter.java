package Aula02.Ex03Adapter;

public class LeitorCartaoChipAdapter implements LeitorCartao {

    private LeitorCartaoChip leitorCartaoChip;

    public LeitorCartaoChipAdapter(LeitorCartaoChip leitorCartaoChip) {
        this.leitorCartaoChip = leitorCartaoChip;
    }

    @Override
    public void lerDados(String dados) {
        leitorCartaoChip.lerChip(dados);
    }
}
