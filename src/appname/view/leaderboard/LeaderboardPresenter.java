package appname.view.leaderboard;

import appname.model.ModelName;
import appname.view.login.LudusRomanusLoginView;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class LeaderboardPresenter {

    private final ModelName model;
    private final Stage stage;
    private final LudusRomanusLeaderboardView view;
    public LeaderboardPresenter(ModelName model, Stage stage, LudusRomanusLeaderboardView view) {
        this.model = model;
        this.stage = stage;
        this.view = view;
        addEventHandlers();
        updateView();


    }

    private void addEventHandlers() {
        if(view != null) {
            view.getPlayerName().setOnAction(event -> {
                filterName();

            });
            view.getLosses().setOnAction(event -> {
                filterLosses();

            });
            view.getWins().setOnAction(event -> {
                filterWins();

            });
            view.getWinRate().setOnAction(event -> {
                filterWinRate();
            });
            view.getAverageMoveCount().setOnAction(event -> {
                filterMoveCount();
            });
            view.getAverageTurnDuration().setOnAction(event -> {
               filterTurnDuration();
            });
        }


    }
    private void updateView() {/* fills view*/}

    private void filterName(){


    }
    private void filterLosses(){

    }
    private void filterWins(){

    }
    private void filterWinRate(){

    }
    private void filterMoveCount(){

    }
    private void filterTurnDuration(){

    }


}
