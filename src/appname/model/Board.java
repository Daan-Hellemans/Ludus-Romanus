package appname.model;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Board {
    private final int SIZE = 8;
    private Piece[][] board;
    private String[][] boardPrint;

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
        exportBoardToCSV("C:/Users/danil/Desktop/output/board.csv");
        return true;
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    Piece piece = board[x][y];
                    if (piece == null) {
                        writer.write("0");
                    } else {
                        // 1 = player piece, 2 = AI piece, 3 = player Dux, 4 = AI Dux
                        if (piece.isDux()) {
                            writer.write(piece.getOwner() == 0 ? "3" : "4");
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
            writer.newLine(); // separate board states
        } catch (IOException e) {
            System.err.println("Failed to export board: " + e.getMessage());
        }
    }

    public void removePiece(int x, int y) {
        System.out.println("removePiece() called.");
        board[x][y] = null;
    }
}
