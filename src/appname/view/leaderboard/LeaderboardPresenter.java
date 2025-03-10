package appname.view.leaderboard;

import appname.model.ModelName;
import appname.view.login.LudusRomanusLoginView;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class LeaderboardPresenter {

    private final ModelName model;
    private final Stage stage;
    public LeaderboardPresenter(ModelName model, Stage stage) {
        this.model = model;
        this.stage = stage;


    }
}
