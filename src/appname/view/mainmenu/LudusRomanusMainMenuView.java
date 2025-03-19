package appname.view.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class LudusRomanusMainMenuView extends BorderPane {
    private Button button1, button2, button3, button4, button5;

    public LudusRomanusMainMenuView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);
        button1 = new Button("MAIN MENU");
        button1.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        button2 = new Button("Continue");
        button2.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        button3 = new Button("Game Rules");
        button3.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        button4 = new Button("Leaderboard");
        button4.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        button5 = new Button("END SCREEN TEST LOCATION");
        button5.setStyle("-fx-font-family: '" + customFont.getName() + "';");


        // Optional: Add event handlers to the buttons
        button1.setOnAction(e -> startNewGame());
        button2.setOnAction(e -> continueGame());
        button3.setOnAction(e -> showGameRules());
        button4.setOnAction(e -> showLeaderboard());
        button5.setOnAction(e -> endScreen());
    }

    private void layoutNodes() {
        VBox buttonBox = new VBox(10, button1, button2, button3, button4, button5);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20));
        setCenter(buttonBox);
    }

    // Methods for button actions (you can replace these with actual logic)
    private void startNewGame() {
        System.out.println("New Game Started!");
    }

    private void continueGame() {
        System.out.println("Continuing game...");
    }

    private void showGameRules() {
        System.out.println("Displaying Game Rules...");
    }

    private void showLeaderboard() {
        System.out.println("Showing Leaderboard...");
    }

    private void endScreen() {
        System.out.println("Test end screen...");
    }

    // Getter methods for buttons
    public Button getPlayButton() {
        return button1;
    }

    public Button getRulesButton() {
        return button3;
    }

    public Button getLeaderboardButton() {
        return button4;
    }

    public Button getEndScreenButton() {
        return button5;
    }
}
