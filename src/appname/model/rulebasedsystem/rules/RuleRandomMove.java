package appname.model.rulebasedsystem.rules;

import appname.model.*;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <h3>RuleRandomMove &ndash; last-resort fallback.</h3>
 *
 * <h4>
 *     Generates every rook-style move for each AI pawn and executes one at
 *     random. Ensures the AI always makes <em>some</em> legal move even when
 *     no tactical rule fires.
 * </h4>
 */
public class RuleRandomMove extends Rule {

    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {

        int len = board.getBoardLength();
        int hei = board.getBoardHeight();
        List<Move> all = new ArrayList<>();

        int[] dx={0,1,0,-1}, dy={-1,0,1,0};

        for (int x = 0; x < len; x++) {
            for (int y = 0; y < hei; y++) {
                Piece ai = board.getPiece(x, y);
                if (ai == null || ai.getOwner() != 1) continue;

                for (int d = 0; d < 4; d++) {
                    int nx = x + dx[d], ny = y + dy[d];
                    while (board.isInBounds(nx, ny) && board.getPiece(nx, ny) == null) {
                        all.add(new Move(
                                new Placement(new Pos(x, y), new Pos(nx, ny)), 0));
                        nx += dx[d];
                        ny += dy[d];
                    }
                }
            }
        }
        if (all.isEmpty()) return false;

        Move pick = all.get(new Random().nextInt(all.size()));
        board.movePiece(pick.getStartPos(), pick.getEndPos());
        return true;
    }
    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return factsHandler.getFacts().contains(FactValues.RANDOMMOVE);
    }
}
