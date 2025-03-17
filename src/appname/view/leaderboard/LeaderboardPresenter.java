package appname.view.leaderboard;

import appname.model.DataBase;
import appname.model.Leaderboard;
import appname.model.Model;
import javafx.stage.Stage;

public class LeaderboardPresenter {

    private final Model model;
    private final Stage stage;
    private final LudusRomanusLeaderboardView view;
    public LeaderboardPresenter(Model model, Stage stage, LudusRomanusLeaderboardView view) {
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
    private void updateView() {
    }

    private void filterName(){
        DataBase.getConnection();

        TextPopUpView view1 = new TextPopUpView();
        new TextPopUpPresenter(view1);
        view1.showAndWait();
        Leaderboard leaderboard = new Leaderboard();
        view.getLeaderboardTextArea().setText(leaderboard.filterName(view1.getText()));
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
