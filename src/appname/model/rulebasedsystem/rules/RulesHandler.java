package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.Move;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;

public class RulesHandler {
    List<Rule> rules = new ArrayList<>();

    /**
     * <h4>Order of the rules:</h4>
     * <ol>1. if the AI can end the game
     *    -> the AI makes this move</ol>
     * <ol>2. if the player can end the game in their next move
     *    -> the AI blocks that move if it can</ol>
     * <ol>3. if the AI can capture a piece
     *    -> the AI makes this move to capture the piece</ol>
     * <ol>4. if the player can capture a piece in their next move
     *     -> the AI makes a move to block this capture if it can</ol>
     * <ol>5. if the AI can make a move to end up next to an opposing piece
     *    -> the AI makes this move</ol>
     * <ol>6. if the AI can't make a move to end up next to an opposing piece
     *    -> the AI makes random move</ol>
     */

    public RulesHandler() {
        rules.add(0,new RuleEndMovePlayer());
        rules.add(1,new RuleCapturePieceAI());
        rules.add(2,new RuleEndMoveAI());
        rules.add(3,new RuleCapturePiecePlayer());
        rules.add(4,new RuleStartCapturePieceAI());
        rules.add(5,new RuleRandomMove());
    }

    /**
     * <h3>Check if a condition is met to trigger a specific rule.</h3>
     * @param index The value that determines the rule condition
     * @param facts The facts handler for the current game state
     * @return boolean indicating if the rule condition is met.
     */
    public boolean checkConditionRule(int index, FactsHandler facts) {
        return rules.get(index).conditionRule(facts);
    }

    /**
     * <h3>Get the number of rules currently handled by the system.</h3>
     * @return The number of rules.
     */
    public int numberOfRules() {
        return rules.size();
    }

    /**
     * <h3>Fire an action based on a given rule's conditions.</h3>
     * @param value The value that determines if a rule should fire
     * @param facts The facts handler to check the current game state
     * @param board The current game board
     * @return true if an action was performed, false otherwise.
     */
    public boolean fireActionRule(int value, FactsHandler facts, Board board) {
        return rules.get(value).actionRule(facts, board);
    }

}
