package appname.model.rulebasedsystem.rules;

import appname.model.*;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

/**
 * <h3>RuleEndMovePlayer &ndash; block the player&rsquo;s winning capture.</h3>
 *
 * <h4>
 *     When {@link Board#endMovePlayerPossible()} is {@code true} the rule
 *     searches for <em>any</em> legal slide that prevents the player from
 *     finishing the game in the next move.
 * </h4>
 */
public class RuleEndMovePlayer extends Rule {

    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {

        if (!board.endMovePlayerPossible()) return false;

        int len = board.getBoardLength();
        int hei = board.getBoardHeight();

        for (int sx = 0; sx < len; sx++) {
            for (int sy = 0; sy < hei; sy++) {
                Piece ai = board.getPiece(sx, sy);
                if (ai == null || ai.getOwner() != 1) continue;

                for (int tx = 0; tx < len; tx++) {
                    for (int ty = 0; ty < hei; ty++) {
                        if (board.getPiece(tx, ty) != null) continue;
                        if (!board.isPathClear(sx, sy, tx, ty)) continue;

                        board.movePiece(new Pos(sx, sy), new Pos(tx, ty));
                        return true;
                    }
                }
            }
        }
        return false;
    }
    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return factsHandler.getFacts().contains(FactValues.ENDMOVEPLAYER);
    }
}
