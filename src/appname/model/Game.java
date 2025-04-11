package appname.model;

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

    public Game(Board board) {
        this.board = board;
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
                currentPlayerIndex = 1 - currentPlayerIndex;
            }
            return true;
        }
        return false;
    }

    public boolean aiMakeMove() {
        // Do nothing if still in placement phase
        if (placementPhase) {
            return false;
        }
        // Set current player to AI (1) for this turn
        int originalPlayerIndex = currentPlayerIndex;
        currentPlayerIndex = 1;
        List<Piece> aiPieces = new ArrayList<>();
        // Collect all AI pieces (owner 1 or AI's Dux)
        for (int x = 0; x < board.getSize(); x++) {
            for (int y = 0; y < board.getSize(); y++) {
                Piece piece = board.getPiece(x, y);
                if (piece != null && isAiPiece(piece)) {
                    aiPieces.add(piece);
                }
            }
        }

        // We shuffle for unpredictability, otherwise it would always pick first piece from the list
        Collections.shuffle(aiPieces);


        // Try moves for each AI piece in random order
        for (Piece piece : aiPieces) {
            int x = piece.getPosX();
            int y = piece.getPosY();
            int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
            Collections.shuffle(Arrays.asList(directions));
            for (int[] dir : directions) {
                int newX = x + dir[0];
                int newY = y + dir[1];
                if (board.isInBounds(newX, newY) && board.isCellEmpty(newX, newY)) {
                    // Make the move
                    if (movePiece(new Pos(x, y), new Pos(newX, newY))) {
                        // Capture any pieces as a result of this move
                        checkAndCapturePieces();
                        // Switch back to player (0) for next turn
                        currentPlayerIndex = 0;
                        return true;
                    }
                }
            }
        }
        // Refresh original player index if no move made
        currentPlayerIndex = originalPlayerIndex;
        return false;
    }

    private boolean isAiPiece(Piece piece) {
        // AI pieces include owner 1 (AI man) and 3 (AI Dux)
        return piece.getOwner() == 1 || piece.getOwner() == 3;
    }

    /*
     Determine if a capture for target at (x,y) was caused by the current move.
     Returns true if at least one of the blocking sides was the piece moved in the latest turn.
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

    private void checkAndCapturePieces() {
        for (int x = 0; x < board.getSize(); x++) {
            for (int y = 0; y < board.getSize(); y++) {
                Piece target = board.getPiece(x, y);
                if (target == null) continue;
                int owner = target.getOwner();
                // Only capture opponent pieces
                if (!isOpponent(owner)) continue;
                if (target.isDux()) {
                    // Dux must be surrounded on all 4 sides by enemies or edges
                    boolean up = !board.isInBounds(x, y - 1) || isFriendlyTo(currentPlayerIndex, board.getPiece(x, y - 1));
                    boolean down = !board.isInBounds(x, y + 1) || isFriendlyTo(currentPlayerIndex, board.getPiece(x, y + 1));
                    boolean left = !board.isInBounds(x - 1, y) || isFriendlyTo(currentPlayerIndex, board.getPiece(x - 1, y));
                    boolean right = !board.isInBounds(x + 1, y) || isFriendlyTo(currentPlayerIndex, board.getPiece(x + 1, y));
                    if (up && down && left && right) {
                        board.removePiece(x, y);
                        // END GAME
                    }
                    continue; // Skip regular capture for Dux
                }
                // Capture opponent piece if bracketed by current players pieces (enemy or edges) on both sides.
                // Make sure the capture was caused by this turns move (target piece did not move voluntarily into the trap)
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

    private boolean isOpponent(int pieceOwner) {
        // Opponent pieces for player (0) are owners 1 and 3, for AI (1) are owners 0 and 2
        if (currentPlayerIndex == 0) {
            return pieceOwner == 1 || pieceOwner == 3;
        } else {
            return pieceOwner == 0 || pieceOwner == 2;
        }
    }

    private boolean isFriendlyTo(int playerIndex, Piece piece) {
        if (piece == null){
            return false;
        }
        int owner = piece.getOwner();
        return playerIndex == 0 ? (owner == 0 || owner == 2) : (owner == 1 || owner == 3);
    }

    /*
     Checks if the piece at (x,y) is bracketed by the current players pieces or board edges along a line.
     */
    private boolean isCaptureLine(int x, int y, int dx1, int dy1, int dx2, int dy2, int capturerIndex) {
        int x1 = x + dx1, y1 = y + dy1;
        int x2 = x + dx2, y2 = y + dy2;
        boolean out1 = !board.isInBounds(x1, y1);
        boolean out2 = !board.isInBounds(x2, y2);
        Piece side1 = out1 ? null : board.getPiece(x1, y1);
        Piece side2 = out2 ? null : board.getPiece(x2, y2);

        // A side counts as friendly if it is off the board or occupied by the capturer piece
        boolean side1Friendly = out1 || isFriendlyTo(capturerIndex, side1);
        boolean side2Friendly = out2 || isFriendlyTo(capturerIndex, side2);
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

        if (startX != endX && startY != endY) return false;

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


    @Override
    public boolean checkGameState() {
        // Implement later
        return true;
    }

    @Override
    public void processMove(Placement place) {
        // Set current player to Player (0) for player's move
        currentPlayerIndex = 0;
        // Attempt to move the piece
        if (!movePiece(place.getStartPos(), place.getEndPos())) {
            return;
        }
        // After moving perform capture according to rules
        checkAndCapturePieces();
        // Switch to AI (1) for next turn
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
}
