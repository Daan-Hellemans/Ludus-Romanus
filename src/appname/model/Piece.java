package appname.model;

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
    public void update(Pos pos) {
        this.posX = pos.getPosX();
        this.posY = pos.getPosY();

    }


    /*
    0 - you +1
    1 - ai +1
    2 - your Dux
    3 - AI's Dux
     */
    public boolean isDux() {
        return owner == 2 || owner == 3;
    }


    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getOwner() {
        return owner;
    }

    public boolean isFriendly(Piece other) {
        if (other == null) return false;
        // Both are players normal piece or players Dux
        if ((this.owner == 0 || this.owner == 2) && (other.owner == 0 || other.owner == 2)) {
            return true;
        }
        // Both are AI's normal piece or AI's Dux
        if ((this.owner == 1 || this.owner == 3) && (other.owner == 1 || other.owner == 3)) {
            return true;
        }
        return false; // Else they are not friendly
    }
}
