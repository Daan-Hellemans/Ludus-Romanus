package appname.view.rules;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

public class LudusRomanusRulesView extends BorderPane {
    private Button back;

    public LudusRomanusRulesView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        back = new Button("MAIN MENU");
    }

    private void layoutNodes() {
        setBottom(back);
        setAlignment(back, Pos.BOTTOM_CENTER);
    }
    Button getButton(){
        return back;
    }
}
