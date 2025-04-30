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

    /**
     * <h3>Creates the board.</h3>
     */
    public Board() {
        board = new Piece[SIZE][SIZE];
    }

    /**
     * <h3>Checks if the cell at x and y coordinates is empty.</h3>
     * @param x X-coordinate on the board
     * @param y Y-coordinate on the board
     * @return true if the position at the given coordinates is not ocupied by a piece, false if there is a piece.
     */
    public boolean isCellEmpty(int x, int y) {
        return board[x][y] == null;
    }


    /**
     * <h3>Places a piece on the board at the specified coordinates, only if the cell is empty.</h3>
     * <h4>If the cell is already occupied, the placement is rejected.</h4>
     * @param piece The piece that is to be placed
     * @param x X-coordinate on the board
     * @param y Y-coordinate on the board
     * @return true if the piece was placed successfully, false if the place couldn't be placed.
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
     * <h3>Moves a piece from a position on the board to another, if the move is valid.</h3>
     * <h4>A move is valid if the destination cell is empty.</h4>
     * @param from The current position of the piece
     * @param to The target position
     * @return true if the piece was moved, false if the source cell is empty or the target cell is occupied.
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
     * <h3>Clears the board <br>Places AI pieces <br>Places player pieces <br>Places the two dux pieces <br>Exports the board state to an CSV file</h3>
     */
    public void initializeDefaultPieces() {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                board[x][y] = null;
            }
        }

        for (int y = 0; y < 1; y++) {
            for (int x = 0; x < SIZE; x++) {
                board[x][y] = new Piece(x, y, 1);
            }
        }

        for (int y = SIZE - 1; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                board[x][y] = new Piece(x, y, 0);
            }
        }

        board[4][1] = new Piece(3, 1, 3);
        board[3][6] = new Piece(3, 6, 2);


        exportBoardToCSV("resources/output/board.csv");


    }

    /**
     * <h3>Returns a piece at the specified coordinates on the board.</h3>
     * @param x X-coordinate on the board
     * @param y Y-coordinate on the board
     * @return The piece at x, y coordinates, null if the cell is empty.
     */
    public Piece getPiece(int x, int y) {
        return board[x][y];
    }

    /**
     * <h3>Returns the board size.</h3>
     * @return board size.
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * <h3>Checks if the coordinates are within the board bounds.</h3>
     * @param x X-coordinate on the board
     * @param y Y-coordinate on the board
     * @return true if it is in bounds, false if it is not.
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    /**
     * <h3>Exports the curent board to CSV.</h3>
     * <h4>Encodes pieces using numeric values based on type and owner.</h4>
     * @param filePath the destination of the file path
     */
    public void exportBoardToCSV(String filePath) {
        try {
            File file = new File(filePath);
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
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
     * <h3>Removes the piece at the given coordinates.</h3>
     * @param x X-coordinate on the board
     * @param y Y-coordinate on the board
     */
    public void removePiece(int x, int y) {
        board[x][y] = null;
    }

    /**
     * <h3>Checks if any piece on the board is surrounded, on all four sides, by enemy pieces or edges.</h3>
     * @param board The board at the specific state
     * @return true if any piece is surrounded, false if no piece is surrounded.
     */
    public boolean isAnyPieceSurrounded(Piece[][] board) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                Piece currentPiece = board[x][y];

                if (currentPiece == null) {
                    continue;
                }

                boolean isSurrounded = true;

                for (int dir = 0; dir < 4; dir++) {
                    int newX = x + dx[dir];
                    int newY = y + dy[dir];

                    if (newX >= 0 && newX < board.length && newY >= 0 && newY < board[0].length) {
                        Piece neighbor = board[newX][newY];

                        if (neighbor == null || currentPiece.isFriendly(neighbor)) {
                            isSurrounded = false;
                            break;
                        }
                    }
                }

                if (isSurrounded) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * <h3>Checks if any dux on the board is surrounded, on all four sides, by enemy pieces or edges.</h3>
     * @param board The board at the specific state
     * @return true if any dux is surrounded, false if no dux is surrounded.
     */
    public boolean isDuxSurrounded(Piece[][] board) {
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                Piece currentPiece = board[x][y];

                if (currentPiece != null && currentPiece.isDux()) {
                    if (isAnyPieceSurrounded(board)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * <h3>Checks if all the pieces, excluding the dux, of a given player have been captured.</h3>
     * @param board The board at the specific state
     * @param owner The owner of the pieces (0, 1)
     * @return true if all the pieces have been captured, false if all the pieces have not been captured yet.
     */
    public boolean areAllPawnsDead(Piece[][] board, int owner) {
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[0].length; y++) {
                Piece currentPiece = board[x][y];
                if (currentPiece != null && currentPiece.getOwner() == owner && !currentPiece.isDux()) {
                    return false;
                }
            }
        }
        return true;
    }


    /**
     * <h3>Checks if the AI can capture one of the player's pieces in the current board state.</h3>
     * @return true if a capture is possible, false if a capture it is not possible.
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
     * <h3>Checks if a path is clear between two positions.</h3>
     * @param fromX starting position X-coordinate
     * @param fromY starting position y-coordinate
     * @param toX target position X-coordinate
     * @param toY target position Y-coordinate
     * @return true if the path is not blocked by any piece, false if the path is blocked.
     */
    private boolean isPathClear(int fromX, int fromY, int toX, int toY) {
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
     * @return true if a capture is possible, false if a capture is not possible.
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
     * <h3>Checks if the AI can make a final capturing move.</h3>
     * @return true if the end move is possible, false if the end move is not possible.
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

        return remainingPlayerPieces == 1 && capturePieceAIPossible();
    }

    /**
     * <h3>Checks if the player can make a final capturing move.</h3>
     * @return true if the end move is possible, false if the end move is not possible.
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
        System.out.println(remainingAIPieces);

        if(capturePiecePlayerPossible() && remainingAIPieces == 1) {
            return true;
        }
        return false;

    }

    /**
     * <h3>Checks if the AI can initiate a capture.</h3>
     * @return true if a capture can be initiated, false if a capture can't be initiated.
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
     * <h3>Checks if no significant move can be made by the AI.</h3>
     * @return true if no significant move can be made, false otherwise.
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
     * <h3>Returns the entire board state.</h3>
     * @return Array representing the board.
     */
    public Piece[][] getBoard() {
        return board;
    }
}
