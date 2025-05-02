package appname.model;
import appname.model.rulebasedsystem.InferenceEngine;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

/**
 * <h3>Represents the 8x8 game board.</h3>
 */
public class Board {
    private final int SIZE = 8;
    private Piece[][] board;
    private boolean isAnyPieceSurrounded = false;
    private boolean isDuxSurrounded = false;
    private InferenceEngine inferenceEngine;
    private int testVar;

    public Board() {
        board = new Piece[SIZE][SIZE];
    }

    /**
     * <h3>Checks if a specific cell is empty.</h3>
     * @param x The X-coordinate
     * @param y The Y-coordinate
     * @return true if the cell is empty, false otherwise.
     */
    public boolean isCellEmpty(int x, int y) {
        return board[x][y] == null;
    }

    /**
     * <h3>Places a piece at the specified coordinates if the cell is empty.</h3>
     * @param piece The piece to place
     * @param x The X-coordinate
     * @param y The Y-coordinate
     * @return true if the piece was placed successfully, false if the cell was not empty.
     */
    public boolean placePiece(Piece piece, int x, int y) {
        if (isCellEmpty(x, y)) {
            piece.update(new Pos(x, y));
            board[x][y] = piece;
            return true;
        }
        return false;
    }

    /**
     * <h3>Moves a piece from one position to another, updating its position and exporting the board state.</h3>
     * @param from The original position
     * @param to The target position
     * @return true if the move was successful, false if the move could not be made..
     */
    public boolean movePiece(Pos from, Pos to) {
        Piece piece = board[from.getPosX()][from.getPosY()];
        if (piece == null || !isCellEmpty(to.getPosX(), to.getPosY())) {
            return false;
        }
        board[to.getPosX()][to.getPosY()] = piece;
        board[from.getPosX()][from.getPosY()] = null;
        piece.update(to);

        exportBoardToCSV("resources/output/board.csv");
        return true;
    }

