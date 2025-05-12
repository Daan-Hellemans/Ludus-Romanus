package appname.view.board;
import appname.model.Model;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 * <h3>Responsible for rendering the board and its components.</h3>
 */
public class LudusRomanusBoardView extends VBox {

    private static final int SIZE = 8;
    private static final int TILE_SIZE = 50;
    private static final StackPane[][] grid = new StackPane[SIZE][SIZE];
    private Button dummyButton;

    public LudusRomanusBoardView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        Image image = new Image(getClass().getResource("/tile.jpg").toExternalForm());

        dummyButton = new Button("Main Menu");
        dummyButton.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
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
                gridPane.add(square, col, row);
            }
        }

        gridPane.setGridLinesVisible(true);

        Region spacer = new Region();
        spacer.setPrefWidth(150);
        HBox hbox = new HBox(10);
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(gridPane, spacer, dummyButton);

        this.getChildren().add(hbox);
        this.setAlignment(Pos.CENTER);
    }

    private void layoutNodes() {
    }

    Button getButton() {
        return dummyButton;
    }

    public static StackPane[][] getGrid() {
        return grid;
    }

    public int getSize() {
        return SIZE;
    }
}
