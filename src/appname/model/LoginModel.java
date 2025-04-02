package appname.model;

public class LoginModel {
    private String playerName;

    public boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public void setPlayerName(String name) {
        this.playerName = name;
    }

    public String getPlayerName() {
        return playerName;
    }
}

