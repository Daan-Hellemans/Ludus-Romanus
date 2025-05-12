package appname.view.linechart;
import appname.model.Model;
import appname.view.mainmenu.LudusRomanusMainMenuView;
import appname.view.mainmenu.MenuPresenter;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * <h3>The LineChartPresenter class acts as the intermediary between the LudusRomanusLineChartView and the LineChart class.</h3>
 */
public class LineChartPresenter {
    private LudusRomanusLineChartView view;
    private Model model;
    private Stage stage;
    private int game_id;

    public LineChartPresenter(LudusRomanusLineChartView view, Model model, Stage stage,int game_id) {
        this.view = view;
        this.model = model;
        this.stage = stage;
        this.game_id = game_id;
        addEventHandlers();
        updateView();
    }


    public void addEventHandlers(){
        view.getMainMenuButton().setOnAction(e -> {
            switchToMainMenu();
        });


    }


    public void updateView(){

    }

    private void switchToMainMenu() {
        LudusRomanusMainMenuView view = new LudusRomanusMainMenuView();

        view.setStyle("-fx-background-image: url('/ludusromanusBG.png');" +
                "-fx-background-size: 100% 100%;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;");

        Model model = new Model();
        new MenuPresenter(model, view, stage);

        Scene scene = new Scene(view);

        stage.setScene(scene);
        stage.setFullScreen(false);
        stage.setWidth(1280);
        stage.setHeight(800);
        stage.setTitle("LUDUS ROMANUS");
        stage.show();
        scene.getStylesheets().add("Design/Style.css");


    }
}
