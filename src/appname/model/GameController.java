package appname.model;

public class GameController {
    private final GameSession gameSession;

    public GameController(GameSession gameSession) {
        this.gameSession = gameSession;
    }

    public void makeMove(Placement placement, int duration) {
        gameSession.getGame().processMove(placement);

        gameSession.saveMove(placement, duration);
    }

    public Game getGame() {
        return gameSession.getGame();
    }

    public boolean makeAiMove() {
        boolean moved = gameSession.getGame().aiMakeMove();
        if (moved) {

            gameSession.saveMove(new Placement(null, null), 1);
        }
        return moved;
    }
}
