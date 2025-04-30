package appname.model;


import appname.model.rulebasedsystem.InferenceEngine;

public class GameSession {
    private final Game game;


    public GameSession(Game game) {
        this.game = game;
    }

    public Game getGame() {
        return game;
    }

    public void saveMove(Placement placement, int duration) {

        Move move = new Move(placement, duration);


    }
}
