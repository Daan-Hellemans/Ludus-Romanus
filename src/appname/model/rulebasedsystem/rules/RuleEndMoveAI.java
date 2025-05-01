package appname.model.rulebasedsystem.rules;
import appname.model.Board;
import appname.model.Move;
import appname.model.Piece;
import appname.model.Pos;
import appname.model.rulebasedsystem.facts.FactsHandler;

/**
 * <h3>A rule that defines a basic AI behavior to capture an opponent's piece if possible.</h3>
 * <h4>This rule checks the board to identify opportunities for the AI to capture an opponent's piece (0, 2). It looks for a scenario where an AI piece can move into a position that would trap an opponent's piece between two AI pieces, completing a capture. If such a move is found, the AI moves its piece, captures the opponent's piece, and the board state is updated.</h4>
 */
public class RuleEndMoveAI extends Rule {

    /**
     * <h3>Executes the rule that attempts to capture an opponent piece.</h3>
     * <h4>The method scans the entire board for opponent pieces that are adjacent to an AI piece. It then checks whether there's an empty space on the opposite side of the opponent piece where an AI piece can move to perform a capture. If such a move exists and the path is clear, the AI makes the move, performs the capture, and updates the board.</h4>
     * @param factsHandler The handler for current fact states
     * @param board The current game board state
     * @return true if a capturing move was successfully made, false otherwise.
     */
    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece opponentPiece = board.getBoard()[x][y];
                if (opponentPiece != null && (opponentPiece.getOwner() == 0 || opponentPiece.getOwner() == 2)) {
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
                                            if (aiPiece != null && aiPiece.getOwner() == 1) {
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

        return false;
    }
}
