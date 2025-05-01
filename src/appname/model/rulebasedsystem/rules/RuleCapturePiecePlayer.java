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
 * <h3>A rule that allows the AI to react defensively when one of its pieces is in danger of being captured.</h3>
 * <h4>This rule scans the board to find AI pieces (owner 1) that are threatened by an opponent's potential capture move. If a piece is in danger, the rule evaluates all possible legal moves for that piece to find a "safe" position where it is no longer under immediate threat. If multiple safe positions are found, one is chosen at random.</h4>
 */
public class RuleCapturePiecePlayer extends Rule {

    /**
     * <h3>Executes the defensive rule for the AI player.</h3>
     * <h4>The method identifies AI-controlled pieces that are in danger of being captured. For each endangered piece, it looks for legal moves to escape danger. A move is considered safe if the destination position does not leave the piece immediately threatened again. If a safe move is found, the piece is moved, and the game board is updated accordingly.</h4>
     * @param factsHandler The handler for current fact states
     * @param board The current game board state.
     * @return true if a defensive move was made, false otherwise.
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