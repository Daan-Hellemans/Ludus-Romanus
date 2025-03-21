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

import java.util.Random;

public class BoardPresenter {
    private final Model model;
    private final LudusRomanusBoardView boardView;
    private final Stage stage;
    private int blocks = 0;
    private StackPane selectedSquare = null;
    private Rectangle selectedTile = null;
    private Pos selectedPos = null;
    private int selectedX = -1;
    private int selectedY = -1;
    private GameController gameController;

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
        AI ai = new AI(Difficulty.HARD, boardView);

        /*
         for (StackPane[] stackPanes : grid) {
         for (StackPane square : stackPanes) {
         */

        for (int row = 0; row < boardView.getSize(); row++) {
            for (int col = 0; col < boardView.getSize(); col++) {
                StackPane square = grid[row][col];
                int finalCol = col;
                int finalRow = row;
                int finalRow1 = row;
                int finalCol1 = col;
                square.setOnMouseClicked(e -> {
                    GameSession gameSession = model.getGameSession();
                    Game game = gameSession.getGame();

                    Board board = game.getBoard();


                    // You put 5 pieces, AI puts a piece each time after you
                    if (game.isPlacementPhase()) {
                        if (game.getCurrentPlayer() == 0) {
                            boolean placed = game.placeInitialPiece(finalCol1, finalRow1);
                            if (placed) {

                                updateViewFromModel();

                                if (game.isPlacementPhase() && game.getCurrentPlayer() == 1) {
                                    triggerAiPlacement();
                                }
                            }
                        }
                        return;
                    }

                    // player selects and moves pieces

                    /*
                    x and y below are made to avoid using same variables in lambda expression
                    and fix duplicate condition underline mark
                     */

                    int x = finalCol, y = finalRow;

                    if (game.isPlacementPhase()) {

                        if (game.getCurrentPlayer() == 0) {
                            if (game.placeInitialPiece(x, y)) {
                                updateViewFromModel();

                                if (game.isPlacementPhase() && game.getCurrentPlayer() == 1) {
                                    triggerAiPlacement();
                                }
                            }
                        }

                        return;
                    }


                    Piece piece = board.getPiece(x, y);

                    // if piece not selected let player select it
                    if (selectedPos == null) {

                        if (piece != null && piece.getOwner() == 0) {

                            selectedPos = new Pos(x, y);
                            getRectFrom(square).setFill(Color.YELLOW);
                        }
                    } else {
                        // otherwise try to move selected square
                        Pos from = selectedPos;
                        Pos to = new Pos(x, y);
                        Placement playerMove = new Placement(from, to);
                        if (game.checkValidMove(playerMove)) {
                            game.processMove(playerMove);
                            updateViewFromModel();
                            selectedPos = null;
                            triggerAiMove();
                        } else {
                            // if move is invalid deselect the square and remove highlight
                            getRectFrom(LudusRomanusBoardView.getGrid()[from.getPosY()][from.getPosX()]).setFill(Color.GOLD);
                            selectedPos = null;
                        }
                    }
                });


            }
        }
        boardView.getButton().setOnAction(event -> {
            switchToMainMenu();

        });
    }

    // this method is called after players move
    private void triggerAiMove() {
        if (model.getGameController().getGame().aiMakeMove()) {

            updateViewFromModel();
        }
    }

    // after you placed a piece bot place one after you
    private void triggerAiPlacement() {
        Game game = model.getGameController().getGame();
        Board board = game.getBoard();
        Random rand = new Random();

        // try until bots move is successful
        while (game.isPlacementPhase() && game.getCurrentPlayer() == 1) {
            int x = rand.nextInt(board.getSize());
            int y = rand.nextInt(board.getSize());
            if (game.placeInitialPiece(x, y)) {
                updateViewFromModel();
            }

        }
    }





    private void updateViewFromModel() {
        StackPane[][] grid = LudusRomanusBoardView.getGrid();
        Board board = model.getGameController().getGame().getBoard();


        for (int x = 0; x < board.getSize(); x++) {
            for (int y = 0; y < board.getSize(); y++) {
                Rectangle rect = getRectFrom(grid[y][x]);
                Piece piece = board.getPiece(x, y);

                if (piece == null) {
                    rect.setFill(Color.TRANSPARENT);

                } else if (piece.getOwner() == 1) {
                    rect.setFill(Color.DARKRED);

                } else {
                    rect.setFill(Color.GOLD);
                }
            }
        }
    }




    private void updateView() {
        /*
         fills view
         */
    }

    // extract rectangle from stackpane
    private Rectangle getRectFrom(StackPane square) {
        for (Node node : square.getChildren()) {
            if (node instanceof Rectangle rect) return rect;
        }
        return null;
    }

    private void clearSelection() {
        selectedTile = null;
        selectedSquare = null;
        selectedX = -1;
        selectedY = -1;
    }

    private boolean isAiPiece(Piece piece) {
        return piece.getOwner() == 1;
    }


    private void switchToMainMenu() {
        LudusRomanusMainMenuView view = new LudusRomanusMainMenuView();

        view.setStyle("-fx-background-image: url('/ludusromanusBG.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        Model model = new Model();
        new MenuPresenter(model, view, stage);

        Scene scene = new Scene(view);
        scene.getStylesheets().add("Style.css");

        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS");
        stage.show();

    }
}


