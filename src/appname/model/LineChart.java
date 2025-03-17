package appname.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class LineChart {
    DataBase db = new DataBase();



    public Double[] getLineChartValues(int game_id) {
        String query = """
            SELECT duration
            FROM turns
            WHERE game_id = ?;
    """;

        // List to store the duration values retrieved from the database
        ArrayList<Double> durationsList = new ArrayList<>();

        try (PreparedStatement stm = db.connection.prepareStatement(query)) {
            stm.setInt(1, game_id);  // Set the game_id parameter for the query
            ResultSet result = stm.executeQuery();

            while (result.next()) {
                // Add each duration value to the list
                durationsList.add(result.getDouble("duration"));
            }

            result.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching duration values for the game!", e);
        }

        Double[] durationsArray = new Double[durationsList.size()];
        for (int i = 0; i < durationsList.size(); i++) {
            durationsArray[i] = durationsList.get(i);
        }

        return durationsArray;
    }

}
