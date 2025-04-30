package appname.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Leaderboard {
    private DataBase db = new DataBase();

    public List<LeaderBoardEntry> getLeaderBoard() throws SQLException {
        DataBase.getConnection();

        String query = """
        SELECT p.player_name, p.player_id,
               COALESCE(COUNT(DISTINCT gs.game_id), 0) AS total_games_played,
               COALESCE(SUM(CASE WHEN gs.winner = p.player_id THEN 1 ELSE 0 END), 0) AS total_wins,
               COALESCE(SUM(CASE WHEN gs.winner != p.player_id AND gs.winner IS NOT NULL THEN 1 ELSE 0 END), 0) AS total_losses,
               COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN 1 ELSE 0 END), 0) AS total_moves,
               COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN t.turns_id END), 0) AS total_turns,
               COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN t.duration ELSE 0 END), 0) AS total_duration,
               COALESCE(AVG(CASE WHEN gs.player_id = p.player_id THEN t.turns_id END), 0) AS avg_moves
        FROM players p
        LEFT JOIN game_sessions gs ON p.player_id = gs.player_id
        LEFT JOIN turns t ON gs.game_id = t.game_id
        GROUP BY p.player_name, p.player_id
    """;

        List<LeaderBoardEntry> leaderboardData = new ArrayList<>();

        try (PreparedStatement stm = db.connection.prepareStatement(query)) {
            ResultSet result = stm.executeQuery();

            while (result.next()) {
                String playerName = result.getString(1);
                int totalGamesPlayed = result.getInt(3);
                int totalLosses = result.getInt(5);
                int totalWins = totalGamesPlayed - totalLosses;
                int totalMoves = result.getInt(6);
                double avgMoves = totalGamesPlayed > 0 ? (double) totalMoves / totalGamesPlayed : 0;
                long totalDuration = result.getLong(8);
                int totalTurns = result.getInt(9);
                double avgTurnDuration = totalTurns > 0 ? (double) totalDuration / totalTurns : 0;

                avgMoves = Math.round(avgMoves * 100.0) / 100.0;
                avgTurnDuration = Math.round(avgTurnDuration * 100.0) / 100.0;

                leaderboardData.add(new LeaderBoardEntry(playerName, totalGamesPlayed, totalWins,
                        totalLosses, totalMoves, avgMoves, avgTurnDuration));
            }
            result.close();
        } catch (SQLException e) {
            throw new RuntimeException("The leaderboard couldn't be displayed!", e);
        }

        return leaderboardData;
    }
}