    /**
     * <h3>Sets up the board with default pieces for both players.</h3>
     */
    public void initializeDefaultPieces() {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                board[x][y] = null;
            }
        }

        // ai 8 regular pieces (owner 1) in the top row (row 0)
        for (int y = 0; y < 1; y++) {
            for (int x = 0; x < SIZE; x++) {
                board[x][y] = new Piece(x, y, 1);
            }
        }

        // players 8 regular pieces
        for (int y = SIZE - 1; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                board[x][y] = new Piece(x, y, 0);
            }
        }

        // AI dux
        board[4][1] = new Piece(4, 1, 3);
        // players dux
        board[3][6] = new Piece(3, 6, 2);


        exportBoardToCSV("resources/output/board.csv");


    }

    /**
     * <h3>Gets the piece at the specified coordinates.</h3>
     * @param x The X-coordinate
     * @param y The Y-coordinate
     * @return The piece at the given position, or null if empty.
     */
    public Piece getPiece(int x, int y) {
        return board[x][y];
    }

    /**
     * <h3>Returns the size of the board.</h3>
     * @return The size of the board.
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * <h3>Checks if the coordinates are within the board boundaries.</h3>
     * @param x The X-coordinate
     * @param y The Y-coordinate
     * @return true if the coordinates are valid, false if they are out of bounds.
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    /**
     * <h3>Exports the current state of the board to a CSV file.</h3>
     * @param filePath The path to the CSV file
     */
    public void exportBoardToCSV(String filePath) {
        try {
            File file = new File(filePath);
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs(); // create directories if they don't exist
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
                for (int y = 0; y < SIZE; y++) {
                    for (int x = 0; x < SIZE; x++) {
                        Piece piece = board[x][y];
                        if (piece == null) {
                            writer.write("0");
                        } else {
                            if (piece.isDux()) {
                                if (piece.getOwner() == 2) {
                                    writer.write("3");
                                } else if (piece.getOwner() == 3) {
                                    writer.write("4");
                                }
                            } else {
                                writer.write(piece.getOwner() == 0 ? "1" : "2");
                            }
                        }
                        if (x < SIZE - 1) {
                            writer.write(",");
                        }
                    }
                    writer.newLine();
                }
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Failed to export board: " + e.getMessage());
        }
    }

    /**
     * <h3>Removes a piece from the specified coordinates.</h3>
     * @param x The X-coordinate
     * @param y The Y-coordinate
     */
    public void removePiece(int x, int y) {
        board[x][y] = null;
    }

    /**
     * <h3>Checks if any piece on the board is completely surrounded by enemy pieces or the board's edges.</h3>
     * <h4>A piece is considered surrounded if all four of its horizontal and vertical neighboring cells (up, down, left, right) are either occupied by enemy pieces or lie outside the board boundaries.</h4>
     * @param board The current state of the board
     * @return true if at least one piece is completely surrounded by enemies, false otherwise.
     */
    public boolean isAnyPieceSurrounded(Piece[][] board) {
        // check horizontally and vertically
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        // check the whole board for every piece
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                Piece currentPiece = board[x][y];

                // skip cells if they are empty
                if (currentPiece == null) {
                    continue;
                }

                // while on a piece check if its surrounded
                boolean isSurrounded = true;  // piece is "surrounded" unless proven otherwise

                for (int dir = 0; dir < 4; dir++) {
                    int newX = x + dx[dir];
                    int newY = y + dy[dir];

                    // make sure all coordinates are within the boundaries of the board
                    if (newX >= 0 && newX < board.length && newY >= 0 && newY < board[0].length) {
                        Piece neighbor = board[newX][newY];

                        if (neighbor == null || currentPiece.isFriendly(neighbor)) {
                            // if there's an empty space or a friendly piece, it's not surrounded
                            isSurrounded = false;
                            break;
                        }
                    }
                }

                // if the current piece is surrounded, return true immediately
                if (isSurrounded) {
                    return true;
                }
            }
        }

        // if no piece is surrounded, only then return false
        return false;
    }

    /**
     * <h3>Determines if any Dux piece on the board is completely surrounded and considered captured.</h3>
     * @param board The current state of the board
     * @return true if a dux is surrounded, false otherwise.
     */
    public boolean isDuxSurrounded(Piece[][] board) {
        // iterates over all pieces and check if any dux is surrounded/ captured
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                Piece currentPiece = board[x][y];

                if (currentPiece != null && currentPiece.isDux()) {
                    if (isAnyPieceSurrounded(board)) {
                        return true; // dux is surrounded, which means game over
                    }
                }
            }
        }
        return false; // no Dux is surrounded
    }

    /**
     * <h3>Checks if all pawns belonging to the specified owner are eliminated.</h3>
     * @param board The current board state
     * @param owner The owner ID
     * @return true if there are no pawns left, false otherwise.
     */
    public boolean areAllPawnsDead(Piece[][] board, int owner) {
        // check all positions to see if the owner has any pawns left
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                Piece currentPiece = board[x][y];
                if (currentPiece != null && currentPiece.getOwner() == owner && !currentPiece.isDux()) {
                    return false;
                    // if there's still a pawn left, return false
                }
            }
        }
        return true;
    }

    public void determineRandomMove() {
    }

    /**
     * <h3>Checks whether the AI can capture a player piece.</h3>
     * @return true if a capture move is possible for the AI, false otherwise.
     */
    public boolean capturePieceAIPossible() {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Piece playerPiece = board[x][y];

                if (playerPiece != null && playerPiece.getOwner() == 0 && !playerPiece.isDux()) {
                    for (int dir = 0; dir < 4; dir++) {
                        int adjX = x + dx[dir];
                        int adjY = y + dy[dir];
                        int oppX = x - dx[dir];
                        int oppY = y - dy[dir];

                        if (isInBounds(adjX, adjY)) {
                            Piece adjacent = board[adjX][adjY];
                            if (adjacent != null && adjacent.getOwner() == 1) {

                                if (isInBounds(oppX, oppY) && board[oppX][oppY] == null) {
                                    int stepX = (oppX < adjX) ? -1 : (oppX > adjX) ? 1 : 0;
                                    int stepY = (oppY < adjY) ? -1 : (oppY > adjY) ? 1 : 0;

                                    int currentX = oppX;
                                    int currentY = oppY;

                                    while (isInBounds(currentX, currentY)) {
                                        if (board[currentX][currentY] != null) {
                                            break;
                                        }

                                        for (int i = 0; i < SIZE; i++) {
                                            for (int j = 0; j < SIZE; j++) {
                                                Piece potentialMover = board[i][j];
                                                if (potentialMover != null && potentialMover.getOwner() == 1) {
                                                    if (isPathClear(i, j, currentX, currentY)) {
                                                        return true;

                                                    }
                                                }
                                            }
                                        }

                                        currentX += stepX;
                                        currentY += stepY;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    /**
     * <h3>Checks if there is a clear, straight path between two positions on the board.</h3>
     * @param fromX Start X coordinate
     * @param fromY Start Y coordinate
     * @param toX   Target X coordinate
     * @param toY   Target Y coordinate
     * @return true if the path is clear, false if there is a piece blocking the path.
     */
    public boolean isPathClear(int fromX, int fromY, int toX, int toY) {
        if (fromX != toX && fromY != toY) return false;

        int dx = Integer.compare(toX, fromX);
        int dy = Integer.compare(toY, fromY);

        int currentX = fromX + dx;
        int currentY = fromY + dy;

        while (currentX != toX || currentY != toY) {
            if (board[currentX][currentY] != null) {
                return false;
            }
            currentX += dx;
            currentY += dy;
        }

        return board[toX][toY] == null;
    }

    /**
     * <h3>Checks if the player can capture an AI piece.</h3>
     * @return true if a capture move is possible for the player, false if not.
     */
    public boolean capturePiecePlayerPossible() {
        int[] directionX = {-1, 1, 0, 0};
        int[] directionY = {0, 0, -1, 1};

        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Piece aiPiece = board[x][y];

                if (aiPiece != null && aiPiece.getOwner() == 1 && !aiPiece.isDux()) {
                    for (int direction = 0; direction < 4; direction++) {
                        int adjecentX = x + directionX[direction];
                        int adjecentY = y + directionY[direction];
                        int oppositeX = x - directionX[direction];
                        int oppositeY = y - directionY[direction];

                        if (isInBounds(adjecentX, adjecentY)) {
                            Piece adjacent = board[adjecentX][adjecentY];
                            if (adjacent != null && adjacent.getOwner() == 0) {

                                if (isInBounds(oppositeX, oppositeY) && board[oppositeX][oppositeY] == null) {

                                    for (int i = 0; i < SIZE; i++) {
                                        for (int j = 0; j < SIZE; j++) {
                                            Piece potentialMover = board[i][j];
                                            if (potentialMover != null && potentialMover.getOwner() == 0) {
                                                if (isPathClear(i, j, oppositeX, oppositeY)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    /**
     * <h3>Checks if the AI can win the game with a final capture.</h3>
     * @return true if the move is possible for the AI, false if it is not.
     */
    public boolean endMoveAIPossible() {
        int remainingPlayerPieces = 0;

        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Piece p = board[x][y];
                if (p != null && p.getOwner() == 0 && !p.isDux()) {
                    remainingPlayerPieces++;
                }
            }
        }

        return remainingPlayerPieces == 1 && capturePiecePlayerPossible();
    }

    /**
     * <h3>Checks if the player can win the game with a final capture.</h3>
     * @return true if the move is possible for the player, false if it is not.
     */
    public boolean endMovePlayerPossible() {
        int remainingAIPieces = 0;

        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Piece p = board[x][y];
                if (p != null && p.getOwner() == 1 && !p.isDux()) {
                    remainingAIPieces++;
                }
            }
        }
        if(capturePieceAIPossible() && remainingAIPieces == 1) {
            return true;
        }
        return false;

    }

    /**
     * <h3>Checks if the AI can set up a capture by moving next to a player's piece.</h3>
     * @return true if the move is possible, false otherwise.
     */
    public boolean startCaptureAIPossible() {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Piece playerPiece = board[x][y];

                if (playerPiece != null && playerPiece.getOwner() == 0) {
                    for (int dir = 0; dir < 4; dir++) {
                        int adjX = x + dx[dir];
                        int adjY = y + dy[dir];

                        if (isInBounds(adjX, adjY) && board[adjX][adjY] == null) {
                            for (int i = 0; i < SIZE; i++) {
                                for (int j = 0; j < SIZE; j++) {
                                    Piece aiPiece = board[i][j];
                                    if (aiPiece != null && aiPiece.getOwner() == 1) {
                                        if (isPathClear(i, j, adjX, adjY)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    /**
     * <h3>Determines whether there are no significant moves left for the AI.</h3>
     * @return true if no significant moves are possible, false if the AI can still make a significant move.
     */
    public boolean noSignificantMoveAIPossible() {
        if(!endMoveAIPossible() && !endMovePlayerPossible() && !capturePieceAIPossible() && !capturePiecePlayerPossible() && !startCaptureAIPossible()){
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * <h3>Retrieves the current board.</h3>
     * @return The current board state.
     */
    public Piece[][] getBoard() {
        return board;
    }

    /**
     * <h3>Creates a copy of the current board.</h3>
     * @return A copy of the current board.
     */
    public Piece[][] copyBoard() {
        Piece[][] newBoard = new Piece[8][8];
        for (int i = 0; i < 8; i++) {
            System.arraycopy(board[i], 0, newBoard[i], 0, 8);
        }
        return newBoard;
    }

    public void setBoard(Piece[][] newBoard) {
        this.board = newBoard;
    }

}
