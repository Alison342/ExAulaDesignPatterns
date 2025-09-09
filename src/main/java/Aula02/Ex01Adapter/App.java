package Aula02.Ex01Adapter;

public class App {

    public static void main(String[] args) {
        SecadorAmericano secadorAmericano = new SecadorAmericano();
        TomadaBrasileira adaptador = new AdaptadorAmericanoParaBrasileiro(secadorAmericano);

        adaptador.ligarNaTomada();
    }
}
