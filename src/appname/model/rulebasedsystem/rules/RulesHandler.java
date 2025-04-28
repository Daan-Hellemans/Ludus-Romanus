package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.Move;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;

public class RulesHandler {
    List<Rule> rules;
    public RulesHandler() {
        rules = new ArrayList<Rule>();
    }
    public boolean checkConditionRule(int value, FactsHandler facts) {
        return true;
    }
    public int numberOfRules() {
        return 0;
    }
    public boolean fireActionRule(int value, FactsHandler facts, Board board, Move move) {
        return true;
    }

}
