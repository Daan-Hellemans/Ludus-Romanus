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

    public void addEventHandlers(){
        view.getMainMenuButton().setOnAction(e -> switchToMainMenu());


    }


    private void updateView() {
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
