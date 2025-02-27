package appname.model;

public class Piece {
    private int posX;
    private int posY;


    public Piece(int posX, int posY) {
        this.posX = posX;
        this.posY = posY;
    }
    public void update(Pos pos) {
        this.posX = pos.getPosX();
        this.posY = pos.getPosY();

    }
}
