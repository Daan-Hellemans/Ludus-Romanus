package appname.view.login;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class LudusRomanusLoginView extends BorderPane {
    private TextField name;
    private Label label;
    private ComboBox<String> players;
    private Button loginButton, backButton;
    private LoginPresenter presenter;

    public LudusRomanusLoginView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        label = new Label("Enter Name:");
        name = new TextField();
        name.setEditable(true);

        players = new ComboBox<>();
        ObservableList<String> playersList = FXCollections.observableArrayList(
                "Denis", "Shaheer", "Alexandra", "Daan"
        );
        players.setItems(playersList);
        players.getSelectionModel().select(0);

        loginButton = new Button("Login");
        loginButton.setOnAction(e -> {
            if (presenter != null) {
                presenter.onLoginButtonClicked(name.getText(), players.getValue());
            }
        });

        backButton = new Button("Back");

    }

    private void layoutNodes() {
        VBox formLayout = new VBox(10, label, name, players, loginButton, backButton);
        formLayout.setAlignment(Pos.CENTER);
        formLayout.setPadding(new Insets(20));

        setCenter(formLayout);
    }

    public void setPresenter(LoginPresenter presenter) {
        this.presenter = presenter;
    }

    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.showAndWait();
    }

    public Button getBackButton() {
        return backButton;
    }
}
