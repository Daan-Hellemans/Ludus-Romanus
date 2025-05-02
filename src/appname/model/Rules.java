package appname.model;

/**
 * <h3>The Rules interface.</h3>
 */
public interface Rules {
    /**
     * <h3>Checks whether the specified move is valid according to the game rules.</h3>
     * @param placement The placement representing the move to check
     * @return true if the move is valid, false otherwise.
     */
    boolean checkValidMove(Placement placement);
    /**
     * <h3>Checks the current state of the game to determine if any conditions have changed, such as a win or draw.</h3>
     * @return true if the game state has changed, false if not.
     */
    boolean checkGameState();
    /**
     * <h3>Processes the specified move, applying any necessary changes to the game state.</h3>
     * @param placement The placement
     */
    void processMove(Placement placement);
    /**
     * <h3>Determines whether the game has ended.</h3>
     * @return true if the game is over, false if its ongoing.
     */
    boolean endGame();
}
