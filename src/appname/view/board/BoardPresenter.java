package appname.view.board;

import appname.model.*;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class BoardPresenter {
    private final Model model;
    private final LudusRomanusBoardView boardView;
    private final Stage stage;
    private Pos selectedPos = null;
    private final GameController gameController;
    private long moveStartTime = 0;
    private long moveEndTime = 0;

    public BoardPresenter(Model model, LudusRomanusBoardView boardView, Stage stage) {
        this.model = model;
        this.boardView = boardView;
        this.stage = stage;
        this.gameController = model.getGameController();
        addEventHandlers();
        updateViewFromModel();
    }

    private void addEventHandlers() {
        StackPane[][] grid = LudusRomanusBoardView.getGrid();

        for (int row = 0; row < boardView.getSize(); row++) {
            for (int col = 0; col < boardView.getSize(); col++) {
                StackPane square = grid[row][col];
                int finalRow = row;
                int finalCol = col;
                square.setOnMouseClicked(e -> {
                    Game game = gameController.getGame();
                    Board board = game.getBoard();
                    if (game.isPlacementPhase()) {
                        if (game.getCurrentPlayer() == 0) {
                            if (game.placeInitialPiece(finalCol, finalRow)) {
                                updateViewFromModel();
                                if (game.isPlacementPhase() && game.getCurrentPlayer() == 1) {
                                    triggerAiPlacement();
                                }
                            }
                        }
                        return;
                    }
                    int x = finalCol;
                    int y = finalRow;
                    Piece piece = board.getPiece(x, y);
                    if (selectedPos == null) {
                        if (piece != null && (piece.getOwner() == 0 || piece.getOwner() == 2)) {
                            selectedPos = new Pos(x, y);
                            moveStartTime = System.currentTimeMillis();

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
                            moveEndTime = System.currentTimeMillis();
                            long moveDuration = moveEndTime - moveStartTime;
                            gameController.makeMove(playerMove, (int) moveDuration);
                            updateViewFromModel();
                            selectedPos = null;
                            triggerAiMove();
                        } else {
                            updateViewFromModel();
                            selectedPos = null;
                        }
                    }
                });
            }
        }
        boardView.getButton().setOnAction(event -> switchToMainMenu());
    }

    private void triggerAiMove() {
        if (gameController.makeAiMove()) {
            updateViewFromModel();
        }
    }

    private void triggerAiPlacement() {
        Game game = gameController.getGame();
        Board board = game.getBoard();
        while (game.isPlacementPhase() && game.getCurrentPlayer() == 1) {
            int x = (int) (Math.random() * board.getSize());
            int y = (int) (Math.random() * board.getSize());
            if (game.placeInitialPiece(x, y)) {
                updateViewFromModel();
            }
        }
    }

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
                        if (piece.getOwner() == 2) {
                            rect.setFill(Color.GOLDENROD);
                        } else if (piece.getOwner() == 3) {
                            rect.setFill(Color.ALICEBLUE);
                        } else {
                            rect.setFill(Color.GRAY);
                        }
                    } else {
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
}
