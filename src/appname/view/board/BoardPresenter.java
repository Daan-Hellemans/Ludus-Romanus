package appname.view.board;

import appname.model.AI;
import appname.model.Difficulty;
import appname.model.ModelName;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class BoardPresenter {
    private final ModelName model;
    private final LudusRomanusBoardView boardView;
    private int blocks = 0;
    private StackPane selectedSquare = null;
    private Rectangle selectedTile = null;
    private int selectedX = -1;
    private int selectedY = -1;

    public BoardPresenter(ModelName model, LudusRomanusBoardView boardView) {
        this.model = model;
        this.boardView = boardView;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        StackPane[][] grid = boardView.getGrid();
        AI ai = new AI(Difficulty.HARD, boardView);

        /*
         for (StackPane[] stackPanes : grid) {
         for (StackPane square : stackPanes) {
         */

        for (int row = 0; row < boardView.getSize(); row++) {
            for (int col = 0; col < boardView.getSize(); col++) {
                StackPane square = grid[row][col];
                // Let player place obstacle blocks
                square.setOnMouseClicked(e -> {
                    if (blocks < 2 && !ai.isAiTurn()){
                        for (Node nodeRect : square.getChildren()) {
                            if (nodeRect instanceof Rectangle) {
                                ((Rectangle) nodeRect).setFill(Color.BLUE);
                                blocks += 1;
                            }

                        }
                      // After obstacles were placed by player bot place 2 random blocks
                    } else if (blocks == 2 && !ai.isBlocksPlaced()) {
                        ai.setAiTurn(true);
                        ai.placeBlocks();
                        ai.setBlocksPlaced(true);
                        blocks += 2;

                        // Each player place 3 figures
                    } else if (blocks <= 8 && !ai.isAiTurn()) {
                        for (Node nodeRect : square.getChildren()) {
                            if (nodeRect instanceof Rectangle) {
                                ((Rectangle) nodeRect).setFill(Color.GOLD);
                            }

                        }
                        blocks += 1;
                        ai.setAiTurn(true);

                    } else if (blocks <= 9 && ai.isAiTurn()) {
                        ai.aiMakeMove();
                        blocks += 1;
                    } else if (selectedTile != null) {
                        if (square != selectedSquare) {
                            square.getChildren().add(selectedTile);
                            selectedSquare.getChildren().remove(selectedTile);
                            selectedTile.setFill(Color.GOLD);
                            System.out.println();
                            selectedTile = null;
                            selectedSquare = null;
                        }
                    } else {
                        for (Node nodeRect : square.getChildren()) {
                            if (nodeRect instanceof Rectangle && ((Rectangle) nodeRect).getFill() == Color.GOLD) {
                                selectedTile = (Rectangle) nodeRect;
                                selectedSquare = square;
                                selectedTile.setFill(Color.YELLOW);
                            }

                        }
                    }

                });

            }
        }
    }

    private void updateView() {
        /* fills view*/
    }
}


