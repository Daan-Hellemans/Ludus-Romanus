package appname.view.rules;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

/**
 * <h3>Displays the rules of the game.</h3>
 */
public class LudusRomanusRulesView extends BorderPane {
    private Button back;
    private TextArea rulesTextArea;

    public LudusRomanusRulesView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        back = new Button("MAIN MENU");
        back.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        rulesTextArea = new TextArea();
        rulesTextArea.setEditable(false);
        rulesTextArea.setWrapText(true);
        rulesTextArea.getStyleClass().add("rules-text-area");
        rulesTextArea.setPrefWidth(600);
        rulesTextArea.setPrefHeight(400);
        rulesTextArea.setStyle("-fx-font-family: '" + customFont.getName() + "'; -fx-font-size: 16px; -fx-background-color: white;");

        rulesTextArea.setText("""
Ludus Romanus is an abstract two-player strategy game played on a board, usually 8×8 squares. Each player has 12 pieces ("men") and one special piece ("dux"). 
Players set up their pieces in the first rows on their side, placing the dux near the center. 
Pieces move like a rook in chess: any number of squares vertically or horizontally without jumping. 
Capturing occurs when an enemy piece is trapped between two of your pieces on opposite sides. 
The dux cannot be captured but can be immobilized by surrounding it on all four sides, resulting in victory. 
The game ends if no captures happen in 30 moves, with the winner being the player who has more pieces left. 
Special moves allow a piece to move between two enemy pieces if it results in trapping one.
""");
    }

    private void layoutNodes() {
        setCenter(rulesTextArea);
        setBottom(back);
        setAlignment(back, Pos.BOTTOM_CENTER);
    }

    Button getButton() {
        return back;
    }
}