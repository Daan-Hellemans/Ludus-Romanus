package appname.model;

public class Board {
    private final int rows;
    private final int cols;
    private static int[][] board;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        board = new int[rows][cols];  // 0 = empty, 1 = player, 2 = AI
    }

    public static int[][] getBoard() {
        return board;
    }

    public void placePiece(int x, int y, int player) {
        if (board[y][x] == 0) {  // Make sure tile is empty
            board[y][x] = player;
        }
    }

    public void movePiece(Placement move) {
        Pos start = move.getStartPos();
        Pos end = move.getEndPos();

        int player = board[start.getPosY()][start.getPosX()];
        board[start.getPosY()][start.getPosX()] = 0;
        board[end.getPosY()][end.getPosX()] = player;
    }

    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < cols && y >= 0 && y < rows;
    }

    public boolean isTileEmpty(int x, int y) {
        return board[y][x] == 0;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
