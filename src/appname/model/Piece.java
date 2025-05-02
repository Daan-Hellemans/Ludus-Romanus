package appname.model;

/**
 * <h3>Represents a game piece on the board, tracking its position and owner.</h3>
 */
public class Piece {
    private int posX;
    private int posY;
    private int owner;
    private boolean isFriendly = false;


    public Piece(int posX, int posY, int owner) {
        this.posX = posX;
        this.posY = posY;
        this.owner = owner;
    }

    /**
     * <h3>Updates the piece's position.</h3>
     * @param pos The new position
     */
    public void update(Pos pos) {
        this.posX = pos.getPosX();
        this.posY = pos.getPosY();
    }

    /**
     * <h3>Checks if the piece is a dux.</h3>
     * @return true if the piece is a dux, false otherwise.
     */
    public boolean isDux() {
        return owner == 2 || owner == 3;
    }

    /**
     * <h3>Gets the owner of the piece.</h3>
     * @return Owner ID.
     */
    public int getOwner() {
        return owner;
    }

    /**
     * <h3>Determines if another piece is friendly.</h3>
     * @param other The other piece to check against
     * @return true if the pieces are friendly, false otherwise.
     */
    public boolean isFriendly(Piece other) {
        if (other == null) return false;
        if ((this.owner == 0 || this.owner == 2) && (other.owner == 0 || other.owner == 2)) {
            return true;
        }
        if ((this.owner == 1 || this.owner == 3) && (other.owner == 1 || other.owner == 3)) {
            return true;
        }
        return false;
    }
}
