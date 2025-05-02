package appname.model.rulebasedsystem.rules;
import appname.model.*;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <h3>A rule that allows the AI to capture an opponent's piece if a valid move exists.</h3>
 * <h4>This rule scans the game board to find opponent pieces (owner 0 or 2) and checks if any AI-controlled piece (1, 3) can legally move to a position that would capture the opponent piece.</h4>
 */
public class RuleCapturePieceAI extends Rule {

    /**
     * <h3>Executes the capture rule for the AI player.</h3>
     * <h4>The method iterates over all board positions to identify opponent pieces and checks the four directions (up, down, left, right) for adjacent AI pieces. If an AI piece is found adjacent to an opponent piece, it looks for a valid empty space on the opposite side to complete a capture. If a valid move is possible and the path is clear, the AI piece is moved, and surrounding pieces are evaluated for captures.</h4>
     *
     * @param factsHandler The handler for current fact states
     * @param board        the current game board state
     * @return true if a capture was made, false otherwise.
     */
    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece opponentPiece = board.getBoard()[x][y];
                if (opponentPiece != null && opponentPiece.getOwner() == 0) {
                    for (int dir = 0; dir < 4; dir++) {
                        int adjX = x + dx[dir];
                        int adjY = y + dy[dir];

                        if (board.isInBounds(adjX, adjY)) {
                            Piece adjPiece = board.getBoard()[adjX][adjY];

                            if (adjPiece != null && (adjPiece.getOwner() == 1 || adjPiece.getOwner() == 3)) {
                                int oppX = x - dx[dir];
                                int oppY = y - dy[dir];

                                if (board.isInBounds(oppX, oppY) && board.getBoard()[oppX][oppY] == null) {
                                    for (int i = 0; i < 8; i++) {
                                        for (int j = 0; j < 8; j++) {
                                            Piece aiPiece = board.getBoard()[i][j];
                                            if (aiPiece != null && (aiPiece.getOwner() == 1 || aiPiece.getOwner() == 3)) {
                                                if (board.isPathClear(i, j, oppX, oppY)) {
                                                    int capturedX = x;
                                                    int capturedY = y;

                                                    board.movePiece(new Pos(i, j), new Pos(oppX, oppY));
                                                    board.isAnyPieceSurrounded(board.getBoard());
                                                    board.removePiece(capturedX, capturedY);

                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        RuleRandomMove ruleRandomMove = new RuleRandomMove();
        return ruleRandomMove.actionRule(factsHandler, board);
    }
}