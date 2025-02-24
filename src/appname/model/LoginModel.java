package appname.model;

public class LoginModel {
    private String username;
    private String selectedPlayer;

    public void setCurrentUser(String username, String selectedPlayer) {
        this.username = username;
        this.selectedPlayer = selectedPlayer;
    }

    public String getUsername() {
        return username;
    }

    public String getSelectedPlayer() {
        return selectedPlayer;
    }
}
