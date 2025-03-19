package appname.view.rules;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

public class LudusRomanusRulesView extends BorderPane {
    private Button back;
    private TextArea textArea;

    public LudusRomanusRulesView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        back = new Button("MAIN MENU");
        back.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        textArea = new TextArea("The game occurs in two phases, a placement phase and a movement phase.\n" +
                "\n" +
                "During the placement phase, both players alternate in turns placing two of that player’s 16 square tiles anywhere on the board without restriction except that no two tiles may occupy the same space. When both players have placed all 16 tiles on the board, in the same order, the players each place his dux-- the cylindrical piece-- on the board in turn. During this portion of the game, no captures are made.\n" +
                "\n" +
                "So much is described in the manufacturer’s rules. What is not stated is that, first, players may choose whichever player to go first in whatever manner the two players prefer-- the same player going first in both phases of the game-- and, second, that the implicit reason captures do not occur during this phase of the game is because a piece must be moved in order to make a capture. This follows the universal rule for games using custodial capture as this game does, a point whose mention would greatly clarify the nature of game-play. Admittedly, a later statement made could be construed to indicate this, but the same statement might not be. The real problem of rules clarity however lies in an important omission associated with the movement phase of play.\n" +
                "\n" +
                "All regular tile pieces move exactly one space in any direction horizontally or vertically but not diagonally. The dux may either move in this manner or horizontally or vertically (but again not diagonally) jump over a single piece of either color into an adjacent space. The jumping move does not itself result in a capture necessarily in that the dux both captures and is captured like any ordinary piece. As mentioned, capture is custodial. This means that a capture is made so that the captured piece is removed from the board whenever a player moves his piece such that the piece becomes horizontally or vertically (not diagonally) immediately adjacent to an enemy piece which has another piece belonging to the same player making the move, i.e., a friendly piece, immediately on the other side so that the two pieces horizontally or vertically sandwich an enemy piece between them. If one makes a capture, one must take another turn, i.e., move again. The object of play is to capture all of one’s opponent’s pieces, the 16 tiles and the dux, although a player left with a single playing piece among the 17 total can make no more captures and hence loses whether the seventh capture is made or not.\n" +
                "\n" +
                "The primary omission in these rules lies in the fact that two situations may occur, either that a player has no legal move or that through th course of play the placement of pieces becomes segregated across the board so that no more captures are possible. The former less frequently and the latter often will occur in play. The natural solution is to adopt the rules by which these situations are dealt with in the game of which this is a variant. By that standard, a player with no legal move most often loses, although some variants cause him to simply lose a turn or instead and so on until he has a legal move and in one instance a variant allows him to remove one of his opponent’s pieces from the board such that he has a legal move which he then must make. In the last instance, the removal of the piece from the board is considered a capture. Each of these solutions works but players must obviously agree upon a unique solution before commencing the game. The two most viable solutions for the situation of a board blocked so that no more captures are possible are either the to end the game at that point, the player having then captured more of his opponent’s pieces winning the game. The alternative, which seems preferable to me in that it does not fundamentally change the game, is that both players in turns (starting with the player hose turn it would otherwise be) choose a piece belonging to his opponent which is then captured and this procedure continues until the player whose turn it is has a legal move. My suggestion of a standard rule for each of these two situations is respectively that a player without a legal move captures an enemy piece of his choice so long as it gives him at least one legal move to remove it from the board and then, removing that piece from the board as usual, makes the move or one of the moves thereby permitted. The solution to the latter situation then becomes merely a generalization of this principle. The distinction lies in the fact that a blockage by definition precludes passage from portion of the board to the other such that no additional captures are possible even if players both have legal moves to make. The characteristic feature of this situation is that the pieces of the board are sharply separated into two regions, one containing all pieces belonging to one player and the other containing all pieces belonging to the other player without means of pieces passing from one to the other.");

        textArea.setMaxSize(600.0,400.0);
        setCenter(textArea);

        textArea.setFont(customFont);
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setStyle("-fx-background-color: rgb(207,171,128); " +
                "-fx-color-inner-background: rgba(0,0,0,0);" +
                "-fx-border-color: rgb(216,183,149) " );


    }

    private void layoutNodes() {
        setBottom(back);
        setAlignment(back, Pos.BOTTOM_CENTER);
    }
    Button getButton(){
        return back;
    }
}


