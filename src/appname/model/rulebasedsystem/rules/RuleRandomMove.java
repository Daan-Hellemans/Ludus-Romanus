package appname.model.rulebasedsystem.rules;

import appname.model.Board;
import appname.model.Move;
import appname.model.Piece;
import appname.model.Pos;
import appname.model.rulebasedsystem.facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RuleRandomMove extends Rule{

    @Override
    public boolean conditionRule(FactsHandler factsHandler) {
        return true;

    }
    @Override
    public boolean actionRule(FactsHandler factsHandler, Board board) {
        Random random = new Random();

        List<Pos> validMoves = new ArrayList<>();
        List<Pos> aiPieces = new ArrayList<>();

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece aiPiece = board.getBoard()[x][y];

                if (aiPiece != null && aiPiece.getOwner() == 1) {
                    aiPieces.add(new Pos(x, y));
                }
            }
        }

        if (aiPieces.isEmpty()) {
            return false;
        }

        Pos selectedPiecePos = aiPieces.get(random.nextInt(aiPieces.size()));

        int pieceX = selectedPiecePos.getPosX();
        int pieceY = selectedPiecePos.getPosY();

        List<Pos> possibleMoves = new ArrayList<>();

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int dir = 0; dir < 4; dir++) {
            int newX = pieceX + dx[dir];
            int newY = pieceY + dy[dir];

            if (board.isInBounds(newX, newY) && board.getBoard()[newX][newY] == null) {
                possibleMoves.add(new Pos(newX, newY));
            }
        }

        if (possibleMoves.isEmpty()) {
            RuleRandomMove randomMoveRule = new RuleRandomMove();
            return randomMoveRule.actionRule(factsHandler, board);
        }

        Pos chosenMove = possibleMoves.get(random.nextInt(possibleMoves.size()));

        board.movePiece(new Pos(pieceX, pieceY), chosenMove);


        return true;
    }
}
