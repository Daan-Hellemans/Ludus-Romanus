package appname.model;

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
        if (piece == null || !isCellEmpty(to.getPosX(), to.getPosY())){
            return false;
        }


        board[to.getPosX()][to.getPosY()] = piece;
        board[from.getPosX()][from.getPosY()] = null;
        piece.update(to);
        return true;
    }






    public Piece getPiece(int x, int y) {
        return board[x][y];
    }

    public int getSize() {
        return SIZE;
    }
}
