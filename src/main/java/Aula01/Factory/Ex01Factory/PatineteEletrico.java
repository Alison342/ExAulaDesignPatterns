package Aula01.Factory.Ex01Factory;

public class PatineteEletrico implements VeiculoEletrico {

    @Override
    public void carregar() {
        System.out.println("Entrega feita por Patinete Elétrico");
    }
}
