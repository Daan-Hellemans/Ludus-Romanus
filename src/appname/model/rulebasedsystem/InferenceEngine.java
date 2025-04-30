package appname.model.rulebasedsystem;

import appname.model.Board;
import appname.model.Move;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;
import appname.model.rulebasedsystem.rules.Rule;
import appname.model.rulebasedsystem.rules.RulesHandler;

import java.util.List;

public class InferenceEngine {
    private boolean ruleFired;
    private FactsHandler currentFacts;
    private RulesHandler currentRules;

    public void applyRules(Board board) {
        if(currentFacts.factsObserved()){
            ruleFired = false;
            int i;
            do {
                currentFacts.setFactsEvolved(true);
                i = 0;
                while(i<currentRules.numberOfRules() && !ruleFired && !currentFacts.factsChanged()){
                    if(currentRules.checkConditionRule(i,currentFacts)){
                        ruleFired = currentRules.fireActionRule(i,currentFacts,board);
                    }
                    i++;

                }
            }
            while(i<currentRules.numberOfRules() && !ruleFired);
                if(!ruleFired){
                    System.out.println("No rules were fired!!");
                    currentRules.fireActionRule(5,currentFacts,board);

                }

            }
        else{
            currentRules.fireActionRule(5,currentFacts,board);

        }

        }

    public void determineFacts(Board board){
        currentFacts.resetFacts();
        currentFacts.setFactsEvolved(false);

        if(board.endMoveAIPossible()){
            currentFacts.addFact(FactValues.ENDMOVEAI);

        }
        if(board.endMovePlayerPossible()){
            currentFacts.addFact(FactValues.ENDMOVEPLAYER);
        }
        if(board.capturePieceAIPossible()){
            currentFacts.addFact(FactValues.CAPTUREPIECEAI);
        }
        if(board.capturePiecePlayerPossible()){
            currentFacts.addFact(FactValues.CAPTUREPIECEPLAYER);
        }
        if(board.startCaptureAIPossible()){
            currentFacts.addFact(FactValues.STARTCAPTUREPIECEAI);
        }
        if(board.noSignificantMoveAIPossible()){
            currentFacts.addFact(FactValues.RANDOMMOVE);
        }

    }

}
