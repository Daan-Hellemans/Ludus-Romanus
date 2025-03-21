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

    public Game(Board board) {
        this.board = board;
    }

    public boolean placeInitialPiece(int x, int y) {
        if (!placementPhase || !board.isCellEmpty(x, y)){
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
        if (placementPhase) return false;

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
            int x = piece.getPosX();
            int y = piece.getPosY();

            int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
            Collections.shuffle(Arrays.asList(directions));

            for (int[] dir : directions) {
                int newX = x + dir[0];
                int newY = y + dir[1];

                if (isInBounds(newX, newY) && board.isCellEmpty(newX, newY)) {
                    return board.movePiece(new Pos(x, y), new Pos(newX, newY));
                }
            }
        }

        return false;
    }


    private boolean isAiPiece(Piece piece) {
        return piece.getOwner() == 1;
    }



    private boolean isInBounds(int x, int y) {
        return x >= 0 && x < board.getSize() && y >= 0 && y < board.getSize();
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
        movePiece(place.getStartPos(), place.getEndPos());
    }





    public boolean movePiece(Pos from, Pos to) {
        if (placementPhase) return false;
        return board.movePiece(from, to);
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
