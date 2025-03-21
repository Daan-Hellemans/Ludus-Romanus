package appname.model;

public class Move {
    private int startX;
    private int startY;
    private int endX;
    private int endY;
    private int duration;
    private Placement placement;



    public Move(Placement placement, int duration) {

        if (placement == null || placement.getStartPos() == null || placement.getEndPos() == null) {
            throw new IllegalArgumentException("Invalid place for move");
        }
        this.startX = placement.getStartPos().getPosX();
        this.startY = placement.getStartPos().getPosY();
        this.endX = placement.getEndPos().getPosX();
        this.endY = placement.getEndPos().getPosY();
        this.duration = duration;
        this.placement = placement;
    }




    public int getStartX() { return startX; }
    public int getStartY() { return startY; }
    public int getEndX() { return endX; }
    public int getEndY() { return endY; }
    public int getDuration() { return duration; }
    public Placement getPlacement() { return placement; }
}
