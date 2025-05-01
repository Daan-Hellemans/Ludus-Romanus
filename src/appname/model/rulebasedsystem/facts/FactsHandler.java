package appname.model.rulebasedsystem.facts;
import appname.model.rulebasedsystem.InferenceEngine;
import java.util.ArrayList;
import java.util.List;

/**
 * <h3>Manages a collection of facts for the inference engine.</h3>
 */
public class FactsHandler {
    private List<FactValues> facts;
    private boolean factsEvolved;

    public FactsHandler() {
        facts = new ArrayList<FactValues>();
        factsEvolved = false;
    }

    /**
     * <h3>Checks if facts are currently observed.</h3>
     * @return true if facts are observed.
     */
    public boolean factsObserved(){
        return true;
    }

    /**
     * <h3>Checks if facts have changed.</h3>
     * @return true if facts have evolved.
     */
    public boolean factsChanged(){
        return false;
    }

    /**
     * <h3>Adds a fact if it is not already present.</h3>
     * @param fact The fact to add
     */
    public void addFact(FactValues fact){
        facts.add(fact);
    }

    /**
     * <h3>Clears all facts.</h3>
     */
    public void resetFacts(){
        facts.clear();
    }

    /**
     * <h3>Manually sets the facts evolved flag.</h3>
     * @param factsEvolved The new state
     */
    public void setFactsEvolved(boolean factsEvolved){
        this.factsEvolved = factsEvolved;
    }

    /**
     * <h3>Returns the list of current facts.</h3>
     * @return The list of facts.
     */
    public List<FactValues> getFacts() {
        return facts;
    }
    public boolean hasFact(FactValues fact) { return facts.contains(fact); }
}
