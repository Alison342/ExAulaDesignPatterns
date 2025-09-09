package Aula02.Ex02Adapter;

public class ImpressoraAntiga {

    public void printar(String texto) {
        System.out.println(String.format("Impressão sendo realizada...\n%s", texto));
    }
}
