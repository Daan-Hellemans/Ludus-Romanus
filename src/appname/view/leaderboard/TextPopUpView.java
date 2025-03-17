package appname.view.leaderboard;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TextPopUpView extends Stage {
    private TextArea textArea;
    private Button closeButton;

    public TextPopUpView() {
        this.initModality(Modality.APPLICATION_MODAL);
        this.setTitle("Enter Text");

        textArea = new TextArea();
        closeButton = new Button("Close");

        VBox layout = new VBox(10, textArea, closeButton);
        Scene scene = new Scene(layout, 300, 200);

        this.setScene(scene);
    }

    public TextArea getTextArea() {
        return textArea;
    }

    public Button getCloseButton() {
        return closeButton;
    }
    public String getText() {
        return textArea.getText();
    }
}