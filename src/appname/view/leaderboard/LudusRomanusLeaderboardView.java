package appname.view.leaderboard;

import appname.model.LeaderBoardEntry;
import appname.model.Leaderboard;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.beans.property.SimpleStringProperty;

public class LudusRomanusLeaderboardView extends BorderPane {
    private TableView<LeaderBoardEntry> tableView = new TableView<>();
    private ObservableList<LeaderBoardEntry> data = FXCollections.observableArrayList();

    public LudusRomanusLeaderboardView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        TableColumn<LeaderBoardEntry, String> rankColumn = new TableColumn<>("Rank");
        rankColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(String.valueOf(data.indexOf(cellData.getValue()) + 1))
        );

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

        tableView.getColumns().addAll(rankColumn, playerColumn, gamesColumn, winsColumn, lossesColumn,
                winPercentageColumn, movesColumn, avgMovesColumn, avgTurnDurationColumn);

        loadLeaderboardData();
        tableView.setItems(data);
    }

    private void loadLeaderboardData() {
        Leaderboard leaderboard = new Leaderboard();
        data.setAll(leaderboard.getLeaderBoard());
    }

    private void layoutNodes() {
        setCenter(tableView);
    }
}
