package appname.view.login;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class LudusRomanusLoginView extends BorderPane {
    TextField nameField;
    Label label;
    ComboBox<String> playersDropdown;
    Button loginButton, backButton;

    public LudusRomanusLoginView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);
        label = new Label("Enter Name or Select from List:");
        label.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        nameField = new TextField();
        nameField.setMaxWidth(250);
        nameField.setPromptText("Type your name...");
        nameField.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        playersDropdown = new ComboBox<>();
        playersDropdown.setPromptText("select player");
        playersDropdown.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        ObservableList<String> playersList = FXCollections.observableArrayList(
                "Alexandra", "Daan", "Deniss", "Shaheer"
        );
        playersDropdown.setItems(playersList);

        loginButton = new Button("Login");
        loginButton.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        backButton = new Button("Main Menu");
        backButton.setStyle("-fx-font-family: '" + customFont.getName() + "';");
    }

    private void layoutNodes() {
        VBox formLayout = new VBox(10, label, nameField, playersDropdown, loginButton, backButton);
        formLayout.setAlignment(Pos.CENTER);
        formLayout.setPadding(new Insets(20));
        setCenter(formLayout);
    }

    // Package-private getters for Presenter access
    TextField getNameField() { return nameField; }
    ComboBox<String> getPlayersDropdown() { return playersDropdown; }
    Button getLoginButton() { return loginButton; }
    Button getBackButton() { return backButton; }

    void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.showAndWait();
    }
}
