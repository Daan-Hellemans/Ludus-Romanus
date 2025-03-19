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

        ArrayList<Double> durationsList = new ArrayList<>();

        try (PreparedStatement stm = db.connection.prepareStatement(query)) {
            stm.setInt(1, game_id);
            ResultSet result = stm.executeQuery();

            while (result.next()) {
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
    public Double[] getValues() {
        String query = """
        SELECT duration
        FROM turns
    """;

        ArrayList<Double> durationsList = new ArrayList<>();

        try (PreparedStatement stm = db.connection.prepareStatement(query)) {
            ResultSet result = stm.executeQuery();

            while (result.next()) {
                durationsList.add(result.getDouble("duration"));
            }

            result.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching duration values from turns table!", e);
        }

        Double[] durationsArray = new Double[durationsList.size()];
        for (int i = 0; i < durationsList.size(); i++) {
            durationsArray[i] = durationsList.get(i);
        }

        return durationsArray;
    }


}
