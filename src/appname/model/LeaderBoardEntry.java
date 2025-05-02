package appname.model;
import javafx.beans.property.*;


/**
 * <h3>Represents a single leaderboard entry containing a player's statistics.</h3>
 */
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

    /**
     * @return The player's name.
     */
    public String getPlayerName() { return playerName.get(); }
    /**
     * @return Total games played.
     */
    public int getTotalGames() { return totalGames.get(); }
    /**
     * @return Total wins.
     */
    public int getTotalWins() { return totalWins.get(); }
    /**
     * @return Total losses.
     */
    public int getTotalLosses() { return totalLosses.get(); }
    /**
     * @return Win percentage.
     */
    public double getWinPercentage() { return winPercentage.get(); }
    /**
     * @return Total number of moves.
     */
    public int getTotalMoves() { return totalMoves.get(); }
    /**
     * @return Average moves per game.
     */
    public double getAvgMoves() { return avgMoves.get(); }
    /**
     * @return Average duration per turn.
     */
    public double getAvgTurnDuration() { return avgTurnDuration.get(); }

    /**
     * @return Player name property for binding.
     */
    public StringProperty playerNameProperty() { return playerName; }
    /**
     * @return Total games property for binding.
     */
    public IntegerProperty totalGamesProperty() { return totalGames; }
    /**
     * @return Total wins property for binding.
     */
    public IntegerProperty totalWinsProperty() { return totalWins; }
    /**
     * @return Total losses property for binding.
     */
    public IntegerProperty totalLossesProperty() { return totalLosses; }
    /**
     * @return Win percentage property for binding.
     */
    public DoubleProperty winPercentageProperty() { return winPercentage; }
    /**
     * @return Total moves property for binding.
     */
    public IntegerProperty totalMovesProperty() { return totalMoves; }
    /**
     * @return Average moves property for binding.
     */
    public DoubleProperty avgMovesProperty() { return avgMoves; }
    /**
     * @return Average turn duration property for binding.
     */
    public DoubleProperty avgTurnDurationProperty() { return avgTurnDuration; }
}