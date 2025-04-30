package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.Model;
import appname.model.Move;
import appname.model.rulebasedsystem.facts.FactsHandler;

public abstract class Rule {


    public boolean conditionRule(FactsHandler factsHandler) {
        return true;

    }
    public boolean actionRule(FactsHandler factsHandler, Board board, Move move) {
        return true;
    }

}
