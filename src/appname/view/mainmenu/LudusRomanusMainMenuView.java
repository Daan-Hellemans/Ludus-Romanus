package appname.view.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class LudusRomanusMainMenuView extends BorderPane {
    private Button button1, button2, button3, button4, button5;

    public LudusRomanusMainMenuView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);
        button1 = new Button("NEW GAME");
        button1.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        button2 = new Button("Continue");
        button2.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        button3 = new Button("Game Rules");
        button3.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        button4 = new Button("Leaderboard");
        button4.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        button5 = new Button("END SCREEN TEST LOCATION");
        button5.setStyle("-fx-font-family: '" + customFont.getName() + "';");
    }

    private void layoutNodes() {
        VBox buttonBox = new VBox(10, button1, button2, button3, button4, button5);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20));
        setCenter(buttonBox);
    }

    public Button getPlayButton() {
        return button1;
    }

    public Button getRulesButton() {
        return button3;
    }

    public Button getLeaderboardButton() {
        return button4;
    }

    public Button getEndScreenButton() {
        return button5;
    }
}

/* THIS CODE NEEDS TO BE MOVED
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ContinueGameApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create the Continue button
        Button continueButton = new Button("Continue Game");

        // Set the action when the button is clicked
        continueButton.setOnAction(event -> {
            continuePreviousGame();
        });

        // Set up the layout
        StackPane root = new StackPane();
        root.getChildren().add(continueButton);

        // Set up the scene and stage
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Game Menu");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Method to simulate continuing a previous game
    private void continuePreviousGame() {
        System.out.println("Continuing the previous game...");
        // Here you would load game data, set up the game scene, etc.
    }

    public static void main(String[] args) {
        launch(args);
    }
}
*/