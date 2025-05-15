package appname.model.rulebasedsystem.rules;
import appname.model.*;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <h3>This rule governs the AI's behavior when it attempts to capture an opponent's piece. The AI checks for adjacent empty spaces to an opponent's piece and attempts to move towards them if possible. The rule ensures that the AI can only move its pieces into valid spaces where the path is clear and the destination is unoccupied.</h3>
 * <h4>The action is executed by iterating over the board, finding the opponent's pieces, and checking for possible valid moves. If a valid move is found, a random move is selected and executed.</h4>
 */
public class RuleStartCapturePieceAI extends Rule {

    /**
     * <h3>Executes the rule's action to make the AI attempt to start capturing an opponent's piece. The method will iterate through the board, check if the AI can move adjacent to an opponent's piece, and make a move to that space if possible.</h3>
     * <h4>It looks for all opponent's pieces and tries to move to an adjacent empty space. For each valid move, the AI will attempt to clear a path and execute the move. If successful, the AI will execute the move and check if any pieces are surrounded.</h4>
     *
     * @param factsHandler The facts handler that holds all game facts
     * @param board        The game board representing the current state of the game
     * @return true if the AI successfully made a move to capture a piece, otherwise false.
     */
    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        List<Move> validMoves = new ArrayList<>();

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece opponentPiece = board.getBoard()[x][y];

                if (opponentPiece != null && opponentPiece.getOwner() == 0) {
                    for (int dir = 0; dir < 4; dir++) {
                        int adjX = x + dx[dir];
                        int adjY = y + dy[dir];

                        if (board.isInBounds(adjX, adjY) && board.getBoard()[adjX][adjY] == null) {

                            boolean surrounded = false;

                            if (board.isInBounds(adjX - 1, adjY) && board.isInBounds(adjX + 1, adjY)) {
                                Piece left = board.getBoard()[adjX - 1][adjY];
                                Piece right = board.getBoard()[adjX + 1][adjY];
                                if (left != null && right != null && left.getOwner() == 0 && right.getOwner() == 0) {
                                    surrounded = true;
                                }
                            }

                            if (board.isInBounds(adjX, adjY - 1) && board.isInBounds(adjX, adjY + 1)) {
                                Piece up = board.getBoard()[adjX][adjY - 1];
                                Piece down = board.getBoard()[adjX][adjY + 1];
                                if (up != null && down != null && (up.getOwner() == 0 || up.getOwner() == 2)&& (down.getOwner() == 0 || down.getOwner() == 2)) {
                                    surrounded = true;
                                }
                            }

                            if (surrounded) {
                                continue;
                            }

                            for (int i = 0; i < 8; i++) {
                                for (int j = 0; j < 8; j++) {
                                    Piece aiPiece = board.getBoard()[i][j];

                                    if (aiPiece != null && aiPiece.getOwner() == 1) {
                                        if (board.isPathClear(i, j, adjX, adjY)) {
                                            validMoves.add(new Move(new Placement(new Pos(i, j), new Pos(adjX, adjY)), 0));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (!validMoves.isEmpty()) {
            Random random = new Random();
            Move chosenMove = validMoves.get(random.nextInt(validMoves.size()));

            Pos startPos = chosenMove.getStartPos();
            Pos endPos = chosenMove.getEndPos();

            board.movePiece(startPos, endPos);
            board.isAnyPieceSurrounded(board.getBoard());

            return true;
        }

        return false;
    }
}