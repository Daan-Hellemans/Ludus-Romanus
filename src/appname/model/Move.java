package appname.model;

/**
 * <h3>Represents a move made in the game, including start and end positions,the move duration, and the associated Placement object.</h3>
 */
public class Move {
    private int startX;
    private int startY;
    private int endX;
    private int endY;
    private int duration;
    private Placement placement;

    public Move(Placement placement, int duration) {
        Pos start = placement.getStartPos();
        Pos end = placement.getEndPos();

        if (start != null) {
            this.startX = start.getPosX();
            this.startY = start.getPosY();
        } else {
            this.startX = -1;
            this.startY = -1;

        }

        if (end != null) {
            this.endX = end.getPosX();
            this.endY = end.getPosY();
        } else {
            this.endX = -1;
            this.endY = -1;

        }
    }

    /**
     * <h3>Gets the starting position as a Pos object.</h3>
     * @return The start position.
     */
    public Pos getStartPos() {
        return new Pos(startX, startY);
    }

    /**
     * <h3>Gets the ending position as a Pos object.</h3>
     * @return The end position.
     */
    public Pos getEndPos() {
        return new Pos(endX, endY);
    }

    /**
     * <h3>Gets the duration of the move.</h3>
     * @return Duration of the move.
     */
    public int getDuration() {return duration;}

}
