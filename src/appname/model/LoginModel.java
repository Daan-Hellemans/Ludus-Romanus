package appname.model;

/**
 * <h3>Handles the player's login information, including validation and storage of the player's name.</h3>
 */
public class LoginModel {
    private String playerName;

    /**
     * <h3>Checks the player name to ensure it is not null or empty.</h3>
     * @param name The player name
     * @return true if the name is valid, false if it is not.
     */
    public boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    /**
     * <h3>Sets the player's name.</h3>
     * @param name The name
     */
    public void setPlayerName(String name) {
        this.playerName = name;
    }

    /**
     * <h3>Retrieves the player's name.</h3>
     * @return The player's name.
     */
    public String getPlayerName() {
        return playerName;
    }
}

