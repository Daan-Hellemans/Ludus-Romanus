package appname.model;

import java.util.List;

/**
 * <h3>Handles user and AI interactions with the game logic.</h3>
 */
public class GameController {
    private final GameSession gameSession;

    /**
     * <h3>Constructs a GameController with the given GameSession.</h3>
     * @param gameSession the session managing game state and history
     */
    public GameController(GameSession gameSession) {
        this.gameSession = gameSession;
    }

    /**
     * <h3>Processes a move made by the player and records it with its duration.</h3>
     * @param placement the move made by the player
     * @param duration  the duration taken to make the move
     */
    public void makeMove(Placement placement, int duration) {
        gameSession.getGame().processMove(placement);

        gameSession.saveMove(placement, duration);
    }

    /**
     * <h3>Returns the current game instance.</h3>
     * @return The current Game object.
     */
    public Game getGame() {
        return gameSession.getGame();
    }
    public List<Integer> getMoves() {
        System.out.println(gameSession.getDurationList());
        return gameSession.getDurationList();
    }


}
