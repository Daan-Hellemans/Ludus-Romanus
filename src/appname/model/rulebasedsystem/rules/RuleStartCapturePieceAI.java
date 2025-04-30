package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.Move;
import appname.model.rulebasedsystem.facts.FactsHandler;

public class RuleStartCapturePieceAI extends Rule{


    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return true;

    }
    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board, Move move) {
        return true;
    }
}
