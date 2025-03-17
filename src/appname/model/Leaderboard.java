package appname.model;
import java.sql.*;
import java.util.ArrayList;


public class Leaderboard {
    private DataBase db = new DataBase();


    public String filterName(String name) {
        String query = """
            SELECT p.player_name, p.player_id, 
                   COALESCE(COUNT(gs.game_id), 0) AS total_games_played,
                   COALESCE(SUM(CASE WHEN gs.winner = p.player_id THEN 1 ELSE 0 END), 0) AS total_wins,
                   COALESCE(COUNT(gs.game_id), 0) - COALESCE(SUM(CASE WHEN gs.winner = p.player_id THEN 1 ELSE 0 END), 0) AS total_losses, 
                   COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN 1 ELSE 0 END), 0) AS total_moves,
                   COALESCE(AVG(CASE WHEN gs.player_id = p.player_id THEN t.turns_id END), 0) AS avg_moves,
                   COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN t.duration ELSE 0 END), 0) AS total_duration,
                   COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN 1 ELSE 0 END), 0) AS total_turns
            FROM players p
            LEFT JOIN game_sessions gs ON p.player_id = gs.player_id
            LEFT JOIN turns t ON gs.game_id = t.game_id
            WHERE lower(p.player_name) LIKE ?
            GROUP BY p.player_name, p.player_id
    """;

        StringBuilder leaderboard = new StringBuilder();

        try (PreparedStatement stm = db.connection.prepareStatement(query)) {
            stm.setString(1, "%" + name.toLowerCase() + "%"); // Use parameterized query to prevent SQL injection
            ResultSet result = stm.executeQuery();

            int place = 1;
            while (result.next()) {
                int totalGamesPlayed = result.getInt(3);
                int totalWins = result.getInt(4);
                int totalLosses = result.getInt(5);  // Get total losses
                int totalMoves = result.getInt(6);
                double avgMoves = result.getDouble(7);
                long totalDuration = result.getLong(8);
                int totalTurns = result.getInt(9);

                // Calculate average turn duration, ensure no division by zero
                double avgTurnDuration = totalTurns > 0 ? (double) totalDuration / totalTurns : 0;

                // Ensure avgMoves is calculated properly, i.e., if totalGamesPlayed is zero, set avgMoves to zero
                avgMoves = totalGamesPlayed > 0 ? avgMoves : 0;

                double winPercentage = totalGamesPlayed > 0 ? (double) totalWins / totalGamesPlayed * 100 : 0;

                leaderboard.append(String.format("%-5d %-20s %-10d %-10d %-10d %-10.2f%% %-10d %-10.2f %-10.2f%n",
                        place, result.getString(1),
                        totalGamesPlayed, totalWins, totalLosses,
                        winPercentage, totalMoves,
                        avgMoves, avgTurnDuration));
                place++;
            }
            result.close();
        } catch (SQLException e) {
            throw new RuntimeException("The leaderboard couldn't be displayed!", e);
        }

        return leaderboard.toString().isEmpty() ? "No results found.\n" : leaderboard.toString();
    }
    public String getLeaderboardSortBy(int order) {
        String query = """
        SELECT p.player_name, p.player_id, 
               COALESCE(COUNT(gs.game_id), 0) AS total_games_played,
               COALESCE(SUM(CASE WHEN gs.winner = p.player_id THEN 1 ELSE 0 END), 0) AS total_wins,
               COALESCE(COUNT(gs.game_id), 0) - COALESCE(SUM(CASE WHEN gs.winner = p.player_id THEN 1 ELSE 0 END), 0) AS total_losses, 
               COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN 1 ELSE 0 END), 0) AS total_moves,
               COALESCE(AVG(CASE WHEN gs.player_id = p.player_id THEN t.turns_id END), 0) AS avg_moves,
               COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN t.duration ELSE 0 END), 0) AS total_duration,
               COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN 1 ELSE 0 END), 0) AS total_turns
        FROM players p
        LEFT JOIN game_sessions gs ON p.player_id = gs.player_id
        LEFT JOIN turns t ON gs.game_id = t.game_id
        GROUP BY p.player_name, p.player_id
    """;
        query += "ORDER BY " + order + " DESC";

        StringBuilder leaderboard = new StringBuilder();

        try (PreparedStatement stm = db.connection.prepareStatement(query)) {
            ResultSet result = stm.executeQuery();

            int place = 1;
            while (result.next()) {
                int totalGamesPlayed = result.getInt(3);
                int totalWins = result.getInt(4);
                int totalLosses = result.getInt(5);  // Get total losses
                int totalMoves = result.getInt(6);
                double avgMoves = result.getDouble(7);
                long totalDuration = result.getLong(8);
                int totalTurns = result.getInt(9);

                // Calculate average turn duration, ensure no division by zero
                double avgTurnDuration = totalTurns > 0 ? (double) totalDuration / totalTurns : 0;

                // Ensure avgMoves is calculated properly, i.e., if totalGamesPlayed is zero, set avgMoves to zero
                avgMoves = totalGamesPlayed > 0 ? avgMoves : 0;

                double winPercentage = totalGamesPlayed > 0 ? (double) totalWins / totalGamesPlayed * 100 : 0;

                leaderboard.append(String.format("%-5d %-20s %-10d %-10d %-10d %-10.2f%% %-10d %-10.2f %-10.2f%n",
                        place, result.getString(1),
                        totalGamesPlayed, totalWins, totalLosses,
                        winPercentage, totalMoves,
                        avgMoves, avgTurnDuration));
                place++;
            }
            result.close();
        } catch (SQLException e) {
            throw new RuntimeException("The leaderboard couldn't be displayed!", e);
        }

        return leaderboard.toString().isEmpty() ? "No results found.\n" : leaderboard.toString();
    }
}
