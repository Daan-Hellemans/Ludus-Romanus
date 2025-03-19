package appname.view.board;

import appname.model.*;
import javafx.stage.Stage;

public class BoardPresenter {
    private final Board board;
    private final Game game;
    private final AI ai;
    private final LudusRomanusBoardView boardView;
    private final Stage stage;
    private Pos selectedPiece = null;  // track selected piece for movement

    public BoardPresenter(Board board, Game game, AI ai, LudusRomanusBoardView boardView, Stage stage) {
        this.board = board;
        this.game = game;
        this.ai = ai;
        this.boardView = boardView;
        this.stage = stage;
        addEventHandlers();
        updateView();
    }


    private void addEventHandlers() {
        int size = boardView.getSize();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int finalRow = row;
                int finalCol = col;

                // Handle tile clicks
                boardView.getTile(finalRow, finalCol).setOnMouseClicked(e -> handleTileClick(finalRow, finalCol));
            }
        }
    }

    private void handleTileClick(int row, int col) {
        // During placement phase
        if (game.isPlacementPhase()) {
            // Player places a piece
            Placement place = new Placement(new Pos(col, row), new Pos(col, row));
            game.processMove(place);  // Process the player's placement

            // Update UI to show the player's piece
            boardView.updateTile(col, row, "gold");

            // AI places a piece after player
            ai.aiPlacePiece();
            updateView();

            // Check if placement phase is complete
            if (game.checkGameState()) {
                System.out.println("Placement phase complete! Game starts.");
            }
        } else {
            // During game phase, handle piece selection and movement
            if (selectedPiece == null) {
                // Select a piece
                if (board.getBoard()[row][col] == 1) {  // If it's the players piece
                    selectedPiece = new Pos(col, row);
                    boardView.updateTile(col, row, "yellow");  // Highlight the selected piece
                }
            } else {
                // Move the piece
                Placement move = new Placement(selectedPiece, new Pos(col, row));
                if (game.checkValidMove(move)) {
                    // Process the move
                    game.processMove(move);

                    // Update the board with the move
                    boardView.updateTile(selectedPiece.getPosX(), selectedPiece.getPosY(), "transparent");
                    boardView.updateTile(col, row, "gold");

                    // Clear the selection
                    selectedPiece = null;

                    // AI makes a move
                    ai.aiMakeMove();
                    updateView();
                }
            }
        }
    }

    private void updateView() {
        // Update the board view with the current state
        for (int row = 0; row < board.getRows(); row++) {
            for (int col = 0; col < board.getCols(); col++) {
                if (board.getBoard()[row][col] == 1) {
                    boardView.updateTile(col, row, "gold");  // Player piece
                } else if (board.getBoard()[row][col] == 2) {
                    boardView.updateTile(col, row, "darkred");  // AI piece
                }
            }
        }
    }
}
