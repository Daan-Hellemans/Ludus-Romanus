package appname.view.linechart;
import appname.model.DataBase;
import javafx.geometry.Pos;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

import java.sql.SQLException;

/**
 * <h3>Represents every turn's duration, shown at the end of the game. </h3>
 */
public class LudusRomanusLineChartView extends BorderPane {
    private LineChart<String, Number> lineChart;
    private static final Double[] x  = {1.0};
    private appname.model.LineChart chart = new appname.model.LineChart();
    private Double[] values;
    private Button mainMenuButton;
    private int game_id;

    public LudusRomanusLineChartView(int game_id) throws SQLException {
        this.game_id = game_id;
        initialiseNodes();
        layoutNodes();
    }

    private void layoutNodes() {
        setCenter(this.lineChart);
        VBox layout = new VBox(10, lineChart, mainMenuButton);
        layout.setAlignment(Pos.CENTER);
        setCenter(layout);


    }

    private void initialiseNodes() throws SQLException {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        DataBase.getConnection();
        values = chart.getLineChartValues(game_id);
        Double[] array;
        array = chart.getValues();
        chart.findOutlierBounds(array);

        mainMenuButton = new Button("Main Menu");
        mainMenuButton.setStyle("-fx-font-family: '" + customFont.getName() + "';");



        double lowerBound = chart.getLowOutliers();
        double upperBound = chart.getHighOutliers();

        lineChart = new LineChart<>(new CategoryAxis(), new NumberAxis());
        XYChart.Series<String, Number> series1 = new XYChart.Series<>();
        series1.setName("Turn duration");

        for (int i = 0; i < values.length; i++) {
            Double value = values[i];

            XYChart.Data<String, Number> dataPoint = new XYChart.Data<>("Turn " + (i + 1), value);
            series1.getData().add(dataPoint);

            dataPoint.nodeProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    if (value < lowerBound || value > upperBound) {
                        newValue.setStyle("-fx-background-color: rgba(166,166,166,0.79); -fx-background-radius: 5px; -fx-padding: 5px;");
                    } else {
                        newValue.setStyle("-fx-background-color: #8c1e27; -fx-background-radius: 5px; -fx-padding: 5px;");
                    }
                }
            });
        }

        lineChart.getData().add(series1);
    }

    LineChart<String, Number> getLineChart() {
        return lineChart;
    }

    appname.model.LineChart getChart() {
        return chart;
    }

    Double[] getValues() {
        return values;
    }

    Button getMainMenuButton() {
        return mainMenuButton;
    }
}