package Aula01.Factory.Ex01Factory;

public class App {
    public static void main(String[] args) {
        VeiculoEletrico carro = VeiculoEletricoFactory.createNewVeiculoEletrico("carro");
        carro.carregar();

        VeiculoEletrico moto = VeiculoEletricoFactory.createNewVeiculoEletrico("moto");
        moto.carregar();

        VeiculoEletrico patinete = VeiculoEletricoFactory.createNewVeiculoEletrico("patinete");
        patinete.carregar();
    }
}
