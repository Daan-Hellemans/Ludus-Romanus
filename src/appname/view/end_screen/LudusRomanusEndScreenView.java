package appname.view.end_screen;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;

public class LudusRomanusEndScreenView extends BorderPane {
    private Text endScreenText;

    public LudusRomanusEndScreenView() {
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes() {
        endScreenText = new Text("End Screen");

    }
    private void layoutNodes() {
        StackPane root = new StackPane();
        root.getChildren().add(endScreenText);


    }

}
