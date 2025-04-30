package appname.view.leaderboard;

import appname.model.LeaderBoardEntry;
import appname.model.Leaderboard;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.text.Font;

import java.sql.SQLException;

public class LudusRomanusLeaderboardView extends BorderPane {
    private TableView<LeaderBoardEntry> tableView = new TableView<>();
    private ObservableList<LeaderBoardEntry> data = FXCollections.observableArrayList();
    private Button mainMenuButton;

    public LudusRomanusLeaderboardView() throws SQLException {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() throws SQLException {
        Font customFont = Font.loadFont(getClass().getResourceAsStream("/Frostbite Boss Fight.otf"), 14);

        mainMenuButton = new Button("Main Menu");
        mainMenuButton.setStyle("-fx-font-family: '" + customFont.getName() + "';");

        TableColumn<LeaderBoardEntry, String> rankColumn = new TableColumn<>("Rank");
        rankColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(String.valueOf(data.indexOf(cellData.getValue()) + 1)));

        TableColumn<LeaderBoardEntry, String> playerColumn = new TableColumn<>("Player Name");
        playerColumn.setCellValueFactory(cellData -> cellData.getValue().playerNameProperty());

        TableColumn<LeaderBoardEntry, Integer> gamesColumn = new TableColumn<>("Total Games");
        gamesColumn.setCellValueFactory(cellData -> cellData.getValue().totalGamesProperty().asObject());

        TableColumn<LeaderBoardEntry, Integer> winsColumn = new TableColumn<>("Wins");
        winsColumn.setCellValueFactory(cellData -> cellData.getValue().totalWinsProperty().asObject());

        TableColumn<LeaderBoardEntry, Integer> lossesColumn = new TableColumn<>("Losses");
        lossesColumn.setCellValueFactory(cellData -> cellData.getValue().totalLossesProperty().asObject());

        TableColumn<LeaderBoardEntry, Double> winPercentageColumn = new TableColumn<>("Win %");
        winPercentageColumn.setCellValueFactory(cellData -> cellData.getValue().winPercentageProperty().asObject());

        TableColumn<LeaderBoardEntry, Integer> movesColumn = new TableColumn<>("Total Moves");
        movesColumn.setCellValueFactory(cellData -> cellData.getValue().totalMovesProperty().asObject());

        TableColumn<LeaderBoardEntry, Double> avgMovesColumn = new TableColumn<>("Avg Moves");
        avgMovesColumn.setCellValueFactory(cellData -> cellData.getValue().avgMovesProperty().asObject());

        TableColumn<LeaderBoardEntry, Double> avgTurnDurationColumn = new TableColumn<>("Avg Turn Duration");
        avgTurnDurationColumn.setCellValueFactory(cellData -> cellData.getValue().avgTurnDurationProperty().asObject());

        tableView.getColumns().addAll(
                rankColumn, playerColumn, gamesColumn, winsColumn, lossesColumn,
                winPercentageColumn, movesColumn, avgMovesColumn, avgTurnDurationColumn
        );

        loadLeaderboardData();
        tableView.setItems(data);

        // Remove any fixed prefWidth or prefHeight here for resizing
        // tableView.setPrefWidth(100);  // Remove this line
        // tableView.setPrefHeight(100); // Remove this line

        tableView.setStyle("-fx-font-family: '" + customFont.getName() + "';");
    }

    private void layoutNodes() {
        // Allow the TableView to resize with the window
        setCenter(tableView);

        // HBox for the Main Menu button at the bottom
        HBox bottom = new HBox(mainMenuButton);
        bottom.setAlignment(Pos.CENTER);
        bottom.setPadding(new Insets(10));
        setBottom(bottom);

        // Allow TableView to dynamically resize with the window (horizontal and vertical)
        HBox.setHgrow(tableView, Priority.ALWAYS);  // TableView will grow horizontally
        VBox.setVgrow(tableView, Priority.ALWAYS);  // TableView will grow vertically
    }

    private void loadLeaderboardData() throws SQLException {
        Leaderboard leaderboard = new Leaderboard();
        data.setAll(leaderboard.getLeaderBoard());
    }

    Button getMainMenuButton() {
        return mainMenuButton;
    }
}