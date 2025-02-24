package appname.view.login;

import appname.model.LoginModel;
import appname.model.ModelName;
import appname.view.board.BoardPresentor;
import appname.view.board.LudusRomanusBoardView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginPresenter {
    private LoginModel model;
    private LudusRomanusLoginView view;
    private Stage stage;

    public LoginPresenter(LoginModel model, LudusRomanusLoginView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.view.setPresenter(this);
        this.stage = stage;
    }

    public void onLoginButtonClicked(String username, String selectedPlayer) {
        if (username == null || username.trim().isEmpty()) {
            view.showError("Name cannot be empty!");
            return;
        }
        model.setCurrentUser(username, selectedPlayer);
        System.out.println("Login successful for: " + username + " as " + selectedPlayer);

        Stage thirdStage = new Stage();
        LudusRomanusBoardView board = new LudusRomanusBoardView();

        board.setStyle("-fx-background-image: url('/board.jpg');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        ModelName model2= new ModelName();
        new BoardPresentor(model2, board);

        Scene scene2 = new Scene(board);

        stage.setScene(scene2);
        stage.setFullScreen(true);
        stage.setTitle("LUDUS ROMANUS BOARD");
        stage.show();
    }
}