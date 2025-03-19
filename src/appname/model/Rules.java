package appname.model;

import appname.view.board.LudusRomanusBoardView;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

// should be interface
public interface Rules {

    boolean checkValidMove(Placement place);
    boolean checkGameState();
    void processMove(Placement place);

}

