package appname.model;
/**
 * <h3>Acts as the core model component of the application.</h3>
 */
public class Model {
    private final GameSession gameSession;
    private final GameController gameController;

    public Model() {
        this.gameSession = new GameSession(new Game(new Board()));
        this.gameController = new GameController(gameSession);
    }

    /**
     * <h3>Gets the current game session.</h3>
     * @return The GameSession instance.
     */
    public GameSession getGameSession() {
        return gameSession;
    }

    /**
     * <h3>Gets the game controller.</h3>
     * @return The GameController instance.
     */
    public GameController getGameController() {
        return gameController;
    }
}
