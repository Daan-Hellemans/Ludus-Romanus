package appname.view.linechart;

import appname.model.DataBase;
import appname.model.Model;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.scene.Scene;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LudusRomanusLineChartView extends BorderPane {
    private LineChart<String, Number> lineChart;
    private static final Double[] x  = {1.0};
    private appname.model.LineChart chart = new appname.model.LineChart();
    private Double[] values;
    private Button backButton;
    private Stage primaryStage;


    public LudusRomanusLineChartView() {
        initialiseNodes();
        layoutNodes();
        setupEventHandlers();

    }

    private void layoutNodes() {
        setCenter(this.lineChart);

    }

    private void setupEventHandlers() {
        backButton.setOnAction(e -> handleBack()); // Add back button event
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);
        backButton = new Button("Main Menu");
        backButton.setStyle("-fx-font-family: '" + customFont.getName() + "';");
        setBottom(backButton);
        DataBase.getConnection();
        values = chart.getLineChartValues(1);
        Double[] array;
        array = chart.getValues();
        chart.findOutlierBounds(array);

        double lowerBound = chart.getLowOutliers();
        double upperBound = chart.getHighOutliers();

        lineChart = new LineChart<>(new CategoryAxis(), new NumberAxis());
        XYChart.Series<String, Number> series1 = new XYChart.Series<>();
        series1.setName("Turn Duration");
        lineChart.setLegendVisible(false);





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

    private void handleBack() {
        // Navigate back to Main Menu
        LudusRomanusMainMenuView mainMenuView = new LudusRomanusMainMenuView();
        new MenuPresenter(new Model(), mainMenuView, primaryStage);

        Scene mainMenuScene = new Scene(mainMenuView);
        primaryStage.setScene(mainMenuScene);
    }
    public Button getButton() {
        return backButton;
    }

}