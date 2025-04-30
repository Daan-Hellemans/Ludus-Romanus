package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.Move;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;

public class RulesHandler {
    List<Rule> rules;

    /**
     * Order of the rules:
     * 1. if the AI can end the game
     *    -> the AI makes this move
     * 2. if the player can end the game in their next move
     *    -> the AI blocks that move if it can
     * 3. if the AI can capture a piece
     *    -> the AI makes this move to capture the piece
     * 4. if the player can capture a piece in their next move
     *     -> the AI makes a move to block this capture if it can
     * 5. if the AI can make a move to end up next to an opposing piece
     *    -> the AI makes this move
     * 6. if the AI can't make a move to end up next to an opposing piece
     *    -> the AI makes random move
     */

    public RulesHandler() {
        rules.add(1,new RuleEndMovePlayer());
        rules.add(1,new RuleCapturePieceAI());
        rules.add(1,new RuleEndMoveAI());
        rules.add(1,new RuleCapturePiecePlayer());
        rules.add(1,new RuleStartCapturePieceAI());
        rules.add(1,new RuleRandomMove());
    }
    public boolean checkConditionRule(int value, FactsHandler facts) {
        return true;
    }
    public int numberOfRules() {
        return rules.size();
    }
    public boolean fireActionRule(int value, FactsHandler facts, Board board, Move move) {
        return true;
    }

}
