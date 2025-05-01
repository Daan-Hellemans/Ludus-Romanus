package appname.model.rulebasedsystem.facts;

import appname.model.rulebasedsystem.InferenceEngine;

import java.util.ArrayList;
import java.util.List;

public class FactsHandler {
    private List<FactValues> facts;
    private boolean factsEvolved;
    public FactsHandler() {
        facts = new ArrayList<FactValues>();
        factsEvolved = false;
    }
    public boolean factsObserved(){
        return true;
    }
    public boolean factsChanged(){
        return false;
    }
    public void addFact(FactValues fact){

    }
    public void removeFact(FactValues fact){

    }
    public boolean factAvailable(FactValues fact){
        return true;
    }
    public void resetFacts(){
        facts.clear();
    }
    public void setFactsEvolved(boolean factsEvolved){
        this.factsEvolved = factsEvolved;
    }

    public List<FactValues> getFacts() {
        return facts;
    }



}
