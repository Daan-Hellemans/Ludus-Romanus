package appname.model;
/**
 * <h3>Acts as the core model component of the application.</h3>
 */
public class Model {
    private final GameSession gameSession;
    private final GameController gameController;
    private String playername;
    private static final int boardX = 12;
    private static final int boardY = 8;

    public Model(String playername) {
        this.gameSession = new GameSession(new Game(new Board(boardX, boardY)));
        this.gameController = new GameController(gameSession);
        this.playername = playername;
    }
    public Model() {
        this.gameSession = new GameSession(new Game(new Board(boardX, boardY)));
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

    public String getPlayername() {
        return playername;
    }

    public static int getBoardX() {
        return boardX;
    }

    public static int getBoardY() {
        return boardY;
    }
}
