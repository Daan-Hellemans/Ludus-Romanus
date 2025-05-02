package appname.model;

/**
 * <h3>Represents a position on the game board with X and Y coordinates.</h3>
 */
public class Pos {
    private int posX;
    private int posY;

    public Pos(int posX, int posY) {
        this.posX = posX;
        this.posY = posY;
    }

    /**
     * <h3>Gets the X-coordinate of this position.</h3>
     * @return The X-coordinate.
     */
    public int getPosX() {
        return posX;
    }

    /**
     * <h3>Gets the Y-coordinate of this position.</h3>
     * @return The Y-coordinate.
     */
    public int getPosY() {
        return posY;
    }
}
