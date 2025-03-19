package appname.view.leaderboard;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

public class LudusRomanusLeaderboardView extends BorderPane {
    private MenuItem rank;
    private MenuItem playerName;
    private MenuItem wins;
    private MenuItem losses;
    private MenuItem winRate;
    private MenuItem averageMoveCount;
    private MenuItem averageTurnDuration;
    private TextArea leaderboardTextArea;
    private Button menuButton;

    public LudusRomanusLeaderboardView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        menuButton = new Button("MAIN MENU");
        menuButton.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        rank = new MenuItem("Rank");
        rank.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        playerName = new MenuItem("Player Name");
        playerName.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        wins = new MenuItem("Wins");
        wins.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        losses = new MenuItem("Losses");
        losses.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        winRate = new MenuItem("WinRate");
        winRate.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        averageMoveCount = new MenuItem("Average Move Count");
        averageMoveCount.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        averageTurnDuration = new MenuItem("Average Turn Duration");
        averageTurnDuration.setStyle("-fx-font-family: '" + customFont.getName() + "';");


        leaderboardTextArea = new TextArea();
        leaderboardTextArea.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        leaderboardTextArea.setEditable(false);
        leaderboardTextArea.setWrapText(true);
        leaderboardTextArea.setStyle("-fx-background-color: rgba(255,255,255,0); " +
                "-fx-control-inner-background: #fff5de; " +
                "-fx-border-color: rgba(255,255,255,0); " +
                "-fx-text-fill: #000000;"+
                "-fx-font-weight: bold;"+
                "-fx-font-style: italic;"+
                "-fx-font-size: 20px;"+
                "-fx-padding: 100px;");
    }

    private void layoutNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        final Menu fileMenu = new Menu("Filter", null, playerName, wins, losses, winRate, averageMoveCount, averageTurnDuration);
        fileMenu.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        final MenuBar menuBar = new MenuBar(fileMenu);
        menuBar.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        setTop(menuBar);
        setCenter(leaderboardTextArea);
        BorderPane.setMargin(menuBar, new Insets(0.0, 0.0, 100.0, 0.0));
        setBottom(menuButton);
        setAlignment(menuButton, Pos.BOTTOM_CENTER);
    }

    public MenuItem getPlayerName() {
        return playerName;
    }

    public MenuItem getWins() {
        return wins;
    }

    public MenuItem getLosses() {
        return losses;
    }

    public MenuItem getWinRate() {
        return winRate;
    }

    public MenuItem getAverageMoveCount() {
        return averageMoveCount;
    }

    public MenuItem getAverageTurnDuration() {
        return averageTurnDuration;
    }

    public TextArea getLeaderboardTextArea() {
        return leaderboardTextArea;
    }

    public Button getButton() {
        return menuButton;
    }
}


