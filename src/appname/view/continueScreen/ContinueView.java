package appname.view.continueScreen;


import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;

public class ContinueView extends BorderPane {
    private TextArea continueScreenText;
    private Button continueButton;

    public ContinueView() {
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes() {

    }
    private void layoutNodes() {
        setCenter(continueScreenText);
        setBottom(continueButton);
        setAlignment(continueButton, Pos.BOTTOM_CENTER);
    }
}
