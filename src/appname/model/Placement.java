package appname.model;

/**
 * <h3>Represents a move or placement in the game, tracking the start and end positions.</h3>
 */
public class Placement {
    private Pos startPos;
    private Pos endPos;

    public Placement(Pos startPos, Pos endPos) {
        this.startPos = startPos;
        this.endPos = endPos;
    }

    /**
     * <h3>Gets the starting position.</h3>
     * @return The start position.
     */
    public Pos getStartPos() {
        return startPos;
    }

    /**
     * <h3>Gets the ending position.</h3>
     * @return The end position.
     */
    public Pos getEndPos() {
        return endPos;
    }
}
