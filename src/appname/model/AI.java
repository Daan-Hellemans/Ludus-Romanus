package appname.model;


import appname.view.board.LudusRomanusBoardView;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.Random;

public class AI extends Player {
    private Difficulty difficulty;
    private final LudusRomanusBoardView view;
    private boolean blocksPlaced;
    private boolean aiTurn;

    public AI(Difficulty difficulty, LudusRomanusBoardView view) {
        super("Bot");
        this.difficulty = difficulty;
        this.view = view;
    }

    public void placeBlocks() {
        StackPane[][] grid = view.getGrid();
        int count = 0;
        Random random = new Random();
        int rows = grid.length;
        int cols = grid[0].length;

        while (count < 2) {
            int randomRow = random.nextInt(rows);
            int randomCol = random.nextInt(cols);
            StackPane square = grid[randomRow][randomCol];

            for (Node nodeRect : square.getChildren()) {
                if (nodeRect instanceof Rectangle rect) {
                    if (!rect.getFill().equals(Color.BLUE) && !rect.getFill().equals(Color.DARKRED)) {
                        rect.setFill(Color.DARKRED);
                        count += 1;
                    }
                }
            }
        }

        blocksPlaced = true;
        setAiTurn(false);
    }

    public void aiMakeMove() {
        StackPane[][] grid = view.getGrid();
        int count = 0;
        Random random = new Random();
        int rows = grid.length;
        int cols = grid[0].length;

        int randomRow = random.nextInt(rows);
        int randomCol = random.nextInt(cols);
        StackPane square = grid[randomRow][randomCol];

        for (Node nodeRect : square.getChildren()) {
            if (nodeRect instanceof Rectangle rect) {
                if (!rect.getFill().equals(Color.BLUE) && !rect.getFill().equals(Color.DARKRED) && !rect.getFill().equals(Color.GOLD) && !rect.getFill().equals(Color.GREY)) {
                    rect.setFill(Color.GREY);
                }
            }
        }

        setAiTurn(false);
    }



    public boolean isBlocksPlaced() {
        return blocksPlaced;
    }

    public void setBlocksPlaced(boolean blocksPlaced) {
        this.blocksPlaced = blocksPlaced;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public boolean isAiTurn() {
        return aiTurn;
    }

    public void setAiTurn(boolean aiTurn) {
        this.aiTurn = aiTurn;
    }
}
