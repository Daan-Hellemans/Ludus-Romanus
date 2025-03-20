package appname.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

public class LineChart {
    DataBase db = new DataBase();
    private Double lowOutliers;
    private Double highOutliers;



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
    public void findOutlierBounds(Double[] data) {
        if (data == null || data.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements");
        }

        Arrays.sort(data);

        double q1 = findMedian(data, 0, data.length / 2 - 1);
        double q3 = findMedian(data, (data.length + 1) / 2, data.length - 1);

        double iqr = q3 - q1;

        double lowerBound = q1 - 1.5 * iqr;
        double upperBound = q3 + 1.5 * iqr;
        this.lowOutliers = lowerBound;
        this.highOutliers = upperBound;


    }

    private double findMedian(Double[] array, int start, int end) {
        int length = end - start + 1;
        int middle = start + length / 2;
        if (length % 2 == 0) {
            return (array[middle - 1] + array[middle]) / 2.0;
        } else {
            return array[middle];
        }
    }

    public Double getLowOutliers() {
        return lowOutliers;
    }

    public Double getHighOutliers() {
        return highOutliers;
    }
}
