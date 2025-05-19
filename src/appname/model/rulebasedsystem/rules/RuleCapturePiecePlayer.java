package appname.model.rulebasedsystem.rules;

import appname.model.*;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <h3>RuleCapturePiecePlayer &ndash; escape from imminent capture.</h3>
 *
 * <h4>
 *     Detects AI pawns flanked on one side by a player pawn with an empty
 *     square on the opposite side (classic capture pattern).
 *     Attempts to move that AI pawn to a safe square where it will no longer
 *     be flanked.
 * </h4>
 */
public class RuleCapturePiecePlayer extends Rule {

    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {

        int len = board.getBoardLength();
        int hei = board.getBoardHeight();
        List<Move> safe = new ArrayList<>();

        for (int x = 0; x < len; x++) {
            for (int y = 0; y < hei; y++) {
                Piece ai = board.getPiece(x, y);
                if (ai == null || ai.getOwner() != 1) continue;
                if (!inDanger(board, x, y)) continue;

                // explore all empty squares
                for (int tx = 0; tx < len; tx++) {
                    for (int ty = 0; ty < hei; ty++) {
                        if (board.getPiece(tx, ty) != null) continue;
                        if (!board.isPathClear(x, y, tx, ty)) continue;
                        if (stillInDanger(board, x, y, tx, ty)) continue;

                        safe.add(new Move(
                                new Placement(new Pos(x, y), new Pos(tx, ty)), 0));
                    }
                }
            }
        }
        if (safe.isEmpty()) return false;

        Move m = safe.get(new Random().nextInt(safe.size()));
        board.movePiece(m.getStartPos(), m.getEndPos());
        board.isAnyPieceSurrounded(board.getBoard());
        return true;
    }

    // helpers
    private boolean stillInDanger(Board b, int sx, int sy, int tx, int ty) {
        Piece[][] backup = b.copyBoard();
        b.movePiece(new Pos(sx, sy), new Pos(tx, ty));
        boolean danger = inDanger(b, tx, ty);
        b.setBoard(backup);
        return danger;
    }
    private boolean inDanger(Board b, int x, int y) {
        final int[] dx={0,1,0,-1}, dy={-1,0,1,0};
        for (int d=0; d<4; d++) {
            int nx=x+dx[d], ny=y+dy[d],
                    bx=x-dx[d], by=y-dy[d];
            if(!b.isInBounds(nx,ny)||!b.isInBounds(bx,by)) continue;
            Piece player=b.getPiece(nx,ny);
            if(player!=null&&player.getOwner()==0&&b.getPiece(bx,by)==null) return true;
        }
        return false;
    }
    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return factsHandler.getFacts().contains(FactValues.CAPTUREPIECEPLAYER);
    }
}
