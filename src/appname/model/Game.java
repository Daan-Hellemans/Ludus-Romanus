package appname.model;

import appname.model.rulebasedsystem.InferenceEngine;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Game implements Rules {
    private final Board board;
    private final int maxPlacementsPerPlayer = 5;
    private int currentPlayerIndex = 0;
    private int[] placedCount = new int[]{0, 0};
    private boolean placementPhase = true;
    private Pos lastMovedTo = null;
    private int movesWithoutCapture = 0;
    private boolean gameOver = false;
    private String winner;


    public Game(Board board) {
        this.board = board;
        this.placementPhase = false;
        board.initializeDefaultPieces();
    }

    public boolean placeInitialPiece(int x, int y) {
        if (!placementPhase || !board.isCellEmpty(x, y)) {
            return false;
        }
        Piece newPiece = new Piece(x, y, currentPlayerIndex);
        boolean placed = board.placePiece(newPiece, x, y);
        if (placed) {
            placedCount[currentPlayerIndex]++;
            if (placedCount[0] >= maxPlacementsPerPlayer && placedCount[1] >= maxPlacementsPerPlayer) {
                placementPhase = false;
            } else {
                // switch turn for placement phase
                currentPlayerIndex = 1 - currentPlayerIndex;
            }
            return true;
        }
        return false;
    }

    public boolean aiMakeMove() {
            if (placementPhase) {
                return false;
            }

            int originalPlayerIndex = currentPlayerIndex;
            currentPlayerIndex = 1;

            InferenceEngine engine = new InferenceEngine();
            engine.determineFacts(board);

            currentPlayerIndex = 0;

            return true;
        }


    private boolean isAiPiece(Piece piece) {
        // AI pieces include owner 1 (AI pawn) and 3 (AI Dux)
        // Player pieces include 2 (AI pawn) and 4 (AI Dux)
        return piece.getOwner() == 1 || piece.getOwner() == 3;
    }

    /*
     Determine if a capture for the target at (x,y) was caused by the current move.
     Returns true if at least one of the two opposite sides around (x,y) was occupied by the piece moved in the latest turn.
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

    public void checkAndCapturePieces() {
        boolean captureOccurred = false;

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
                        captureOccurred = true;

                        winner = (currentPlayerIndex == 0) ? "You" : "AI";
                        gameOver = true;
                        return;
                    }
                    continue;
                }

                boolean horizontalCapture = isCaptureLine(x, y, -1, 0, 1, 0, currentPlayerIndex)
                        && captureCausedByMove(x, y, -1, 0, 1, 0);
                boolean verticalCapture = isCaptureLine(x, y, 0, -1, 0, 1, currentPlayerIndex)
                        && captureCausedByMove(x, y, 0, -1, 0, 1);

                if (horizontalCapture || verticalCapture) {
                    board.removePiece(x, y);
                    captureOccurred = true;
                }
            }
        }

        // after scanning the whole board update movesWithoutCapture
        if (captureOccurred) {
            movesWithoutCapture = 0;
        } else {
            movesWithoutCapture++;
        }

        // check for game over state
        int playerCount = countPiecesForOwner(0);
        int aiCount = countPiecesForOwner(1);

        if (playerCount == 0) {
            winner = "AI";
            gameOver = true;
        } else if (aiCount == 0) {
            winner = "You";
            gameOver = true;
        } else if (movesWithoutCapture >= 30) {
            if (playerCount > aiCount) {
                winner = "You";
            } else if (aiCount > playerCount) {
                winner = "AI";
            } else {
                winner = "Draw";
            }
            gameOver = true;
        }
    }



    // checks if a pieceOwner is an opponent of the current player
    private boolean isOpponent(int pieceOwner) {

        if (currentPlayerIndex == 0) {
            return pieceOwner == 1 || pieceOwner == 3;
        } else {
            return pieceOwner == 0 || pieceOwner == 2;
        }
    }

    // checks if a given piece is friendly to a players piece
    private boolean isFriendlyTo(int playerIndex, Piece piece) {
        if (piece == null){
            return false;
        }

        int owner = piece.getOwner();
        return playerIndex == 0 ? (owner == 0 || owner == 2) : (owner == 1 || owner == 3);
    }

    /*
     checks if the piece at (x,y) is bracketed by the current players pieces or board edges
     [dx1, dy1] and [dx2, dy2] represent opposite directions (left/right or up/down)
     */
    private boolean isCaptureLine(int x, int y, int dx1, int dy1, int dx2, int dy2, int capturerIndex) {
        int x1 = x + dx1, y1 = y + dy1;
        int x2 = x + dx2, y2 = y + dy2;

        // if either side is out of bounds return false
        if (!board.isInBounds(x1, y1) || !board.isInBounds(x2, y2)) {
            return false;
        }

        Piece side1 = board.getPiece(x1, y1);
        Piece side2 = board.getPiece(x2, y2);

        // both sides must be friendly pieces (not empty or enemy)
        boolean side1Friendly = isFriendlyTo(capturerIndex, side1);
        boolean side2Friendly = isFriendlyTo(capturerIndex, side2);

        return side1Friendly && side2Friendly;
    }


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

    public int countPiecesForOwner(int owner) {

        int count = 0;
        for (int x = 0; x < board.getSize(); x++) {
            for (int y = 0; y < board.getSize(); y++) {
                Piece piece = board.getBoard()[x][y];
                if (piece != null && piece.getOwner() == owner) {
                    count++;
                }
            }
        }
        return count;
    }



    @Override
    public boolean checkGameState() {
        // Implement later
        return true;
    }

    @Override
    public void processMove(Placement place) {
        currentPlayerIndex = 0;
        // make attempt to make a move, if fails do nothing
        if (!movePiece(place.getStartPos(), place.getEndPos())) {
            return;
        }

        // after a successful move perform any captures
        checkAndCapturePieces();

        // set up for AI's turn next
        currentPlayerIndex = 1;
    }

    public boolean movePiece(Pos from, Pos to) {
        if (placementPhase) return false;
        boolean moved = board.movePiece(from, to);

        if (moved) {
            lastMovedTo = to;
        }
        return moved;
    }

    public boolean isPlacementPhase() {
        return placementPhase;
    }

    public int getCurrentPlayer() {
        return currentPlayerIndex;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getWinner() {
        return winner;
    }

    @Override
    public boolean endGame() {
        return false;
    }



}