package appname.view.login;
import appname.model.DataBase;
import appname.model.Login;
import appname.model.Model;
import appname.view.board.BoardPresenter;
import appname.view.board.LudusRomanusBoardView;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

/**
 * <h3>The LoginPresenter class acts as the intermediary between the LudusRomanusLoginView and the Login class.</h3>
 */
public class LoginPresenter {
    private final Login model;
    private final LudusRomanusLoginView view;
    private final Stage stage;

    public LoginPresenter(Login model, LudusRomanusLoginView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.stage = stage;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getLoginButton().setOnAction(e -> {
            String input = view.getNameField().getText();

            String finalName = (input != null && !input.isBlank()) ? input : null;

            if (!model.isValidName(finalName)) {
                view.showError("Please enter or select a valid name.");
                return;
            }

            model.setPlayerName(finalName);

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION,
                    "Welcome, " + finalName + "!", ButtonType.OK);
            successAlert.showAndWait();
            DataBase dataBase = new DataBase();
            dataBase.savePlayer(finalName);

            switchToBoard(finalName);
        });

        view.getBackButton().setOnAction(e -> switchToMainMenu());
    }

    private void switchToMainMenu() {
        LudusRomanusMainMenuView mainMenuView = new LudusRomanusMainMenuView();
        mainMenuView.setStyle("-fx-background-image: url('/ludusromanusBG.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        Model newModel = new Model();
        new MenuPresenter(newModel, mainMenuView, stage);
        Scene scene = new Scene(mainMenuView);

        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS");
        scene.getStylesheets().add("Design/Style.css");
        stage.show();
    }

    private void switchToBoard(String playerName) {
        Model model = new Model(playerName);

        BoardPresenter boardPresenter = new BoardPresenter(model, stage);
        LudusRomanusBoardView boardView = boardPresenter.getBoardView();
        boardView.setStyle("-fx-background-image: url('/board.JPEG');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        Scene scene = new Scene(boardView);
        scene.getStylesheets().add("Design/Style.css");

        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1080);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS BOARD");
        stage.show();
    }



    private void updateView() {
    }
}
