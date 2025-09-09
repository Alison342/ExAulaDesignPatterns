package Aula01.Singleton.Ex02Singleton;

public class GameGenerator {

    private static GameGenerator instance;
    private Game game;

    private GameGenerator() {
    }

    public static GameGenerator getInstance() {
        if (instance == null) {
            instance = new GameGenerator();
        }
        return instance;
    }

    public Game getGame() {
        if (game == null) {
            game = new Game();
        }
        return game;
    }
}
