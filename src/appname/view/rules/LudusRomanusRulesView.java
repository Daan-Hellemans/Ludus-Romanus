package appname.view.rules;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

public class LudusRomanusRulesView extends BorderPane {
    private Button back;

    public LudusRomanusRulesView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        back = new Button("MAIN MENU");
        back.setStyle("-fx-font-family: '" + customFont.getName() + "';");

    }

    private void layoutNodes() {
        setBottom(back);
        setAlignment(back, Pos.BOTTOM_CENTER);
    }
    Button getButton(){
        return back;
    }
}
