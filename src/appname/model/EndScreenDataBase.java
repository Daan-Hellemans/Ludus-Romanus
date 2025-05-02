package appname.model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * <h3>Handles database queries related to the end screen summary of the game.</h3>
 */
public class EndScreenDataBase {

    /**
     * <h3>Retrieves detailed statistics for a completed game, including winner, total moves, total duration, and average duration per move.</h3>
     * @param game_id The ID of the game
     * @return A string containing game details.
     */
    public String endScreen(int game_id) {
        String query = """
            SELECT p.player_name, 
                   p.player_id, 
                   gs.game_id,
                   gs.winner AS winner_id, 
                   w.player_name AS winner_name,
                   COALESCE(SUM(CASE WHEN gs.player_id = p.player_id THEN 1 ELSE 0 END), 0) AS total_moves,
                   COALESCE(SUM(t.duration), 0) AS total_duration,
                   COALESCE(COUNT(t.turns_id), 0) AS total_turns,
                   COALESCE(SUM(t.duration) / NULLIF(COUNT(t.turns_id), 0), 0) AS avg_duration_per_move
            FROM players p
            LEFT JOIN game_sessions gs ON p.player_id = gs.player_id
            LEFT JOIN turns t ON gs.game_id = t.game_id
            LEFT JOIN players w ON gs.winner = w.player_id
            WHERE gs.game_id = ?
            GROUP BY p.player_name, p.player_id, gs.game_id, gs.winner, w.player_name;
        """;

        StringBuilder gameDetails = new StringBuilder();

        try (
                Connection conn = DataBase.getConnection(); // ✅ get a fresh connection
                PreparedStatement stm = conn.prepareStatement(query)
        ) {
            stm.setInt(1, game_id);
            try (ResultSet result = stm.executeQuery()) {
                if (result.next()) {
                    String winnerName = result.getString("winner_name");
                    int totalMoves = result.getInt("total_moves");
                    long totalDuration = result.getLong("total_duration");
                    int totalTurns = result.getInt("total_turns");
                    double avgDurationPerMove = result.getDouble("avg_duration_per_move");

                    gameDetails.append(String.format("Game ID: %d\n", game_id));
                    if(winnerName == null) {
                        gameDetails.append(String.format("Winner Name: AI\n" ));
                    }
                    else {
                        gameDetails.append(String.format("Winner: %s\n", winnerName));

                    }
                    gameDetails.append(String.format("Total Moves: %d\n", totalMoves));
                    gameDetails.append(String.format("Total Game Duration: %d seconds\n", totalDuration));
                    gameDetails.append(String.format("Average Duration per Move: %.2f seconds\n", avgDurationPerMove));
                } else {
                    gameDetails.append("No game found with the given Game ID.\n");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching game details!", e);
        }

        return gameDetails.toString();
    }
}
