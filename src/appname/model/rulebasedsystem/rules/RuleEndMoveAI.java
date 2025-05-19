package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

/**
 * <h3>RuleEndMoveAI &ndash; win immediately if possible.</h3>
 *
 * <h4>
 *     Delegates to {@link Board#endMoveAIPossible()}.
 *     If the helper returns {@code true} the rule calls
 *     {@link RuleCapturePieceAI} to perform the final capture.
 * </h4>
 */
public class RuleEndMoveAI extends Rule {

    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        if (!board.endMoveAIPossible()) return false;
        return new RuleCapturePieceAI().actionRule(factsHandler, board);
    }
    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return factsHandler.getFacts().contains(FactValues.ENDMOVEAI);
    }
}
