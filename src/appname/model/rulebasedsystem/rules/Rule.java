package appname.model.rulebasedsystem.rules;
import appname.model.Board;
import appname.model.Model;
import appname.model.Move;
import appname.model.rulebasedsystem.facts.FactsHandler;

/**
 * <h3>Abstract base class for all rules in the rule-based system.</h3>
 */
public abstract class Rule {

    /**
     * <h3>Applies the rule's logic based on the current facts and board state.</h3>
     * @param factsHandler The handler containing all current facts
     * @param board The current game board
     * @return true if the rule was successfully applied.
     */
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        return true;
    }
}
