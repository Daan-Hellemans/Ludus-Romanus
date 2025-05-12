package appname.view.rules;
import appname.model.Model;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * <h3>The RulesPresenter class acts as the intermediary between the LudusRomanusRulestView and the Model class.</h3>
 */
public class RulesPresenter {
    private final Model model;
    private final LudusRomanusRulesView rulesview;
    private final Stage stage;

    public RulesPresenter(
            Model model, LudusRomanusRulesView rulesview, Stage stage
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

        Model model = new Model();
        new MenuPresenter(model, view, stage);

        Scene scene = new Scene(view);
        scene.getStylesheets().add("Design/Style.css");

        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS");
        stage.show();
    }
}
