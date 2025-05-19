package appname.model.rulebasedsystem.rules;

import appname.model.*;
import appname.model.rulebasedsystem.facts.FactValues;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.Random;

/**
 * <h3>RuleCapturePieceAI &ndash; perform an <em>immediate</em> custodian
 * capture.</h3>
 *
 * <h4>
 *     Traverses the board looking for any player pawn that can be sandwiched
 *     between two AI pawns after a single legal slide.
 *     When found:
 *     <ol>
 *       <li>Slides an AI pawn onto the landing square.</li>
 *       <li>Removes the captured pawn.</li>
 *       <li>Marks further surrounded pieces via
 *           {@link Board#isAnyPieceSurrounded(Piece[][])}.</li>
 *     </ol>
 *     If no capture is possible the rule falls back to
 *     {@link RuleRandomMove}.
 * </h4>
 */
public class RuleCapturePieceAI extends Rule {

    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {

        final int[] dx = { 0,  1, 0, -1};
        final int[] dy = {-1,  0, 1,  0};

        int len = board.getBoardLength();
        int hei = board.getBoardHeight();

        for (int x = 0; x < len; x++) {
            for (int y = 0; y < hei; y++) {

                Piece enemy = board.getPiece(x, y);
                if (enemy == null || enemy.getOwner() != 0) continue;

                for (int dir = 0; dir < 4; dir++) {
                    int adjX = x + dx[dir];
                    int adjY = y + dy[dir];
                    if (!board.isInBounds(adjX, adjY)) continue;

                    Piece friend = board.getPiece(adjX, adjY);
                    if (friend == null || friend.getOwner() != 1) continue;

                    int tgtX = x - dx[dir];
                    int tgtY = y - dy[dir];
                    if (!board.isInBounds(tgtX, tgtY)) continue;
                    if (board.getPiece(tgtX, tgtY) != null) continue;

                    // slide any AI pawn that has clear path to (tgtX,tgtY)
                    for (int i = 0; i < len; i++) {
                        for (int j = 0; j < hei; j++) {
                            Piece mover = board.getPiece(i, j);
                            if (mover == null || mover.getOwner() != 1) continue;

                            if (board.isPathClear(i, j, tgtX, tgtY)) {
                                board.movePiece(new Pos(i, j), new Pos(tgtX, tgtY));
                                board.removePiece(x, y);
                                board.isAnyPieceSurrounded(board.getBoard());
                                return true;
                            }
                        }
                    }
                }
            }
        }
        // nothing found – fallback
        return new RuleRandomMove().actionRule(factsHandler, board);
    }

    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return factsHandler.getFacts().contains(FactValues.CAPTUREPIECEAI);
    }


}
