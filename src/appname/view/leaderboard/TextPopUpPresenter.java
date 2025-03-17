package appname.view.leaderboard;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class TextPopUpPresenter {
    private TextPopUpView textPopUpView;

    public TextPopUpPresenter(TextPopUpView textPopUpView) {
        this.textPopUpView = textPopUpView;
        addEventHandlers();
    }
    public void addEventHandlers(){
        textPopUpView.getCloseButton().setDisable(true);

        textPopUpView.getTextArea().textProperty().addListener((observable, oldValue, newValue) -> {
            textPopUpView.getCloseButton().setDisable(newValue.trim().isEmpty());
        });
        textPopUpView.getCloseButton().setOnAction(e -> {
            if (!textPopUpView.getTextArea().getText().trim().isEmpty()) {
                textPopUpView.close();
            } else {
                showWarning();
            }
        });
    }
    private void showWarning() {
        Alert alert = new Alert(Alert.AlertType.WARNING, "Text field cannot be empty!", ButtonType.OK);
        alert.showAndWait();
    }
}