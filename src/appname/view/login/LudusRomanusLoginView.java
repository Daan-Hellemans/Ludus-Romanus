package appname.view.login;

import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import appname.model.Model;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LudusRomanusLoginView extends BorderPane {
    private TextField nameField;
    private Label label;
    private ComboBox<String> playersDropdown;
    private Button loginButton, backButton;
    private LoginPresenter presenter;
    private Stage primaryStage;

    public LudusRomanusLoginView() {
        this.primaryStage = primaryStage; // Store stage reference
        initialiseNodes();
        layoutNodes();
        setupEventHandlers();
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
        playersDropdown.getSelectionModel().select(null); // No default selection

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

    private void setupEventHandlers() {
        loginButton.setOnAction(e -> handleLogin());
        backButton.setOnAction(e -> handleBack()); // Add back button event
    }

    private void handleLogin() {
        String typedName = nameField.getText().trim();
        String selectedPlayer = playersDropdown.getValue();

        String finalName = !typedName.isEmpty() ? typedName : selectedPlayer;

        if (finalName == null || finalName.isEmpty()) {
            showError("Please enter a name or select one from the list.");
            return;
        }

        if (presenter != null) {
            presenter.addEventHandlers(finalName);
        } else {
            showError("No presenter attached!");
        }
    }

    private void handleBack() {
        // Navigate back to Main Menu
        LudusRomanusMainMenuView mainMenuView = new LudusRomanusMainMenuView();
        new MenuPresenter(new Model(), mainMenuView, primaryStage);

        Scene mainMenuScene = new Scene(mainMenuView);
        primaryStage.setScene(mainMenuScene);
    }

    public void setPresenter(LoginPresenter presenter) {
        this.presenter = presenter;
    }

    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.showAndWait();
    }

    public Button getButton() {
        return backButton;
    }
}


