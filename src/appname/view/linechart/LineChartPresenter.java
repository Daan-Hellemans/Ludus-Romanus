package appname.view.linechart;

import appname.model.Model;
import javafx.stage.Stage;

public class LineChartPresenter {
    private LineChartView view;
    private Model model;
    private Stage stage;

    public LineChartPresenter(LineChartView view, Model model, Stage stage) {
        this.view = view;
        this.model = model;
        this.stage = stage;
        addEventHandlers();
        updateView();
    }
    public void addEventHandlers(){


    }
    public void updateView(){

    }
}
