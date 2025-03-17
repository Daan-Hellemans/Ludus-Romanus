package appname.view.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class LudusRomanusMainMenuView extends BorderPane {
    private Button button1, button2, button3, button4, button5;
    public LudusRomanusMainMenuView() {
        initialiseNodes();
        layoutNodes();
    }


    private void initialiseNodes() {
        button1 = new Button("New Game");
        button2 = new Button("Continue");
        button3 = new Button("Game Rules");
        button4 = new Button("Leaderboard");
        button5 = new Button("END SCREEN TEST LOCATION");

    }

    private void layoutNodes() {
        VBox buttonBox = new VBox(10, button1, button2, button3, button4, button5);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20));
        setCenter(buttonBox);
    }
    public Button getPlayButton() {
        return button1;
    }
    public Button getRulesButton() {
        return button3;
    }
    public Button getLeaderboardButton() {
        return button4;
    }
    public Button getEndScreenButton() {
        return button5;
    }
}
