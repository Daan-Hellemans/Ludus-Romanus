package appname.model;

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


    public Pos getStartPos() {
        return new Pos(startX, startY);
    }
    public Pos getEndPos() {
        return new Pos(endX, endY);
    }

    public int getStartX() {return startX;}
    public int getStartY() {return startY;}
    public int getEndX() {return endX;}
    public int getEndY() {return endY;}
    public int getDuration() {return duration;}
    public Placement getPlacement() {return placement;}

}
