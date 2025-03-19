package appname.model;

import java.util.Random;

public class AI extends Player {
    private boolean aiTurn;
    private final Board board;
    private Game game;

    public AI(Board board, Game game) {
        super("Bot");
        this.board = board;
        this.game = game;
    }

    // AI places a piece randomly during the placement phase
    public void aiPlacePiece() {

            if (this.game == null) {
                System.out.println("Error: game is null in AI class!");
                return;
            }


        Random random = new Random();
        int rows = board.getRows();
        int cols = board.getCols();

        // Keep trying until a valid position is found
        while (true) {
            int row = random.nextInt(rows);
            int col = random.nextInt(cols);

            // Create a Placement for the piece to place at the random position
            Placement place = new Placement(new Pos(col, row), new Pos(col, row));

            // Process the AI's move using game logic
            if (game.checkValidMove(place)) {
                game.processMove(place);  // AI places its piece
                break;
            }
        }
    }

    // AI makes a random move during the game phase
    public void aiMakeMove() {
        Random random = new Random();
        int[][] grid = board.getBoard();
        int rows = grid.length;
        int cols = grid[0].length;

        // Keep trying until a valid move is found
        while (true) {
            int startX = random.nextInt(cols);
            int startY = random.nextInt(rows);

            // Find an AI piece to move
            if (grid[startY][startX] == 2) {  // AI piece
                int endX = random.nextInt(cols);
                int endY = random.nextInt(rows);

                Placement move = new Placement(new Pos(startX, startY), new Pos(endX, endY));

                // Process the AI's move using game logic
                if (game.checkValidMove(move)) {
                    game.processMove(move);  // AI moves the piece
                    break;
                }
            }
        }
    }

    public boolean isAiTurn() {
        return aiTurn;
    }

    public void setAiTurn(boolean aiTurn) {
        this.aiTurn = aiTurn;
    }

    public void setGame(Game game) {
        this.game = game;
    }
}

