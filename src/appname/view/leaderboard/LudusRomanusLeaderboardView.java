package appname.view.leaderboard;

import javafx.geometry.Insets;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;

public class LudusRomanusLeaderboardView extends BorderPane {
    private MenuItem rank;
    private MenuItem playerName;
    private MenuItem wins;
    private MenuItem losses;
    private MenuItem winRate;
    private MenuItem averageMoveCount;
    private MenuItem averageTurnDuration;
    private TextArea leaderboardTextArea;

    public LudusRomanusLeaderboardView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        rank = new MenuItem("Rank");
        playerName = new MenuItem("Player Name");
        wins = new MenuItem("Wins");
        losses = new MenuItem("Losses");
        winRate = new MenuItem("WinRate");
        averageMoveCount = new MenuItem("Average Move Count");
        averageTurnDuration = new MenuItem("Average Turn Duration");

        leaderboardTextArea = new TextArea();
        leaderboardTextArea.setEditable(false);
        leaderboardTextArea.setWrapText(true);
        leaderboardTextArea.setStyle("-fx-background-color: rgba(255,255,255,0); " +
                "-fx-control-inner-background: #fff5de; " +
                "-fx-border-color: rgba(255,255,255,0); " +
                "-fx-text-fill: #ed21cd;"+
                "-fx-font-weight: bold;"+
                "-fx-font-style: italic;"+
                "-fx-font-size: 40px;"+
                "-fx-padding: 100px;");
    }

    private void layoutNodes() {
        final Menu fileMenu = new Menu("Filter", null, playerName, wins, losses, winRate, averageMoveCount, averageTurnDuration);
        final MenuBar menuBar = new MenuBar(fileMenu);
        setTop(menuBar);
        setCenter(leaderboardTextArea);
        BorderPane.setMargin(menuBar, new Insets(0.0, 0.0, 100.0, 0.0));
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
}