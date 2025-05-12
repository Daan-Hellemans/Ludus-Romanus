package appname.view.endScreen;
import appname.model.DataBase;
import appname.model.EndScreenDataBase;
import appname.model.Model;
import appname.view.linechart.LineChartPresenter;
import appname.view.linechart.LudusRomanusLineChartView;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

import java.sql.SQLException;

/**
 * <h3>Display the end game statistics: winner, average turn duration, total turns.</h3>
 */
public class LudusRomanusEndScreenView extends BorderPane {
    private TextArea endScreenText;
    private Button next;
    private int game_id;

    public LudusRomanusEndScreenView(int game_id) throws SQLException {
        this.game_id = game_id;
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() throws SQLException {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        DataBase.getConnection();
        EndScreenDataBase end = new EndScreenDataBase();
        next = new Button("Next");
        next.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        endScreenText = new TextArea(end.endScreen(game_id));
        endScreenText.setStyle("-fx-font-family: '" + customFont.getName() + "';");
        endScreenText.getStyleClass().add("text-area");

        endScreenText.setEditable(false);
        endScreenText.setWrapText(true);


    }

    private void layoutNodes() {
        setCenter(endScreenText);
        setBottom(next);
        setAlignment(next, Pos.BOTTOM_CENTER);
    }

    TextArea getEndScreenText() {
        return endScreenText;
    }

    Button getNext() {
        return next;
    }
}