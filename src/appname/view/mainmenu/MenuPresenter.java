package appname.view.mainmenu;
import appname.model.LoginModel;
import appname.model.ModelName;
import appname.view.rules.LudusRomanusRules;
import appname.view.rules.RulesPresenter;
import appname.view.login.LoginPresenter;
import appname.view.login.LudusRomanusLoginView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuPresenter {
    private final  ModelName model;
    private final LudusRomanusMainMenuView view;
    private final LudusRomanusLoginView loginView;
    private final Stage stage;

    public MenuPresenter(
            ModelName model, LudusRomanusMainMenuView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.loginView = null;
        this.stage = stage;
        addEventHandlers();
        updateView();
    }
    public MenuPresenter(
            ModelName model, LudusRomanusLoginView loginView, Stage stage
    ){
        this.model = model;
        this.stage = stage;
        this.view = null;
        this.loginView = loginView;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        if (view != null) {
            view.getPlayButton().setOnAction(event -> switchToGameScene());

            view.getRulesButton().setOnAction(event -> switchToRulesScene());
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

        stage.setScene(scene1);
        stage.setFullScreen(true);
        stage.setTitle("LUDUS ROMANUS LOGIN");
        stage.show();
    }
    private void switchToRulesScene() {
        LudusRomanusRules rules = new LudusRomanusRules();
        rules.setStyle("-fx-background-image: url('/rules.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");
        ModelName model3 = new ModelName();
        new RulesPresenter(model3, rules,stage);
        Scene scene3 = new Scene(rules);
        stage.setScene(scene3);
        stage.setFullScreen(true);
        stage.setTitle("LUDUS ROMANUS RULES");
        stage.show();


    }
}
