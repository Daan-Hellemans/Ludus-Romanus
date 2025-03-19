package appname.view.login;

import appname.model.*;
import appname.view.board.BoardPresenter;
import appname.view.board.LudusRomanusBoardView;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.css.Rule;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

public class LoginPresenter {
    private LudusRomanusLoginView view;
    private Stage stage;

    public LoginPresenter(LoginModel model1, LudusRomanusLoginView view, Stage primaryStage) {
        this.view = view;
        this.stage = primaryStage;
        this.view.setPresenter(this);
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getButton().setOnAction(event -> switchToMainMenu());
    }

    public void addEventHandlers(String finalName) {

        Alert successAlert = new Alert(Alert.AlertType.INFORMATION,
                "Welcome, " + finalName + "!", ButtonType.OK);
        successAlert.showAndWait();
        switchToBoard();


        // TODO: Navigate to the game screen after successful login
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

        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS");
        stage.show();
        scene.getStylesheets().add("Style.css");


    }
    private void switchToBoard() {
        LudusRomanusBoardView viewBoard = new LudusRomanusBoardView();
        viewBoard.setStyle("-fx-background-image: url('/board.JPEG');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        Board board = new Board(8, 8);
        AI ai = new AI(board, null);  // Create AI with a temporary null game reference
        Game game = new Game(board, ai);  // Now create the Game with AI
        ai.setGame(game);  // Set the correct game reference in AI


        new BoardPresenter(board, game, ai, viewBoard, stage);
        Scene scene = new Scene(viewBoard);
        scene.getStylesheets().add("Style.css");

        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1080);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS BOARD");
        stage.show();
    }

}