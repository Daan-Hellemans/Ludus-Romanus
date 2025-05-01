package appname.model.rulebasedsystem;

import appname.model.Board;
import appname.model.Piece;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;
import appname.model.rulebasedsystem.rules.*;

public class InferenceEngine {
    private boolean ruleFired;
    private FactsHandler currentFacts = new FactsHandler();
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
            System.out.println("END MOVE AI");
            RuleEndMoveAI endMoveAI = new RuleEndMoveAI();
            endMoveAI.actionRule(currentFacts,board);
            return;

        }
        if(board.endMovePlayerPossible()){
            currentFacts.addFact(FactValues.ENDMOVEPLAYER);
            System.out.println("END MOVE PLAYER");
            RuleEndMovePlayer ruleEndMovePlayer = new RuleEndMovePlayer();
            ruleEndMovePlayer.actionRule(currentFacts,board);
            return;

        }
        if(board.capturePieceAIPossible()){
            currentFacts.addFact(FactValues.CAPTUREPIECEAI);
            System.out.println("CAPTUREPIECEAI");
            RuleCapturePieceAI ruleCapturePieceAI = new RuleCapturePieceAI();
            ruleCapturePieceAI.actionRule(currentFacts,board);
            return;

        }
        if(board.capturePiecePlayerPossible()){
            currentFacts.addFact(FactValues.CAPTUREPIECEPLAYER);
            System.out.println("CAPTUREPIECEPLAYER");
            RuleCapturePiecePlayer ruleCapturePiecePlayer = new RuleCapturePiecePlayer();
            ruleCapturePiecePlayer.actionRule(currentFacts,board);
            return;
        }
        if(board.startCaptureAIPossible()){
            currentFacts.addFact(FactValues.STARTCAPTUREPIECEAI);
            System.out.println("STARTCAPTUREPIECEAI");
            RuleStartCapturePieceAI ruleStartCapturePieceAI = new RuleStartCapturePieceAI();
            ruleStartCapturePieceAI.actionRule(currentFacts,board);
            return;
        }
        if(board.noSignificantMoveAIPossible()){
            currentFacts.addFact(FactValues.RANDOMMOVE);
            System.out.println("RANDOMMOVE");
            RuleRandomMove ruleRandomMove = new RuleRandomMove();
            ruleRandomMove.actionRule(currentFacts,board);
            return;
        }

    }

}
