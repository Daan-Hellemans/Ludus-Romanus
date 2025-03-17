package appname.view.linechart;

import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.BorderPane;

import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

public class LineChartView extends BorderPane {
    private LineChart<String, Number> lineChart;
    private static final Double[] player = {};
    String query = """
            SELECT duration
            FROM turns;
            WHERE game_id = 
            """;

    public LineChartView() {
        initialiseNodes();
        layoutNodes();
    }

    private void layoutNodes() {
        setCenter(this.lineChart);
    }

    private void initialiseNodes() {
        lineChart = new LineChart<>(new CategoryAxis(), new NumberAxis());
        XYChart.Series<String, Number> series1 = new XYChart.Series<>();
        series1.setName("Average turn duration");
        lineChart.getData().addAll(series1);
    }
}


