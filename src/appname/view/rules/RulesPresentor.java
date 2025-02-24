package appname.view.rules;

import appname.model.ModelName;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresentor;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RulesPresentor {
    private final ModelName model;
    private final LudusRomanusRules rulesview;
    private final Stage stage;

    public RulesPresentor(
            ModelName model, LudusRomanusRules rulesview, Stage stage
    ) {
        this.model = model;
        this.stage = stage;
        this.rulesview = rulesview;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        rulesview.getButton().setOnAction(event -> switchToMainMenu());


    }

    private void updateView() {/* fills view*/}

    private void switchToMainMenu() {
        LudusRomanusMainMenuView view = new LudusRomanusMainMenuView();

        view.setStyle("-fx-background-image: url('/ludusromanusBG.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        ModelName model = new ModelName();
        new MenuPresentor(model, view, stage);

        Scene scene = new Scene(view);

        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setTitle("LUDUS ROMANUS");
        stage.show();

    }
}
