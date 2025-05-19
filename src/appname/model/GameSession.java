package appname.model;


import appname.model.rulebasedsystem.InferenceEngine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <h3>Represents a session for a game, maintaining its current state and managing move saving.</h3>
 */
public class GameSession {
    private final Game game;
    private List<Integer> durationList = Collections.synchronizedList(new ArrayList<>());
    private List<Move> moves = new ArrayList<>();


    /**
     * <h3>Constructs a new GameSession with the specified game instance.</h3>
     * @param game The Game object associated with this session.
     */
    public GameSession(Game game) {
        this.game = game;
    }

    /**
     * <h3>Returns the current Game object associated with this session.</h3>
     * @return The current Game.
     */
    public Game getGame() {
        return game;
    }

    /**
     * <h3>Saves a move made during the session along with the time taken to perform it.</h3>
     * @param placement the move that was made
     * @param duration  the time taken to make the move (in seconds or milliseconds)
     */
    public void saveMove(Placement placement, int duration) {
        durationList.add(duration);
        Move move = new Move(placement, duration);
        moves.add(move);
    }
    public List<Integer> getDurationList() {
        return durationList;
    }

    public List<Move> getMoves() {
        return moves;
    }
}
