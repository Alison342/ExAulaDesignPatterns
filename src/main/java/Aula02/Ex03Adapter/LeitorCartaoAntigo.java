package Aula02.Ex03Adapter;

public class LeitorCartaoAntigo {

    public void lerTarjaMagnetica(String dadosTarja) {
        System.out.println(String.format("Dados cartão por tarja: %s", dadosTarja));
    }
}
