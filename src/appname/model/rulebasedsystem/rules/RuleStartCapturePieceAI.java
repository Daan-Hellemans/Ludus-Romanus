package appname.model.rulebasedsystem.rules;

import appname.model.*;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RuleStartCapturePieceAI extends Rule {


    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return true;

    }

    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        List<Move> validMoves = new ArrayList<>();

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece opponentPiece = board.getBoard()[x][y];

                if (opponentPiece != null && opponentPiece.getOwner() == 0) {
                    for (int dir = 0; dir < 4; dir++) {
                        int adjX = x + dx[dir];
                        int adjY = y + dy[dir];

                        if (board.isInBounds(adjX, adjY) && board.getBoard()[adjX][adjY] == null) {
                            for (int i = 0; i < 8; i++) {
                                for (int j = 0; j < 8; j++) {
                                    Piece aiPiece = board.getBoard()[i][j];

                                    if (aiPiece != null && aiPiece.getOwner() == 1) {
                                        if (board.isPathClear(i, j, adjX, adjY)) {
                                            validMoves.add(new Move(new Placement( new Pos(i, j), new Pos(adjX, adjY)),0));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (!validMoves.isEmpty()) {
            Random random = new Random();
            Move chosenMove = validMoves.get(random.nextInt(validMoves.size()));

            Pos startPos = chosenMove.getStartPos();
            Pos endPos = chosenMove.getEndPos();

            board.movePiece(startPos, endPos);
            board.isAnyPieceSurrounded(board.getBoard());


            return true;
        }

        return false;
    }
}