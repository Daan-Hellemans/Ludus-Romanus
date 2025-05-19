package appname.view.board;

import appname.model.Model;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

public class LudusRomanusBoardView extends VBox {

    private final int boardLen;    // X  (columns)
    private final int boardHei;    // Y  (rows)
    private final StackPane[][] grid;
    private final Button mainMenuBtn;

    public LudusRomanusBoardView(Model model) {
        this.boardLen = model.getGameSession().getGame().getBoard().getBoardLength();
        this.boardHei = model.getGameSession().getGame().getBoard().getBoardHeight();
        this.grid     = new StackPane[boardLen][boardHei];

        Font font = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);
        Image tile = new Image(getClass().getResource("/tile.jpg").toExternalForm());

        mainMenuBtn = new Button("Main Menu");
        mainMenuBtn.setStyle("-fx-font-family:'" + font.getName() + "';");

        GridPane gp = new GridPane();
        gp.setAlignment(Pos.CENTER);

        // after some modifications had to correct orientation: y first (rows) then x axis (cols)
        for (int row = 0; row < boardHei; row++) {
            for (int col = 0; col < boardLen; col++) {
                StackPane cell = new StackPane();
                cell.setPrefSize(50, 50);
                cell.setAlignment(Pos.CENTER);

                ImageView iv = new ImageView(tile);
                iv.setFitWidth(50);
                iv.setFitHeight(50);
                iv.setPreserveRatio(true);

                Rectangle bg = new Rectangle(50, 50);
                bg.setFill(Color.TRANSPARENT);

                cell.getChildren().addAll(iv, bg);
                grid[col][row] = cell;
                gp.add(cell, col, row);
            }
        }
        gp.setGridLinesVisible(true);

        Region spacer = new Region();
        spacer.setPrefWidth(150);
        HBox hbox = new HBox(10, gp, spacer, mainMenuBtn);
        hbox.setAlignment(Pos.CENTER);

        getChildren().add(hbox);
        setAlignment(Pos.CENTER);
    }


    public StackPane[][] getGrid(){
        return grid;
    }
    public int getBoardLength(){
        return boardLen;
    }
    public int getBoardHeight(){
        return boardHei;
    }
    Button getButton(){
        return mainMenuBtn;
    }
}
