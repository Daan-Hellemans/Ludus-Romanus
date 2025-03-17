package appname.view.end_screen;

import appname.model.Model;
import javafx.stage.Stage;

public class EndPresenter {
    private final Model model;
    private final Stage stage;
    private LudusRomanusEndScreenView endScreenView;
    public EndPresenter(Model model, Stage stage, LudusRomanusEndScreenView endScreenView) {
        this.model = model;
        this.stage = stage;
        this.endScreenView = endScreenView;
        addEventHandlers();
        updateView();
    }
    private void addEventHandlers() {

    }
    private void updateView() {/* fills view*/}


}
