package appname.model;

public class Piece {
    private int posX;
    private int posY;
    private int owner;
    private int testVar;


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
}
