package appname.model;

import javafx.beans.property.*;

public class LeaderBoardEntry {
    private final SimpleStringProperty playerName;
    private final SimpleIntegerProperty totalGames;
    private final SimpleIntegerProperty totalWins;
    private final SimpleIntegerProperty totalLosses;
    private final SimpleDoubleProperty winPercentage;
    private final SimpleIntegerProperty totalMoves;
    private final SimpleDoubleProperty avgMoves;
    private final SimpleDoubleProperty avgTurnDuration;

    public LeaderBoardEntry(String playerName, int totalGames, int totalWins, int totalLosses,
                            int totalMoves, double avgMoves, double avgTurnDuration) {
        this.playerName = new SimpleStringProperty(playerName);
        this.totalGames = new SimpleIntegerProperty(totalGames);
        this.totalWins = new SimpleIntegerProperty(totalWins);
        this.totalLosses = new SimpleIntegerProperty(totalLosses);
        this.winPercentage = new SimpleDoubleProperty(Math.round((totalGames > 0 ? (double) totalWins / totalGames * 100 : 0)*100.0)/100.0);

        this.totalMoves = new SimpleIntegerProperty(totalMoves);
        this.avgMoves = new SimpleDoubleProperty(avgMoves);
        this.avgTurnDuration = new SimpleDoubleProperty(avgTurnDuration);
    }

    public String getPlayerName() { return playerName.get(); }
    public int getTotalGames() { return totalGames.get(); }
    public int getTotalWins() { return totalWins.get(); }
    public int getTotalLosses() { return totalLosses.get(); }
    public double getWinPercentage() { return winPercentage.get(); }
    public int getTotalMoves() { return totalMoves.get(); }
    public double getAvgMoves() { return avgMoves.get(); }
    public double getAvgTurnDuration() { return avgTurnDuration.get(); }

    public StringProperty playerNameProperty() { return playerName; }
    public IntegerProperty totalGamesProperty() { return totalGames; }
    public IntegerProperty totalWinsProperty() { return totalWins; }
    public IntegerProperty totalLossesProperty() { return totalLosses; }
    public DoubleProperty winPercentageProperty() { return winPercentage; }
    public IntegerProperty totalMovesProperty() { return totalMoves; }
    public DoubleProperty avgMovesProperty() { return avgMoves; }
    public DoubleProperty avgTurnDurationProperty() { return avgTurnDuration; }
}