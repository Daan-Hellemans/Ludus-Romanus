package appname.view.linechart;

import appname.model.DataBase;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.BorderPane;

public class LudusRomanusLineChartView extends BorderPane {
    private LineChart<String, Number> lineChart;
    private static final Double[] x  = {1.0};
    private appname.model.LineChart chart = new appname.model.LineChart();
    private Double[] values;

    public LudusRomanusLineChartView() {
        initialiseNodes();
        layoutNodes();
    }

    private void layoutNodes() {
        setCenter(this.lineChart);
    }

    private void initialiseNodes() {
        DataBase.getConnection();
        values = chart.getLineChartValues(1);
        Double[] array = new Double[chart.getValues().length];
        array = chart.getValues();
        chart.findOutlierBounds(array);

        double lowerBound = chart.getLowOutliers();
        System.out.println(lowerBound + " This is the lower bound");
        double upperBound = chart.getHighOutliers();
        System.out.println(upperBound + " This is the upper bound");

        lineChart = new LineChart<>(new CategoryAxis(), new NumberAxis());
        XYChart.Series<String, Number> series1 = new XYChart.Series<>();
        series1.setName("Average turn duration");

        for (int i = 0; i < values.length; i++) {
            Double value = values[i];

            XYChart.Data<String, Number> dataPoint = new XYChart.Data<>("Turn " + (i + 1), value);
            series1.getData().add(dataPoint);

            dataPoint.nodeProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    if (value < lowerBound || value > upperBound) {
                        newValue.setStyle("-fx-background-color: green; -fx-background-radius: 5px; -fx-padding: 5px;");
                    } else {
                        newValue.setStyle("-fx-background-color: red; -fx-background-radius: 5px; -fx-padding: 5px;");
                    }
                }
            });
        }

        lineChart.getData().add(series1);
    }
}