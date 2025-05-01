package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.Move;
import appname.model.Piece;
import appname.model.Pos;
import appname.model.rulebasedsystem.facts.FactsHandler;

public class RuleEndMoveAI extends Rule {

    @Override
    public boolean conditionRule(FactsHandler factsHandler) {


        return true;

    }

    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece opponentPiece = board.getBoard()[x][y];
                if (opponentPiece != null && (opponentPiece.getOwner() == 0 || opponentPiece.getOwner() == 2)) {
                    for (int dir = 0; dir < 4; dir++) {
                        int adjX = x + dx[dir];
                        int adjY = y + dy[dir];


                        if (board.isInBounds(adjX, adjY)) {
                            Piece adjPiece = board.getBoard()[adjX][adjY];

                            if (adjPiece != null && (adjPiece.getOwner() == 1 || adjPiece.getOwner() == 3)) {
                                int oppX = x - dx[dir];
                                int oppY = y - dy[dir];

                                if (board.isInBounds(oppX, oppY) && board.getBoard()[oppX][oppY] == null) {
                                    for (int i = 0; i < 8; i++) {
                                        for (int j = 0; j < 8; j++) {
                                            Piece aiPiece = board.getBoard()[i][j];
                                            if (aiPiece != null && aiPiece.getOwner() == 1) {
                                                if (board.isPathClear(i, j, oppX, oppY)) {
                                                    int capturedX = x;
                                                    int capturedY = y;

                                                    board.movePiece(new Pos(i, j), new Pos(oppX, oppY));
                                                    board.isAnyPieceSurrounded(board.getBoard());
                                                    board.removePiece(capturedX, capturedY);


                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }
}
