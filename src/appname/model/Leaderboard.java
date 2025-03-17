package appname.model;
import java.sql.*;
import java.util.ArrayList;


public class Leaderboard {
    private DataBase db = new DataBase();

    public String filterName(String name) {
        String query = """
                SELECT p.player_name, p.player_id
                FROM players p
                WHERE lower(p.player_name) LIKE ?
    """;

        StringBuilder leaderboard = new StringBuilder();

        try (PreparedStatement stm = db.connection.prepareStatement(query)) {
            stm.setString(1, "%" + name.toLowerCase() + "%"); // Use parameterized query to prevent SQL injection
            ResultSet result = stm.executeQuery();

            int place = 1;
            while (result.next()) {
                leaderboard.append(String.format("%-5d %-20s %d%n", place, result.getString(1), result.getInt(2)));
                place++;
            }
            result.close();
        } catch (SQLException e) {
            throw new RuntimeException("The leaderboard couldn't be displayed!", e);
        }

        return leaderboard.toString().isEmpty() ? "No results found.\n" : leaderboard.toString();
    }
}
