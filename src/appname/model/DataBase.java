package appname.model;

import java.sql.*;
import java.util.List;

public class DataBase {
    private static final String URL = "jdbc:postgresql://10.134.178.24:5432/game";
    private static final String USER = "game";
    private static final String PASSWORD = "7sur7";


    public static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed.");
                connection = null;
            } catch (SQLException e) {
                throw new RuntimeException("Failed to close the database connection!", e);
            }
        }
    }

    public void endScreen(int game_id) {


    }

    public int saveGame(int player_id, List<Move> moves) {
        int gameId = -1;
        String insertGameSQL = "INSERT INTO Game_sessions (player_id, duration, game_status) VALUES (?, ?, ?) RETURNING game_id";
        String insertTurnSQL = "INSERT INTO Turns (game_id, duration) VALUES (?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement gameStmt = conn.prepareStatement(insertGameSQL);
             PreparedStatement turnStmt = conn.prepareStatement(insertTurnSQL)) {

            int totalDuration = moves.stream().mapToInt(Move::getDuration).sum();

            gameStmt.setInt(1, player_id);
            gameStmt.setInt(2, totalDuration);
            gameStmt.setBoolean(3, false);

            ResultSet rs = gameStmt.executeQuery();
            if (rs.next()) {
                gameId = rs.getInt(1);
            } else {
                throw new SQLException("Failed to retrieve game ID.");
            }

            for (Move move : moves) {
                turnStmt.setInt(1, gameId);
                turnStmt.setInt(2, move.getDuration());
                turnStmt.executeUpdate();
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }

        return gameId;
    }

    public void savePlayer(String player_name) {
        String checkPlayerSQL = "SELECT player_id FROM Players WHERE player_name = ?";
        String insertPlayerSQL = "INSERT INTO Players (player_name) VALUES (?)";

        try (Connection conn = getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkPlayerSQL);
             PreparedStatement insertStmt = conn.prepareStatement(insertPlayerSQL)) {

            checkStmt.setString(1, player_name);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
            } else {
                insertStmt.setString(1, player_name);
                insertStmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}