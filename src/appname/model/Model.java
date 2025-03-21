package appname.model;

public class Model {
    private final GameSession gameSession;
    private final GameController gameController;

    public Model() {
        this.gameSession = new GameSession(new Game(new Board()));
        this.gameController = new GameController(gameSession);
    }

    public GameSession getGameSession() {
        return gameSession;
    }

    public GameController getGameController() {
        return gameController;
    }
}
