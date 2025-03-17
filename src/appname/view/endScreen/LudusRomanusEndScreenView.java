package appname.view.endScreen;

import appname.model.DataBase;
import appname.model.EndScreenDataBase;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;

public class LudusRomanusEndScreenView extends BorderPane {
    private TextArea endScreenText;
    private Button next;

    public LudusRomanusEndScreenView() {
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes() {
        DataBase.getConnection();
        EndScreenDataBase end = new EndScreenDataBase();
        next = new Button("Next");
        endScreenText = new TextArea(end.endScreen(1));
        endScreenText.setEditable(false);
        endScreenText.setWrapText(true);
        endScreenText.setStyle("-fx-background-color: rgba(255,255,255,0); " +
                "-fx-control-inner-background: #fff5de; " +
                "-fx-border-color: rgba(255,255,255,0); " +
                "-fx-text-fill: #ed21cd;"+
                "-fx-font-weight: bold;"+
                "-fx-font-style: italic;"+
                "-fx-font-size: 20px;"+
                "-fx-padding: 100px;");

    }
    private void layoutNodes() {
        setCenter(endScreenText);
        setBottom(next);
        setAlignment(next, Pos.BOTTOM_CENTER);

    }
    public TextArea getEndScreenText() {
        return endScreenText;
    }
    public Button getNext() {
        return next;
    }


}
