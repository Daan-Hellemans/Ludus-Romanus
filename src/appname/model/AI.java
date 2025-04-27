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

    public AI(Difficulty difficulty, LudusRomanusBoardView view) {
        super("Bot");
        this.difficulty = difficulty;
        this.view = view;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public LudusRomanusBoardView getView() {
        return view;
    }
}




