package appname.view.leaderboard;

import appname.model.DataBase;
import appname.model.EndScreenDataBase;
import appname.model.Leaderboard;
import appname.model.Model;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import appname.view.popup.TextPopUpPresenter;
import appname.view.popup.TextPopUpView;
import javafx.scene.Scene;
import javafx.scene.text.Font;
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
            view.getButton().setOnAction(event -> {
                switchToMainMenu();
            });
        }


    }
    private void updateView() {
    }

    private void filterName(){
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        DataBase.getConnection();

        TextPopUpView view1 = new TextPopUpView();
        new TextPopUpPresenter(view1);
        view1.showAndWait();
        Leaderboard leaderboard = new Leaderboard();
        view.getLeaderboardTextArea().setText(leaderboard.filterName(view1.getText()));
        view.getLeaderboardTextArea().setStyle("-fx-font-family: '" + customFont.getName() + "';");


    }
    private void filterLosses(){
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        DataBase.getConnection();

        Leaderboard leaderboard = new Leaderboard();
        view.getLeaderboardTextArea().setText(leaderboard.getLeaderboardSortBy(5));
        view.getLeaderboardTextArea().setStyle("-fx-font-family: '" + customFont.getName() + "';");


    }
    private void filterWins(){
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        DataBase.getConnection();

        Leaderboard leaderboard = new Leaderboard();
        view.getLeaderboardTextArea().setText(leaderboard.getLeaderboardSortBy(4));
        view.getLeaderboardTextArea().setStyle("-fx-font-family: '" + customFont.getName() + "';");

    }
    private void filterWinRate(){
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        DataBase.getConnection();

        Leaderboard leaderboard = new Leaderboard();
        view.getLeaderboardTextArea().setText(leaderboard.getLeaderboardSortBy(6));
        view.getLeaderboardTextArea().setStyle("-fx-font-family: '" + customFont.getName() + "';");


    }
    private void filterMoveCount(){
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        DataBase.getConnection();

        Leaderboard leaderboard = new Leaderboard();
        view.getLeaderboardTextArea().setText(leaderboard.getLeaderboardSortBy(7));
        view.getLeaderboardTextArea().setStyle("-fx-font-family: '" + customFont.getName() + "';");


    }
    private void filterTurnDuration(){
        DataBase.getConnection();
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        Leaderboard leaderboard = new Leaderboard();
        EndScreenDataBase end = new EndScreenDataBase();
        view.getLeaderboardTextArea().setText(leaderboard.getLeaderboardSortBy(8));
        view.getLeaderboardTextArea().setStyle("-fx-font-family: '" + customFont.getName() + "';");



    }
    private void switchToMainMenu() {
        LudusRomanusMainMenuView view = new LudusRomanusMainMenuView();

        view.setStyle("-fx-background-image: url('/ludusromanusBG.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        Model model = new Model();
        new MenuPresenter(model, view, stage);

        Scene scene = new Scene(view);
        scene.getStylesheets().add("Style.css");

        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS");
        stage.show();
    }


}


