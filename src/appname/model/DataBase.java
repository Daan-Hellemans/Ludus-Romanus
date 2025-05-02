package appname.model;
import java.sql.*;
import java.util.List;

/**
 * <h3>Provides database connection utilities and methods to manage game sessions and player data.</h3>
 * <h4>Handles saving games, adding players, and fetching player IDs from a PostgreSQL database.</h4>
 */
public class DataBase {
    private static final String URL = "jdbc:postgresql://10.134.178.24:5432/game";
    private static final String USER = "game";
    private static final String PASSWORD = "7sur7";
    public static Connection connection;

    /**
     * <h3>Establishes and returns a new database connection.</h3>
     * @return a new {@link Connection} to the database.
     * @throws SQLException if a database access error occurs.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * <h3>Closes the provided database connection if it's not null.</h3>
     * @param conn The database connection to close
     * @throws RuntimeException if closing the connection fails.
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                throw new RuntimeException("Failed to close the database connection!", e);
            }
        }
    }

    /**
     * <h3>Saves a completed game session and its turns to the database.</h3>
     * @param player_id The ID of the player
     * @param durations A list of turn durations
     * @param winner The ID of the winner ( 0 for player, 1 for AI)
     * @return The generated game ID, or -1 if saving fails.
     */
    public int saveGame(int player_id, List<Integer> durations, int winner) {
        int gameId = -1;
        String insertGameSQL = "INSERT INTO Game_sessions (player_id, duration, game_status, winner) VALUES (?, ?, ?, ?) RETURNING game_id";
        String insertTurnSQL = "INSERT INTO Turns (game_id, duration) VALUES (?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement gameStmt = conn.prepareStatement(insertGameSQL);
             PreparedStatement turnStmt = conn.prepareStatement(insertTurnSQL)) {

            int totalDuration = durations.stream().mapToInt(Integer::intValue).sum();

            gameStmt.setInt(1, player_id);
            gameStmt.setInt(2, totalDuration);
            gameStmt.setBoolean(3, false);
            gameStmt.setInt(4, winner);

            ResultSet rs = gameStmt.executeQuery();
            if (rs.next()) {
                gameId = rs.getInt(1);
            } else {
                throw new SQLException("Failed to retrieve game ID.");
            }

            for (Integer duration : durations) {
                turnStmt.setInt(1, gameId);
                turnStmt.setInt(2, duration);
                turnStmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return gameId;
    }

    /**
     * <h3>Adds a new player to the {@code Players} table if the player does not already exist.</h3>
     * @param player_name The name of the player to add
     */
    public void savePlayer(String player_name) {
        String checkPlayerSQL = "SELECT player_id FROM Players WHERE player_name = ?";
        String insertPlayerSQL = "INSERT INTO Players (player_name) VALUES (?)";

        try (Connection conn = getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkPlayerSQL);
             PreparedStatement insertStmt = conn.prepareStatement(insertPlayerSQL)) {

            checkStmt.setString(1, player_name);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                insertStmt.setString(1, player_name);
                insertStmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * <h3>Retrieves the player ID for a given player name.</h3>
     * @param player_name The name of the player
     * @return The player ID, or -1 if the player is not found.
     */
    public int getPlayerID(String player_name) {
        String query = "SELECT player_id FROM Players WHERE player_name = ?";
        int playerId = -1;

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, player_name);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                playerId = rs.getInt("player_id");
            } else {
                System.out.println("Player not found: " + player_name);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return playerId;
    }
}
