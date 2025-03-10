package appname.view.leaderboard;

import javafx.geometry.Insets;
import javafx.scene.layout.BorderPane;

import java.awt.*;

public class LudusRomanusLeaderboardView extends BorderPane {
    private MenuItem rank;
    private MenuItem playerName;
    private MenuItem wins;
    private MenuItem losses;
    private MenuItem winRate;
    private MenuItem averageMoveCount;
    private MenuItem averageTurnDuration;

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

    }
    private void layoutNodes() {
        final Menu fileMenu = new Menu();
        fileMenu.add(rank);
        final MenuBar menuBar = new MenuBar();
        menuBar.add(fileMenu);
        setTop(menuBar);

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
}
