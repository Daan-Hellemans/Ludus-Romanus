package appname.model.rulebasedsystem.rules;
import appname.model.Board;
import appname.model.Move;
import appname.model.Piece;
import appname.model.Pos;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <h3>A rule that performs a random valid move for the AI when no other strategic moves are available.</h3>
 * <h4>This rule selects a random AI-controlled piece and attempts to move it to a random adjacent empty square. If the selected piece has no valid moves, the rule retries by picking another random piece until a valid move is made or no pieces are available.</h4>
 */
public class RuleRandomMove extends Rule{

    /**
     * <h3>Executes a random move for the AI by selecting a random piece and moving it to a random adjacent valid square.</h3>
     * <h4>The method first gathers all AI-controlled pieces. It selects one at random and checks the four adjacent squares (up, down, left, right) for possible moves. If no moves are available for the chosen piece, the rule tries again recursively by selecting another piece. If no AI pieces have valid moves, the method returns false. </h4>
     * @param factsHandler The handler for fact states
     * @param board The current game board state
     * @return true if a move was successfully made, false if no valid moves are available.
     */
    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        Random random = new Random();

        List<Pos> validMoves = new ArrayList<>();
        List<Pos> aiPieces = new ArrayList<>();

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece aiPiece = board.getBoard()[x][y];

                if (aiPiece != null && aiPiece.getOwner() == 1) {
                    aiPieces.add(new Pos(x, y));
                }
            }
        }

        if (aiPieces.isEmpty()) {
            return false;
        }

        Pos selectedPiecePos = aiPieces.get(random.nextInt(aiPieces.size()));

        int pieceX = selectedPiecePos.getPosX();
        int pieceY = selectedPiecePos.getPosY();

        List<Pos> possibleMoves = new ArrayList<>();

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int dir = 0; dir < 4; dir++) {
            int newX = pieceX + dx[dir];
            int newY = pieceY + dy[dir];

            if (board.isInBounds(newX, newY) && board.getBoard()[newX][newY] == null) {
                possibleMoves.add(new Pos(newX, newY));
            }
        }

        if (possibleMoves.isEmpty()) {
            RuleRandomMove randomMoveRule = new RuleRandomMove();
            return randomMoveRule.actionRule(factsHandler, board);
        }

        Pos chosenMove = possibleMoves.get(random.nextInt(possibleMoves.size()));

        board.movePiece(new Pos(pieceX, pieceY), chosenMove);


        return true;
    }
}
