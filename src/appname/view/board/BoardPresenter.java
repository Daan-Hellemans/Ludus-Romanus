package appname.view.board;
import appname.model.*;
import appname.view.endScreen.EndPresenter;
import appname.view.endScreen.LudusRomanusEndScreenView;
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
    private final LudusRomanusBoardView boardView;
    private final Stage stage;
    private Pos selectedPos = null;
    private final GameController gameController;
    private long moveStartTime = 0;
    private long moveEndTime = 0;
    private EndPresenter endPresenter;
    private DataBase dataBase;
    private int game_id;

    public BoardPresenter(Model model, LudusRomanusBoardView boardView, Stage stage) {
        this.model = model;
        this.boardView = boardView;
        this.stage = stage;
        this.gameController = model.getGameController();
        this.dataBase = new DataBase();

        addEventHandlers();
        updateViewFromModel();
    }

    private void addEventHandlers() {
        model.getPlayername();
        dataBase.getPlayerID(model.getPlayername());

        StackPane[][] grid = LudusRomanusBoardView.getGrid();
        moveStartTime = System.currentTimeMillis();

        // Add mouse click handler for each square on the board
        for (int row = 0; row < boardView.getSize(); row++) {
            for (int col = 0; col < boardView.getSize(); col++) {
                StackPane square = grid[row][col];
                int finalRow = row;
                int finalCol = col;
                square.setOnMouseClicked(e -> {
                    Game game = gameController.getGame();
                    Board board = game.getBoard();


                    // Movement phase: handle selection and movement of pieces
                    int x = finalCol;
                    int y = finalRow;
                    Piece piece = board.getPiece(x, y);
                    if (selectedPos == null) {
                        // No piece selected yet: allow selecting a Player piece (owner 0 or Dux owner 2)
                        if (piece != null && (piece.getOwner() == 0 || piece.getOwner() == 2)) {
                            selectedPos = new Pos(x, y);
                            // Highlight the selected piece's square
                            Rectangle rect = getRectFrom(square);
                            if (rect != null) {
                                rect.setFill(Color.YELLOW);
                            }
                        }
                    } else {
                        // A piece is already selected: attempt to move it to the clicked square
                        Pos from = selectedPos;
                        Pos to = new Pos(x, y);
                        Placement playerMove = new Placement(from, to);
                        if (game.checkValidMove(playerMove)) {
                            // Execute the move
                            moveEndTime = System.currentTimeMillis();
                            long moveDuration = (moveEndTime - moveStartTime) / 1000;
                            gameController.makeMove(playerMove, (int) moveDuration);
                            moveStartTime = System.currentTimeMillis();
                            updateViewFromModel();
                            selectedPos = null;

                            // After the player's move, trigger the AI's move
                            try {
                                triggerAiMove();
                            } catch (SQLException ex) {
                                throw new RuntimeException(ex);
                            }

                            // check if game is still going
                            if (game.isGameOver()) {
                                if (game.getWinner().equals("You")){
                                   game_id = dataBase.saveGame(dataBase.getPlayerID(model.getPlayername()),gameController.getMoves(), dataBase.getPlayerID(model.getPlayername()));
                                }
                                else{
                                    game_id = dataBase.saveGame(dataBase.getPlayerID(model.getPlayername()),gameController.getMoves(),0 );
                                }

                                try {
                                    switchToEndScreenScene();
                                } catch (SQLException ex) {
                                    throw new RuntimeException(ex);
                                }
                            }


                        } else {
                            // Invalid move: deselect the piece and remove highlight
                            updateViewFromModel();
                            selectedPos = null;
                        }
                    }
                });
            }
        }
        // Handle Main Menu button click
        boardView.getButton().setOnAction(event -> switchToMainMenu());
    }

    // Trigger AI move after player's turn
    private void triggerAiMove() throws SQLException {
        if (model.getGameController().getGame().aiMakeMove()) {
            updateViewFromModel();

            if (model.getGameController().getGame().isGameOver()) {
                switchToEndScreenScene();
            }
        }
    }



    // Update the board view to reflect the current model state
    private void updateViewFromModel() {
        Board board = gameController.getGame().getBoard();
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                StackPane square = LudusRomanusBoardView.getGrid()[row][col];
                Piece piece = board.getPiece(col, row);
                Rectangle rect = getRectFrom(square);
                if (rect == null) {
                    continue;
                }
                if (piece == null) {
                    rect.setFill(Color.TRANSPARENT);
                } else {
                    if (piece.isDux()) {
                        // Distinguish Dux pieces with special colors
                        if (piece.getOwner() == 2) {
                            rect.setFill(Color.LIMEGREEN);
                        } else if (piece.getOwner() == 3) {
                            rect.setFill(Color.PURPLE);
                        } else {
                            rect.setFill(Color.GRAY);
                        }
                    } else {
                        // Regular pieces: gold for player, dark red for AI
                        if (piece.getOwner() == 0) {
                            rect.setFill(Color.GOLD);
                        } else if (piece.getOwner() == 1) {
                            rect.setFill(Color.DARKRED);
                        } else {
                            rect.setFill(Color.TRANSPARENT);
                        }
                    }
                }
            }
        }
    }

    // Helper to get the Rectangle representing the piece on a given square (StackPane)
    private Rectangle getRectFrom(StackPane square) {
        for (Node node : square.getChildren()) {
            if (node instanceof Rectangle) {
                Rectangle rect = (Rectangle) node;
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
        // Set background style for main menu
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



    private void switchToEndScreenScene() throws SQLException {
        appname.view.endScreen.LudusRomanusEndScreenView endScreen = new appname.view.endScreen.LudusRomanusEndScreenView(game_id);
        endScreen.setStyle("-fx-background-image: url('/Board1.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");
        Model model3 = new Model();
        new EndPresenter(model3,stage,endScreen,game_id);
        Scene scene3 = new Scene(endScreen);
        scene3.getStylesheets().add("Design/Style.css");

        stage.setScene(scene3);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS END SCREEN");
        stage.show();

    }

}
