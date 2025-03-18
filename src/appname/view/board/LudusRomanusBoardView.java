package appname.view.board;

import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class LudusRomanusBoardView extends GridPane {

    private static final int SIZE = 8;
    private static final int TILE_SIZE = 50;
    private static final StackPane[][] grid = new StackPane[SIZE][SIZE];


    public LudusRomanusBoardView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Image image = new Image(getClass().getResource("/tile.jpg").toExternalForm());

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                StackPane square = new StackPane();
                square.setPrefSize(TILE_SIZE, TILE_SIZE);
                square.setAlignment(Pos.CENTER);

                Rectangle background = new Rectangle(TILE_SIZE, TILE_SIZE);
                background.setFill(Color.TRANSPARENT);

                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(TILE_SIZE);
                imageView.setFitHeight(TILE_SIZE);
                imageView.setPreserveRatio(true);

                square.getChildren().addAll(imageView, background);
                grid[row][col] = square;
                add(square, col, row);
            }
        }
        setGridLinesVisible(true);
    }



    private void layoutNodes() {
        setAlignment(Pos.CENTER);
    }

    public static StackPane[][] getGrid() {
        return grid;
    }

    public int getSize() {
        return SIZE;
    }

}


