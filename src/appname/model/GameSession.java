package appname.model;

import javax.swing.text.View;
import java.util.List;

public class GameSession {
    private int gameId;
    private Board gameBoard;
    private Player player;
    private boolean gameState;
    private long startTime;
    private long endTime;
    private List<Move> moves;
    private Game game;


    public GameSession(int gameId, Player player, Board gameBoard, boolean gameState, long startTime, long endTime, List<Move> moves, Game game) {
        this.gameId = gameId;
        this.player = player;
        this.gameBoard = gameBoard;
        this.gameState = gameState;
        this.startTime = startTime;
        this.endTime = endTime;
        this.moves = moves;
        this.game = game;
    }

    public void play() {


    }

   // Only Placement place in UML?? Do we need it to add Pos argument to Game processMove method then?
    public void makeMove(Placement place) {
        game.processMove(place);
    }

    //Prev. version below

    /*
       // Only Placement place in UML?? Do we need it to add Pos argument to Game processMove method then?
    public void makeMove(Piece piece, Pos pos) {
        game.processMove(piece, pos);
    }
     */

    // what duration for?
    public void saveMove(Placement place,int duration) {
        Move move = new Move(duration, place);
        moves.add(move);
    }
}
