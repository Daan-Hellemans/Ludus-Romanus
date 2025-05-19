package appname.model.rulebasedsystem.rules;

import appname.model.*;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <h3>RuleStartCapturePieceAI &ndash; set-up a future capture.</h3>
 *
 * <h4>
 *     Finds an empty square directly orthogonal to a player pawn and slides an
 *     AI pawn next to it, preparing a custodian trap for the following turn.
 * </h4>
 */
public class RuleStartCapturePieceAI extends Rule {

    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {

        final int[] dx = { 0,  1, 0, -1};
        final int[] dy = {-1,  0, 1,  0};

        int len = board.getBoardLength();
        int hei = board.getBoardHeight();
        List<Move> moves = new ArrayList<>();

        for (int x = 0; x < len; x++) {
            for (int y = 0; y < hei; y++) {

                Piece enemy = board.getPiece(x, y);
                if (enemy == null || enemy.getOwner() != 0) continue;

                for (int dir = 0; dir < 4; dir++) {
                    int adjX = x + dx[dir];
                    int adjY = y + dy[dir];
                    if (!board.isInBounds(adjX, adjY)) continue;
                    if (board.getPiece(adjX, adjY) != null) continue;

                    // path-find every AI pawn to that empty square
                    for (int i = 0; i < len; i++) {
                        for (int j = 0; j < hei; j++) {
                            Piece ai = board.getPiece(i, j);
                            if (ai == null || ai.getOwner() != 1) continue;

                            if (board.isPathClear(i, j, adjX, adjY)) {
                                moves.add(new Move(
                                        new Placement(new Pos(i, j), new Pos(adjX, adjY)), 0));
                            }
                        }
                    }
                }
            }
        }
        if (moves.isEmpty()) return false;

        Move chosen = moves.get(new Random().nextInt(moves.size()));
        board.movePiece(chosen.getStartPos(), chosen.getEndPos());
        board.isAnyPieceSurrounded(board.getBoard());
        return true;
    }
    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return factsHandler.getFacts().contains(FactValues.STARTCAPTUREPIECEAI);
    }
}
