package appname.view.board;

import appname.model.*;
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
        StackPane[][] grid = LudusRomanusBoardView.getGrid();
        AI ai = new AI(Difficulty.HARD, boardView);

        /*
         for (StackPane[] stackPanes : grid) {
         for (StackPane square : stackPanes) {
         */

        for (int row = 0; row < boardView.getSize(); row++) {
            for (int col = 0; col < boardView.getSize(); col++) {
                StackPane square = grid[row][col];
                // Let player place obstacle blocks
                int finalCol = col;
                int finalRow = row;
                square.setOnMouseClicked(e -> {
                    if (blocks < 2 && !ai.isAiTurn()) {
                        // Placing obstacles
                        for (Node nodeRect : square.getChildren()) {
                            if (nodeRect instanceof Rectangle) {
                                ((Rectangle) nodeRect).setFill(Color.DARKRED);
                                blocks += 1;
                            }
                        }
                    } else if (blocks == 2 && !ai.isBlocksPlaced()) {
                        // AI places obstacles
                        ai.setAiTurn(true);
                        ai.placeBlocks();
                        ai.setBlocksPlaced(true);
                        blocks += 2;
                    } else if (blocks <= 8 && !ai.isAiTurn()) {
                        // Player places figures
                        for (Node nodeRect : square.getChildren()) {
                            if (nodeRect instanceof Rectangle) {
                                ((Rectangle) nodeRect).setFill(Color.GOLD);
                            }
                        }
                        blocks += 1;
                        ai.setAiTurn(true);
                    } else if (blocks <= 9 && ai.isAiTurn()) {
                        // AI makes move
                        ai.aiMakeMove();
                        blocks += 1;
                    } else if (selectedTile != null) {
                        // Attempt to move selected piece


                        Placement moveAttempt = new Placement(new Pos(selectedX, selectedY), new Pos(finalCol, finalRow));

                        if (Rules.checkValidMove(moveAttempt)) { // If valid move
                            if (square != selectedSquare) {
                                square.getChildren().add(selectedTile);
                                selectedSquare.getChildren().remove(selectedTile);
                                selectedTile.setFill(Color.GOLD);
                                selectedTile = null;
                                selectedSquare = null;
                                selectedX = -1; // Reset selection
                                selectedY = -1;
                            }
                        } else {
                            System.out.println("Invalid move! Try again.");
                        }
                    } else {
                        // Select piece and update position
                        for (Node nodeRect : square.getChildren()) {
                            if (nodeRect instanceof Rectangle && ((Rectangle) nodeRect).getFill() == Color.GOLD) {
                                selectedTile = (Rectangle) nodeRect;
                                selectedSquare = square;
                                selectedX = finalCol;
                                selectedY = finalRow;
                                selectedTile.setFill(Color.YELLOW);
                                break;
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


