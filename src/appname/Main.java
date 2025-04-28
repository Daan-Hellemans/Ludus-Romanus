package appname;

import appname.model.Model;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        LudusRomanusMainMenuView view = new LudusRomanusMainMenuView();

        view.setStyle("-fx-background-image: url('/ludusromanusBG.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        Model model = new Model();
        new MenuPresenter(model, view, primaryStage);

        Scene scene = new Scene(view);
        scene.getStylesheets().add("Design/Style.css");


        primaryStage.setScene(scene);
        primaryStage.setFullScreen(false);
        primaryStage.setWidth(1280);
        primaryStage.setHeight(800);
        primaryStage.setTitle("LUDUS ROMANUS");
        primaryStage.show();

    }
}