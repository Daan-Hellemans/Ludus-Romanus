package appname.view.endScreen;

import appname.model.EndScreenDataBase;
import appname.model.LineChart;
import appname.model.Model;
import appname.view.leaderboard.LeaderboardPresenter;
import appname.view.leaderboard.LudusRomanusLeaderboardView;
import appname.view.linechart.LineChartPresenter;
import appname.view.linechart.LudusRomanusLineChartView;
import appname.view.linechart.LudusRomanusLineChartView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class EndPresenter {
    private final Model model;
    private final Stage stage;
    private EndScreenDataBase endScreenDataBase;
    private appname.view.endscreen.LudusRomanusEndScreenView view;
    public EndPresenter(Model model, Stage stage, appname.view.endscreen.LudusRomanusEndScreenView view) {
        this.model = model;
        this.stage = stage;
        this.view = view;

        addEventHandlers();
        updateView();
    }
    private void addEventHandlers() {
        view.getNext().setOnAction(event -> {
            switchToGraph();

        });

    }
    private void updateView() {/* fills view*/}

    private void switchToGraph(){
        LudusRomanusLineChartView linechart = new LudusRomanusLineChartView();
        linechart.setStyle("-fx-background-image: url('/Image.jpg');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");
        Model model3 = new Model();
        new LineChartPresenter(linechart,model3,stage);
        Scene scene3 = new Scene(linechart);
        stage.setScene(scene3);
        stage.setFullScreen(true);
        stage.setTitle("LUDUS ROMANUS CHART");
        stage.show();
    }


}
