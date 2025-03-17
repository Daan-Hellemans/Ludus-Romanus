package appname.view.endScreen;

import appname.model.EndScreenDataBase;
import appname.model.Model;
import javafx.stage.Stage;

public class EndPresenter {
    private final Model model;
    private final Stage stage;
    private EndScreenDataBase endScreenDataBase;
    private LudusRomanusEndScreenView view;
    public EndPresenter(Model model, Stage stage, LudusRomanusEndScreenView view) {
        this.model = model;
        this.stage = stage;
        this.view = view;

        addEventHandlers();
        updateView();
    }
    private void addEventHandlers() {
        view.getNext().setOnAction(event -> {

        });

    }
    private void updateView() {/* fills view*/}


}
