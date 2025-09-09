package Aula02.Ex01Adapter;

public class AdaptadorAmericanoParaBrasileiro implements TomadaBrasileira {

    private final SecadorAmericano secadorAmericano;

    public AdaptadorAmericanoParaBrasileiro(SecadorAmericano secadorAmericano) {
        this.secadorAmericano = secadorAmericano;
    }

    @Override
    public void ligarNaTomada() {
        System.out.println("Usando adaptador...");
        secadorAmericano.plugInFlatPlug();
    }
}
