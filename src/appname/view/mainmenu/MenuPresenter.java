package appname.view.mainmenu;
import appname.model.LoginModel;
import appname.model.Model;
import appname.view.endScreen.EndPresenter;
import appname.view.leaderboard.LeaderboardPresenter;
import appname.view.leaderboard.LudusRomanusLeaderboardView;
import appname.view.rules.LudusRomanusRulesView;
import appname.view.rules.RulesPresenter;
import appname.view.login.LoginPresenter;
import appname.view.login.LudusRomanusLoginView;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.sql.SQLException;

public class MenuPresenter {
    private final Model model;
    private final LudusRomanusMainMenuView view;
    private final LudusRomanusLoginView loginView;
    private final Stage stage;

    public MenuPresenter(Model model, LudusRomanusMainMenuView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.loginView = null;
        this.stage = stage;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        if (view != null) {
            view.getPlayButton().setOnAction(event -> switchToGameScene());

            view.getContinueButton().setOnAction(event -> switchToContinueScene());

            view.getRulesButton().setOnAction(event -> switchToRulesScene());

            view.getLeaderboardButton().setOnAction(event -> {
                try {
                    switchToLeaderBoardScene();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            });

            view.getEndScreenButton().setOnAction(event -> {
                try {
                    switchToEndScreenScene();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
    private void updateView() {
        // Fill the view with necessary data
    }

    private void switchToGameScene() {
        LudusRomanusLoginView login = new LudusRomanusLoginView();

        login.setStyle("-fx-background-image: url('/ludusromanusLOGIN.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        LoginModel model1 = new LoginModel();
        new LoginPresenter(model1, login,stage);

        Scene scene1 = new Scene(login);
        scene1.getStylesheets().add("Design/Style.css");


        stage.setScene(scene1);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS LOGIN");
        stage.show();
    }
    private void switchToRulesScene() {
        LudusRomanusRulesView rules = new LudusRomanusRulesView();
        rules.setStyle("-fx-background-image: url('/rules.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");
        Model model3 = new Model();
        new RulesPresenter(model3, rules,stage);
        Scene scene3 = new Scene(rules);
        scene3.getStylesheets().add("Design/Style.css");

        stage.setScene(scene3);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS RULES");
        stage.show();



    }
    private void switchToLeaderBoardScene() throws SQLException {
        LudusRomanusLeaderboardView leaderboard = new LudusRomanusLeaderboardView();
        leaderboard.setStyle("-fx-background-image: url('/Image.jpg');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");
        Model model3 = new Model();
        new LeaderboardPresenter(model3,stage,leaderboard);
        Scene scene3 = new Scene(leaderboard);
        scene3.getStylesheets().add("Design/Style.css");

        stage.setScene(scene3);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS LEADERBOARD");
        stage.show();




    }
    private void switchToEndScreenScene() throws SQLException {
        appname.view.endScreen.LudusRomanusEndScreenView endScreen = new appname.view.endScreen.LudusRomanusEndScreenView();
        endScreen.setStyle("-fx-background-image: url('/Board1.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");
        Model model3 = new Model();
        new EndPresenter(model3,stage,endScreen);
        Scene scene3 = new Scene(endScreen);
        scene3.getStylesheets().add("Design/Style.css");

        stage.setScene(scene3);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS END SCREEN");
        stage.show();

    }
    private void switchToContinueScene(){
    }
}
