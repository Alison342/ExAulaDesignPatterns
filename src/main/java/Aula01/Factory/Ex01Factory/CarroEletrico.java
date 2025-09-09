package Aula01.Factory.Ex01Factory;

public class CarroEletrico implements VeiculoEletrico {

    @Override
    public void carregar() {
        System.out.println("Entrega feita por Carro Elétrico");
    }
}
