package appname.model;

/**
 * <h3>Represents a human player in the game, with a name and an ID.</h3>
 */
public class Human extends Player{
    private String playerName;
    private int playerID;

    /**
     * <h3>Constructs a new Human player with the specified name and ID.</h3>
     * @param playerName The name of the human player
     * @param playerID   The unique ID of the player
     */
    public Human(String playerName, int playerID) {
        super("How to get input name?");
        this.playerName = playerName;
        this.playerID = playerID;
    }
}
