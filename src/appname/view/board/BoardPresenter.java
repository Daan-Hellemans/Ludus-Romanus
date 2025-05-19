package appname.view.board;

import appname.model.*;
import appname.view.endScreen.EndPresenter;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.sql.SQLException;

/**
 * <h3>The BoardPresenter class acts as the intermediary between the LudusRomanusBoardView and the Board class.</h3>
 */
public class BoardPresenter {
    private final Model model;
    private final Stage stage;
    private final LudusRomanusBoardView boardView;
    private final GameController gameController;
    private long moveStartTime;
    private Pos selectedPos = null;
    private final DataBase dataBase = new DataBase();
    private int game_id;

    public BoardPresenter(Model model, Stage stage) {
        this.model = model;
        this.stage = stage;
        this.gameController = model.getGameController();
        this.boardView = new LudusRomanusBoardView(model);

        addEventHandlers();
        updateViewFromModel();
    }

    private void addEventHandlers() {
        StackPane[][] grid = boardView.getGrid();
        moveStartTime = System.currentTimeMillis();

        for (int y = 0; y < boardView.getBoardHeight(); y++) {
            for (int x = 0; x < boardView.getBoardLength(); x++) {
                StackPane square = grid[x][y];
                int finalX = x;
                int finalY = y;
                square.setOnMouseClicked(e -> handlePlayerClick(finalX, finalY, square));
            }
        }

        boardView.getButton().setOnAction(event -> switchToMainMenu());
    }

    private void handlePlayerClick(int x, int y, StackPane square) {
        Game game = gameController.getGame();
        Board board = game.getBoard();

        Piece piece = board.getPiece(x, y);
        if (selectedPos == null) {
            if (piece != null && (piece.getOwner() == 0 || piece.getOwner() == 2)) {
                selectedPos = new Pos(x, y);
                Rectangle rect = getRectFrom(square);
                if (rect != null) {
                    rect.setFill(Color.YELLOW);
                }
            }
        } else {
            Pos from = selectedPos;
            Pos to = new Pos(x, y);
            Placement playerMove = new Placement(from, to);
            if (game.checkValidMove(playerMove)) {
                long moveDuration = (System.currentTimeMillis() - moveStartTime) / 1000;
                gameController.makeMove(playerMove, (int) moveDuration);
                moveStartTime = System.currentTimeMillis();
                updateViewFromModel();
                selectedPos = null;
                try {
                    triggerAiMove();
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
                if (game.checkGameState()) {
                    saveGameAndSwitchToEndScreen();
                }
            } else {
                updateViewFromModel();
                selectedPos = null;
            }
        }
    }

    private void triggerAiMove() throws SQLException {
        if (model.getGameController().getGame().aiMakeMove()) {
            updateViewFromModel();
            if (model.getGameController().getGame().isGameOver()) {
                gameController.getGame().getBoard().exportBoardToCSV("resources/output/board.csv");
                switchToEndScreenScene();
            }
        }
    }

    private void updateViewFromModel() {
        Board board = gameController.getGame().getBoard();
        StackPane[][] grid = boardView.getGrid();
        for (int y = 0; y < board.getBoardHeight(); y++) {
            for (int x = 0; x < board.getBoardLength(); x++) {
                StackPane square = grid[x][y];
                Piece piece = board.getPiece(x, y);
                Rectangle rect = getRectFrom(square);
                if (rect == null) continue;
                if (piece == null) {
                    rect.setFill(Color.TRANSPARENT);
                } else if (piece.isDux()) {
                    rect.setFill(piece.getOwner() == 2 ? Color.LIMEGREEN :
                            piece.getOwner() == 3 ? Color.PURPLE : Color.GRAY);
                } else {
                    rect.setFill(piece.getOwner() == 0 ? Color.GOLD :
                            piece.getOwner() == 1 ? Color.DARKRED : Color.TRANSPARENT);
                }
            }
        }
    }


    private Rectangle getRectFrom(StackPane square) {
        for (Node node : square.getChildren()) {
            if (node instanceof Rectangle rect) {
                rect.setWidth(50);
                rect.setHeight(50);
                rect.setOpacity(1.0);
                return rect;
            }
        }
        return null;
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
        scene.getStylesheets().add("Design/Style.css");
        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS");
        stage.show();
    }

    private void saveGameAndSwitchToEndScreen() {
        Game game = gameController.getGame();
        if (game.getWinner().equals("You")) {
            game_id = dataBase.saveGame(dataBase.getPlayerID(model.getPlayername()), gameController.getMoves(), dataBase.getPlayerID(model.getPlayername()));
        } else {
            game_id = dataBase.saveGame(dataBase.getPlayerID(model.getPlayername()), gameController.getMoves(), 0);
        }
        try {
            switchToEndScreenScene();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }

    private void switchToEndScreenScene() throws SQLException {
        var endScreen = new appname.view.endScreen.LudusRomanusEndScreenView(game_id);
        endScreen.setStyle("-fx-background-image: url('/Board1.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");
        Model model3 = new Model();
        new EndPresenter(model3, stage, endScreen, game_id);
        Scene scene3 = new Scene(endScreen);
        scene3.getStylesheets().add("Design/Style.css");
        model.getGameController().getGame().getBoard().exportBoardToCSV("resources/output/board.csv");
        stage.setScene(scene3);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS END SCREEN");
        stage.show();
    }

    public LudusRomanusBoardView getBoardView() {
        return boardView;
    }
}
