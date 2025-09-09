package Aula01.Singleton.Ex02Singleton;

public class App {

    public static void main(String[] args) {
        iniciarPartida();
        atualizarDadosPartida(250.24, 2, 1);
        mostrarDadosPartida();
    }

    public static void iniciarPartida() {
        GameGenerator generator = GameGenerator.getInstance();
        generator.getGame().setPontuacao(0.0);
        generator.getGame().setNivel(1);
        generator.getGame().setVidas(3);
    }

    public static void atualizarDadosPartida(Double pontuacao, Integer nivel, Integer vidas) {
        GameGenerator generator = GameGenerator.getInstance();
        generator.getGame().setPontuacao(pontuacao);
        generator.getGame().setNivel(nivel);
        generator.getGame().setVidas(vidas);
    }

    public static void mostrarDadosPartida() {
        GameGenerator generator = GameGenerator.getInstance();
        System.out.println(String.format("Pontuação Atual: %s", generator.getGame().getPontuacao()));
        System.out.println(String.format("Nível Atual: %s", generator.getGame().getNivel()));
        System.out.println(String.format("Qt. Vidas Atual: %s", generator.getGame().getVidas()));
    }
}
