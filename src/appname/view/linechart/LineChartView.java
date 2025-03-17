package appname.view.linechart;

import appname.model.DataBase;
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
    private static final Double[] x  = {1.0};
    private appname.model.LineChart chart = new appname.model.LineChart();
    private Double[] values;

    public LineChartView() {
        initialiseNodes();
        layoutNodes();
    }

    private void layoutNodes() {
        setCenter(this.lineChart);
    }

    private void initialiseNodes() {
        DataBase.getConnection();
        values = chart.getLineChartValues(1);
        lineChart = new LineChart<>(new CategoryAxis(), new NumberAxis());
        XYChart.Series<String, Number> series1 = new XYChart.Series<>();
        series1.setName("Average turn duration");
        for (int i = 0; i < values.length; i++) {
            series1.getData().add(new XYChart.Data<>("Turn " + (i + 1), values[i]));

        }
        lineChart.getData().addAll(series1);

    }
}


