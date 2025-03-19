package appname.view.endScreen;

import appname.model.DataBase;
import appname.model.EndScreenDataBase;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

public class LudusRomanusEndScreenView extends BorderPane {
    private TextArea endScreenText;
    private Button next;

    public LudusRomanusEndScreenView() {
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        DataBase.getConnection();
        EndScreenDataBase end = new EndScreenDataBase();
        next = new Button("Next");
        next.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        endScreenText = new TextArea(end.endScreen(1));
        endScreenText.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        endScreenText.setEditable(false);
        endScreenText.setWrapText(true);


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



