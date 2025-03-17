package appname.model;

import appname.view.board.LudusRomanusBoardView;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import static com.sun.org.apache.xalan.internal.xsltc.compiler.util.Type.Node;

// should be interface
public class Rules {



    public static boolean checkValidMove(Placement place){
        Pos start = place.getStartPos();
        Pos end = place.getEndPos();

        int startX = start.getPosX();
        int startY = start.getPosY();
        int endX = end.getPosX();
        int endY = end.getPosY();

        StackPane[][] grid = LudusRomanusBoardView.getGrid();

        if (startX != endX && startY != endY) {
            return false;
        }

        int dx = Integer.compare(endX, startX);
        int dy = Integer.compare(endY, startY);

        int x = startX + dx;
        int y = startY + dy;


        // make sure there's no obstacles on the way
        while (x != endX || y != endY) {
            StackPane tile = grid[y][x];

            for (Node node : tile.getChildren()) {
                if (node instanceof Rectangle rect) {
                    if (rect.getFill() == Color.DARKRED) {
                        return false;
                    }
                }
            }

            x += dx;
            y += dy;
        }

        // Check if target tile is free
        StackPane targetTile = grid[endY][endX];
        for (Node node : targetTile.getChildren()) {
            if (node instanceof Rectangle rect) {
                if (rect.getFill() == Color.GOLD || rect.getFill() == Color.GREY || rect.getFill() == Color.DARKRED) {
                    return false;
                }
            }
        }

        return true;

    }
    public boolean checkGameState(){
        return true;
    }

    public void processMove(Placement place){

    }

}
