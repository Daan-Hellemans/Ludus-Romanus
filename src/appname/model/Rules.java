package appname.model;

public interface Rules {
    boolean checkValidMove(Placement placement);
    boolean checkGameState();
    void processMove(Placement placement);
    boolean endGame();
}
