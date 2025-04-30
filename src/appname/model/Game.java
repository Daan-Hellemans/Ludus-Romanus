package appname.model;

import appname.model.rulebasedsystem.InferenceEngine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * <h3>Manages the core logic of the entire game.</h3>
 */
public class Game implements Rules {
    private final Board board;
    private int currentPlayerIndex = 0;
    private Pos lastMovedTo = null;
    private int movesWithoutCapture = 0;
    private boolean gameOver;
    private String winner;
    private InferenceEngine inferenceEngine;


    /**
     * <h3>Constructs a new Game instance with the given board.</h3>
     * <h4>Initializes the board with default pieces.</h4>
     * @param board The game board
     */
    public Game(Board board) {
        this.board = board;
        board.initializeDefaultPieces();
    }

    /**
     * <h3>Allows the AI to make a valid move, if possible.</h3>
     * <h4>Uses rule-based logic and randoms to determine a legal move.</h4>
     * @return true if the move was made, false if the move was not made.
     */
    public boolean aiMakeMove() {
        int originalPlayerIndex = currentPlayerIndex;
        currentPlayerIndex = 1;

        InferenceEngine engine = new InferenceEngine();
        engine.determineFacts(board);


        List<Piece> aiPieces = new ArrayList<>();
        for (int x = 0; x < board.getSize(); x++) {
            for (int y = 0; y < board.getSize(); y++) {
                Piece piece = board.getPiece(x, y);
                if (piece != null && isAiPiece(piece)) {
                    aiPieces.add(piece);
                }
            }
        }

        Collections.shuffle(aiPieces);


        for (Piece piece : aiPieces) {
            int startX = piece.getPosX();
            int startY = piece.getPosY();
            int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            Collections.shuffle(Arrays.asList(directions));
            for (int[] dir : directions) {
                int dx = dir[0];
                int dy = dir[1];
                int x = startX;
                int y = startY;
                List<Pos> reachablePositions = new ArrayList<>();
                while (true) {
                    x += dx;
                    y += dy;
                    if (!board.isInBounds(x, y)) {
                        break;
                    }
                    if (!board.isCellEmpty(x, y)) {
                        break;
                    }
                    reachablePositions.add(new Pos(x, y));
                }
                if (!reachablePositions.isEmpty()) {
                    Collections.shuffle(reachablePositions);

                    Pos targetPos = reachablePositions.get(0);
                    if (movePiece(new Pos(startX, startY), targetPos)) {

                        checkAndCapturePieces();


                        currentPlayerIndex = 0;
                        return true;
                    }
                }
            }
        }
        currentPlayerIndex = originalPlayerIndex;
        return false;
    }

    /**
     * <h3>Determines if a piece belongs to the AI.</h3>
     * @param piece The piece checked
     * @return true if the piece belongs to the AI.
     */
    private boolean isAiPiece(Piece piece) {
        return piece.getOwner() == 1 || piece.getOwner() == 3;
    }

    /**
     * <h3>Determine if a capture for the target at (x,y) was caused by the most recent move.</h3>
     * @param x Target X
     * @param y Target Y
     * @param dx1 Direction x1
     * @param dy1 Direction y1
     * @param dx2 Direction x2
     * @param dy2 Direction y2
     * @return true if at least one of the two opposite sides around (x,y) was occupied by the piece moved in the latest turn.
     */
    private boolean captureCausedByMove(int x, int y, int dx1, int dy1, int dx2, int dy2) {
        if (lastMovedTo == null) return true;

        int lastX = lastMovedTo.getPosX();
        int lastY = lastMovedTo.getPosY();

        int x1 = x + dx1, y1 = y + dy1;
        int x2 = x + dx2, y2 = y + dy2;

        boolean side1Moved = board.isInBounds(x1, y1) && x1 == lastX && y1 == lastY;
        boolean side2Moved = board.isInBounds(x2, y2) && x2 == lastX && y2 == lastY;

        return side1Moved || side2Moved;

    }

    /**
     * <h3>Checks and captures all enemy pieces according to the rules.</h3>
     */
    private void checkAndCapturePieces() {
        for (int x = 0; x < board.getSize(); x++) {
            for (int y = 0; y < board.getSize(); y++) {
                Piece target = board.getPiece(x, y);
                if (target == null) continue;
                int owner = target.getOwner();

                if (!isOpponent(owner)) continue;

                if (target.isDux()) {
                    boolean up = !board.isInBounds(x, y - 1) || isFriendlyTo(currentPlayerIndex, board.getPiece(x, y - 1));
                    boolean down = !board.isInBounds(x, y + 1) || isFriendlyTo(currentPlayerIndex, board.getPiece(x, y + 1));
                    boolean left = !board.isInBounds(x - 1, y) || isFriendlyTo(currentPlayerIndex, board.getPiece(x - 1, y));
                    boolean right = !board.isInBounds(x + 1, y) || isFriendlyTo(currentPlayerIndex, board.getPiece(x + 1, y));

                    if (up && down && left && right) {
                        board.removePiece(x, y);
                    }
                    continue;
                }


                boolean horizontalCapture = isCaptureLine(x, y, -1, 0, 1, 0, currentPlayerIndex);
                boolean verticalCapture = isCaptureLine(x, y, 0, -1, 0, 1, currentPlayerIndex);

                if (horizontalCapture && captureCausedByMove(x, y, -1, 0, 1, 0)) {
                    board.removePiece(x, y);
                    continue;
                }
                if (verticalCapture && captureCausedByMove(x, y, 0, -1, 0, 1)) {
                    board.removePiece(x, y);
                }
            }

        }
    }

