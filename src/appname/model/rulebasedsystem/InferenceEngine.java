package appname.model.rulebasedsystem;
import appname.model.Board;
import appname.model.Piece;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;
import appname.model.rulebasedsystem.rules.*;

/**
 * <h3>Responsible for applying a set of predefined rules to the game board and making decisions based on observed facts.It processes the facts about the game state and fires the appropriate rules in response to those facts.</h3>
 * <h4>The engine uses an iterative process to evaluate conditions for each rule, firing the corresponding actions if the conditions are met. It continues applying the rules until one is successfully fired, or it falls back to a random move if no other action is possible.</h4>
 */
public class InferenceEngine {
    private boolean ruleFired;
    private FactsHandler currentFacts = new FactsHandler();
    private RulesHandler currentRules;

    /**
     * <h3>Applies the rules to the board based on the current facts. This method iterates through the available rules, checking each one for conditions and firing the corresponding action if applicable. If no rule is fired, a random move is triggered.</h3>
     * <h4>The process is iterative, running until a rule is fired or all the rules have been evaluated.</h4>
     * @param board The game board to evaluate and apply the rules to
     */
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


    /**
     * <h3>Determines the facts based on the current state of the board.</h3>
     * <h4>This method evaluates different conditions on the board to set the relevant facts and fire appropriate rules. Each condition corresponds to a potential game action. The method also calls the relevant rule actions based on the determined facts.</h4>
     * @param board The game board whose current state is evaluated to determine facts
     */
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
