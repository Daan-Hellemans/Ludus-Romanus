package appname.view.graph;

import appname.model.Model;
import javafx.stage.Stage;

public class GraphPresenter {
    Model model;
    LudusRomanusGraphView view;
    Stage stage;

    public GraphPresenter(Model model,LudusRomanusGraphView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.stage = stage;

    }
    public void addEventHandlers(){

    }
    public void updateView(){

    }
}
