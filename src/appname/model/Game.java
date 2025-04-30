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
    boolean duxDead = false;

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

    private boolean isAiPiece(Piece piece) {
        return piece.getOwner() == 1 || piece.getOwner() == 3;
    }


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

    private boolean isOpponent(int pieceOwner) {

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
                if (!piece.isDux()) {
                    return false;
                }
            }
            x += dx;
            y += dy;
        }


        return board.isCellEmpty(endX, endY);
    }


    @Override
    public boolean checkGameState() {
        return true;
    }

    @Override
    public void processMove(Placement place) {
        currentPlayerIndex = 0;
        if (!movePiece(place.getStartPos(), place.getEndPos())) {
            return;
        }

        checkAndCapturePieces();

        currentPlayerIndex = 1;
    }

    @Override
    public boolean endGame() {
       return false;
    }
    public void setDuxDead (){
        return;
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