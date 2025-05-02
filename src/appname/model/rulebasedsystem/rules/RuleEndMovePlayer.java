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
 * <h3>A rule that helps the AI defensively move its pieces out of danger when under threat.</h3>
 * <h4>This rule scans the board for AI pieces that are in immediate danger of being captured by the player. If such a piece is found, it looks for possible safe moves where the piece can move without remaining vulnerable to capture. The AI will choose a random valid safe move to execute.</h4>
 */
public class RuleEndMovePlayer extends Rule{

    /**
     * <h3>Executes the defensive rule that aims to move endangered AI pieces to safer positions.</h3>
     * <h4>The method iterates through the board looking for AI pieces that are flanked by a player piece and could be captured in the next move. For each endangered piece, it computes all possible moves that:</h4>
     * <ul>
     *     <li>Are legal (path is clear and within the board bounds)</li>
     *     <li>Do not leave the piece in a position where it can still be captured after the move</li>
     * </ul>
     * <h4>If safe moves are found, the AI randomly selects one of them and executes it.</h4>
     * @param factsHandler The handler for fact states
     * @param board The current game board state
     * @return true if a defensive move was successfully made, false otherwise.
     */
    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        Random random = new Random();

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece aiPiece = board.getBoard()[x][y];

                if (aiPiece != null && aiPiece.getOwner() == 1) {
                    boolean inDanger = false;
                    for (int dir = 0; dir < 4; dir++) {
                        int adjX = x + dx[dir];
                        int adjY = y + dy[dir];

                        if (board.isInBounds(adjX, adjY)) {
                            Piece adjPiece = board.getBoard()[adjX][adjY];

                            if (adjPiece != null && adjPiece.getOwner() == 0) {
                                int oppX = x - dx[dir];
                                int oppY = y - dy[dir];

                                if (board.isInBounds(oppX, oppY) && board.getBoard()[oppX][oppY] == null) {
                                    inDanger = true;
                                    break;
                                }
                            }
                        }
                    }

                    if (inDanger) {
                        List<Pos> safeMoves = new ArrayList<>();

                        for (int i = 0; i < 8; i++) {
                            for (int j = 0; j < 8; j++) {
                                if (board.getBoard()[i][j] == null && board.isPathClear(x, y, i, j)) {
                                    Piece[][] backup = board.copyBoard();
                                    board.movePiece(new Pos(x, y), new Pos(i, j));

                                    boolean stillInDanger = false;
                                    for (int dir = 0; dir < 4; dir++) {
                                        int adjX = i + dx[dir];
                                        int adjY = j + dy[dir];

                                        if (board.isInBounds(adjX, adjY)) {
                                            Piece adjPiece = board.getBoard()[adjX][adjY];

                                            if (adjPiece != null && adjPiece.getOwner() == 0) {
                                                int oppX = i - dx[dir];
                                                int oppY = j - dy[dir];

                                                if (board.isInBounds(oppX, oppY) && board.getBoard()[oppX][oppY] == null) {
                                                    stillInDanger = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }

                                    board.setBoard(backup);

                                    if (!stillInDanger) {
                                        safeMoves.add(new Pos(i, j));
                                    }
                                }
                            }
                        }

                        if (!safeMoves.isEmpty()) {
                            Pos chosenMove = safeMoves.get(random.nextInt(safeMoves.size()));
                            board.movePiece(new Pos(x, y), chosenMove);
                            board.isAnyPieceSurrounded(board.getBoard());

                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}