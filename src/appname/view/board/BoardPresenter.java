package appname.view.board;

import appname.model.ModelName;

public class BoardPresenter {
    private final ModelName model;
    private final LudusRomanusBoardView boardView;

    public BoardPresenter(ModelName model, LudusRomanusBoardView boardView) {
        this.model = model;
        this.boardView = boardView;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {

    }
    private void updateView() {/* fills view*/}
}
