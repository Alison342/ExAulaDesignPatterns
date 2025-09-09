package Aula02.Ex03Adapter;

public class App {

    public static void main(String[] args) {

        LeitorCartaoAntigo leitorCartaoAntigo = new LeitorCartaoAntigo();
        LeitorCartao leitorTarja = new LeitorCartaoAntigoAdapter(leitorCartaoAntigo);
        leitorTarja.lerDados("1234 3456 7890");

        LeitorCartaoChip leitorCartaoChip = new LeitorCartaoChip();
        LeitorCartao leitorChip = new LeitorCartaoChipAdapter(leitorCartaoChip);
        leitorChip.lerDados("9999 9999 9999");
    }
}
