package appname.model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * <h3>Provides methods to retrieve and analyze game turn durations, and identifies outliers.</h3>
 */
public class LineChart {
    private Double lowOutliers;
    private Double highOutliers;

    /**
     * <h3>Retrieves duration values of all turns for a specific game.</h3>
     * @param game_id The ID of the game session
     * @return An array representing durations of each turn.
     */
    public Double[] getLineChartValues(int game_id) {
        String query = """
            SELECT duration
            FROM turns
            WHERE game_id = ?;
        """;

        ArrayList<Double> durationsList = new ArrayList<>();

        try (
                Connection conn = DataBase.getConnection();
                PreparedStatement stm = conn.prepareStatement(query)
        ) {
            stm.setInt(1, game_id);
            try (ResultSet result = stm.executeQuery()) {
                while (result.next()) {
                    durationsList.add(result.getDouble("duration"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching duration values for the game!", e);
        }

        return durationsList.toArray(new Double[0]);
    }

    /**
     * <h3>Retrieves duration values of all turns across all game sessions.</h3>
     * @return An array representing durations from all turns.
     */
    public Double[] getValues() {
        String query = """
            SELECT duration
            FROM turns
        """;

        ArrayList<Double> durationsList = new ArrayList<>();

        try (
                Connection conn = DataBase.getConnection();
                PreparedStatement stm = conn.prepareStatement(query);
                ResultSet result = stm.executeQuery()
        ) {
            while (result.next()) {
                durationsList.add(result.getDouble("duration"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching duration values from turns table!", e);
        }

        return durationsList.toArray(new Double[0]);
    }

    /**
     * <h3>Calculates the lower and upper bounds for outliers using the IQR method.</h3>
     * @param data An array
     */
    public void findOutlierBounds(Double[] data) {
        if (data == null || data.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements");
        }

        Arrays.sort(data);

        double q1 = findMedian(data, 0, data.length / 2 - 1);
        double q3 = findMedian(data, (data.length + 1) / 2, data.length - 1);

        double iqr = q3 - q1;

        this.lowOutliers = q1 - 1.5 * iqr;
        this.highOutliers = q3 + 1.5 * iqr;
    }

    /**
     * <h3>Finds the median.</h3>
     * @param array The array
     * @param start The starting index
     * @param end The ending index
     * @return The median value of the array.
     */
    private double findMedian(Double[] array, int start, int end) {
        int length = end - start + 1;
        int middle = start + length / 2;
        if (length % 2 == 0) {
            return (array[middle - 1] + array[middle]) / 2.0;
        } else {
            return array[middle];
        }
    }

    /**
     * @return The lower bound for outliers.
     */
    public Double getLowOutliers() {
        return lowOutliers;
    }

    /**
     * @return The upper bound for outliers.
     */
    public Double getHighOutliers() {
        return highOutliers;
    }
}