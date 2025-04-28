package appname.view.continueScreen;

import appname.model.Model;
import javafx.stage.Stage;

public class ContinuePresenter {
    private final Model model;
    private final Stage stage;
    private appname.view.continueScreen.ContinueView view;

    public ContinuePresenter(Model model, Stage stage, appname.view.continueScreen.ContinueView view) {
        this.model = model;
        this.stage = stage;
        this.view = view;

        addEventHandlers();
        updateView();
    }
    private void addEventHandlers() {
    }

    private void updateView() {

    }

}
