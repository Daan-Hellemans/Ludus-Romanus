package appname.view.endScreen;
import appname.model.EndScreenDataBase;
import appname.model.Model;
import appname.view.linechart.LineChartPresenter;
import appname.view.linechart.LudusRomanusLineChartView;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.sql.SQLException;

/**
 * <h3>The EndPresenter class acts as the intermediary between the LudusRomanusEndScreenView and the EndScreenDataBase class.</h3>
 */
public class EndPresenter {
    private final Model model;
    private final Stage stage;
    private EndScreenDataBase endScreenDataBase;
    private appname.view.endScreen.LudusRomanusEndScreenView view;
    private int game_id;

    public EndPresenter(Model model, Stage stage, appname.view.endScreen.LudusRomanusEndScreenView view, int game_id) {
        this.model = model;
        this.stage = stage;
        this.view = view;
        this.game_id = game_id;

        addEventHandlers();
        updateView();
    }
    private void addEventHandlers() {
        view.getNext().setOnAction(event -> {
            try {
                switchToGraph();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        });

    }
    private void updateView() {}


    private void switchToGraph() throws SQLException {
        LudusRomanusLineChartView linechart = new LudusRomanusLineChartView(game_id);
        linechart.setStyle("-fx-background-image: url('board.JPEG');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");
        Model model3 = new Model();
        new LineChartPresenter(linechart,model3,stage,game_id);
        Scene scene3 = new Scene(linechart);
        scene3.getStylesheets().add("Design/Style.css");

        stage.setScene(scene3);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS CHART");
        stage.show();
    }


}