    /**
     * <h3>Checks if the piece owner is oponent to the current player.</h3>
     * @param pieceOwner The owner of the piece
     * @return true if the piece owner is oponent to the current player, false otherwise.
     */
    private boolean isOpponent(int pieceOwner) {

        if (currentPlayerIndex == 0) {
            return pieceOwner == 1 || pieceOwner == 3;
        } else {
            return pieceOwner == 0 || pieceOwner == 2;
        }
    }

    /**
     * <h3>Checks if the piece owner is the current player.</h3>
     * @param playerIndex Index of the player (0, 1)
     * @param piece The piece to compare
     * @return true if the piece is friendly, false if the piece is not.
     */
    private boolean isFriendlyTo(int playerIndex, Piece piece) {
        if (piece == null){
            return false;
        }

        int owner = piece.getOwner();
        return playerIndex == 0 ? (owner == 0 || owner == 2) : (owner == 1 || owner == 3);
    }

    /**
     * <h3>Dtermine if a piece is between two friendly pieces.</h3>
     * @param x Target X
     * @param y Target Y
     * @param dx1 Direction x1
     * @param dy1 Direction y1
     * @param dx2 Direction x2
     * @param dy2 Direction y2
     * @param capturerIndex The current player index (0,1)
     * @return true if capture conditions are met.
     */
    private boolean isCaptureLine(int x, int y, int dx1, int dy1, int dx2, int dy2, int capturerIndex) {
        int x1 = x + dx1, y1 = y + dy1;
        int x2 = x + dx2, y2 = y + dy2;

        if (!board.isInBounds(x1, y1) || !board.isInBounds(x2, y2)) {
            return false;
        }

        Piece side1 = board.getPiece(x1, y1);
        Piece side2 = board.getPiece(x2, y2);

        boolean side1Friendly = isFriendlyTo(capturerIndex, side1);
        boolean side2Friendly = isFriendlyTo(capturerIndex, side2);

        return side1Friendly && side2Friendly;
    }


    /**
     * <h3>Validates whether a move is legal.</h3>
     * @param placement The move to validate
     * @return true if the move is valid.
     */
    @Override
    public boolean checkValidMove(Placement placement) {
        Pos start = placement.getStartPos();
        Pos end = placement.getEndPos();
        int startX = start.getPosX();
        int startY = start.getPosY();
        int endX = end.getPosX();
        int endY = end.getPosY();
        if (startX != endX && startY != endY) {
            return false;
        }

        Piece piece = board.getPiece(startX, startY);
        if (piece == null) return false;

        int dx = Integer.compare(endX, startX);
        int dy = Integer.compare(endY, startY);

        int x = startX + dx;
        int y = startY + dy;

        while (x != endX || y != endY) {
            if (!board.isCellEmpty(x, y)) {
                return false;
            }
            x += dx;
            y += dy;
        }

        return board.isCellEmpty(endX, endY);
    }

    /**
     * <h3>Checks if the game is in a winning or end state.</h3>
     * @return true always for now.
     */
    @Override
    public boolean checkGameState() {
        return true;
    }

    /**
     * <h3>Applies a player move and updates the game state.</h3>
     * @param place The move to apply
     */
    @Override
    public void processMove(Placement place) {
        currentPlayerIndex = 0;
        if (!movePiece(place.getStartPos(), place.getEndPos())) {
            return;
        }

        checkAndCapturePieces();
        currentPlayerIndex = 1;
    }

    /**
     * <h3>Moves a piece from one position to another on the board.</h3>
     * <h4>Updates the last moved-to position if the move is successful.</h4>
     * @param from Starting position
     * @param to Destination position
     * @return true if the move was successful, false otherwise
     */
    public boolean movePiece(Pos from, Pos to) {
        boolean moved = board.movePiece(from, to);

        if (moved) {
            lastMovedTo = to;
        }
        return moved;
    }

    /**
     * <h3>Returns the current player index.</h3>
     * @return the index (0 or 1) of the current player
     */
    public int getCurrentPlayer() {
        return currentPlayerIndex;
    }

    /**
     * <h3>Returns the current board state.</h3>
     * @return the current board state
     */
    public Board getBoard() {
        return board;
    }

    /**
     * <h3>Ends the game.</h3>
     * @return false (no effect currently)
     */
    @Override
    public boolean endGame() {
    return false;
    }

    /**
     * <h3>Checks if the game is over.</h3>
     * @return true if the game is over
     */
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * <h3>Returns the winner's name or index.</h3>
     * @return the winner's name or ID
     */
    public String getWinner() {
        return winner;
    }




}