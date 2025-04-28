package appname.model;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class Board {
    private final int SIZE = 8;
    private Piece[][] board;

    public Board() {
        board = new Piece[SIZE][SIZE];
    }

    public boolean isCellEmpty(int x, int y) {
        return board[x][y] == null;
    }

    public boolean placePiece(Piece piece, int x, int y) {
        if (isCellEmpty(x, y)) {
            piece.update(new Pos(x, y));
            board[x][y] = piece;
            return true;
        }
        return false;
    }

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

        // Players 8 regular pieces
        for (int y = SIZE - 1; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                board[x][y] = new Piece(x, y, 0);
            }
        }

        // AI Dux
        board[4][1] = new Piece(3, 1, 3);
        // Players Dux
        board[3][6] = new Piece(3, 6, 2);


        exportBoardToCSV("resources/output/board.csv");


    }

    public Piece getPiece(int x, int y) {
        return board[x][y];
    }

    public int getSize() {
        return SIZE;
    }

    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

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

    public void removePiece(int x, int y) {
        board[x][y] = null;
    }

    public void determineGoodMove(Move move) {

    }
    public void determineRandomMove(Move move) {

    }
    public boolean endWinningPositionAIPossible() {
        return false;
    }
    public void determineBlockEndMove(Move move) {

    }
    public void determineWinningPosition(Move move) {

    }
    public boolean endWinningPositionPlayerPossible() {
        return false;

    }
    public void determineBlockWinningPositionMove(Move move) {

    }
    public boolean endMoveAIPossible() {
        return false;
    }
    public boolean endMovePlayerPossible() {
        return false;
    }
    public void determineEndMove(Move move) {

    }
    public boolean otherFactPossible(){
        return false;
    }
}
