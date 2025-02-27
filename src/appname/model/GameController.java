package appname.model;


public class GameController {
    GameSession game;

    public GameController(GameSession game) {
        this.game = game;
    }

    public void makeMove(Placement place){
        game.makeMove(place);
    }

    public void play(){
        game.play();
    }
}
