package appname.model;

public class Game implements Rules {
    private Rules rules;
    private Board board;
    private boolean placementPhase = true;  // Tracks if we're in placement phase
    private int playerPiecesPlaced = 0;  // Player's placed pieces
    private int aiPiecesPlaced = 0;  // AI's placed pieces
    private AI ai;

    public Game(Rules rules, Board board, AI ai) {
        this.rules = rules;
        this.board = board;
        this.ai = ai;
    }

    @Override
    public boolean checkValidMove(Placement place) {
        Pos start = place.getStartPos();
        Pos end = place.getEndPos();
        int[][] grid = board.getBoard();

        int startX = start.getPosX(), startY = start.getPosY();
        int endX = end.getPosX(), endY = end.getPosY();

        // Ensure move is within bounds
        if (endX < 0 || endX >= grid[0].length || endY < 0 || endY >= grid.length) {
            return false;
        }

        // Ensure move is horizontal or vertical
        if (startX != endX && startY != endY) {
            return false;
        }

        // Ensure the target tile is free
        if (grid[endY][endX] != 0) {
            return false;
        }

        return true;
    }

    @Override
    public boolean checkGameState() {
        // Example: check if all pieces have been placed and the game can start
        return playerPiecesPlaced == 5 && aiPiecesPlaced == 5;
    }

    @Override
    public void processMove(Placement place) {
        // Handle piece placement during the placement phase
        if (placementPhase) {
            placePiece(place); // During placement phase, place pieces
        } else {
            // Handle movement logic after the placement phase
            if (checkValidMove(place)) {
                movePiece(place);
                // After player moves, let AI move
                ai.aiMakeMove();
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
    }

    // Method to place a piece on the board during placement phase
    public void placePiece(Placement place) {
        Pos pos = place.getEndPos();
        if (board.isTileEmpty(pos.getPosX(), pos.getPosY())) {
            // Player places piece
            board.placePiece(pos.getPosX(), pos.getPosY(), 1); // 1 represents player
            playerPiecesPlaced++;

            // AI places piece
            ai.aiPlacePiece(); // AI places a piece
            aiPiecesPlaced++;

            // End placement phase if both player and AI have placed 5 pieces
            if (playerPiecesPlaced == 5 && aiPiecesPlaced == 5) {
                placementPhase = false; // Switch to the game phase
            }
        }
    }

    // Method to move a piece on the board during game phase
    private void movePiece(Placement place) {
        Pos start = place.getStartPos();
        Pos end = place.getEndPos();

        // Perform the move on the board
        board.movePiece(place);

        // After player's move, AI makes its move
        ai.aiMakeMove();
    }

    // Method to check if it's still placement phase
    public boolean isPlacementPhase() {
        return placementPhase;
    }
}





