package appname.model;

public class Human extends Player{
    private String playerName;
    private int playerID;

    public Human(String playerName, int playerID) {
        super("How to get input name?");
        this.playerName = playerName;
        this.playerID = playerID;
    }
}
