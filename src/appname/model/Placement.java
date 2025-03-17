package appname.model;

import javax.swing.text.Position;

public class Placement {
    private Piece piece;
    private Pos startPos;
    private Pos endPos;

    public Placement(Pos startPos, Pos endPos) {
        // this.piece = piece;
        this.startPos = startPos;
        this.endPos = endPos;
    }

    public Piece getPiece() {
        return piece;
    }

    public Pos getStartPos() {
        return startPos;
    }

    public Pos getEndPos() {
        return endPos;
    }
}
