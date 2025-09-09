package Aula01.Factory.Ex01Factory;

public class MotoEletrica implements VeiculoEletrico {

    @Override
    public void carregar() {
        System.out.println("Entrega feita por Moto Elétrica");
    }
}
