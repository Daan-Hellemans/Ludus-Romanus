package appname.model;
import appname.view.board.LudusRomanusBoardView;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.Random;

/**
 * <h3>Represents the AI in the game.</h3>
 */
public class AI extends Player {
    private Difficulty difficulty;
    private final LudusRomanusBoardView view;

    public AI(Difficulty difficulty, LudusRomanusBoardView view) {
        super("Bot");
        this.difficulty = difficulty;
        this.view = view;
    }

    /**
     * <h3>Gets the AI's current difficulty level.</h3>
     * @return The difficulty level.
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /**
     * <h3>Sets the AI's difficulty level.</h3>
     * @param difficulty The new difficulty level
     */
    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * <h3>Gets the game board view associated with the AI.</h3>
     * @return The game board view.
     */
    public LudusRomanusBoardView getView() {
        return view;
    }
}




