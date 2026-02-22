package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {

    private Player player;
    private int score = 0;
    private GameView view;

    public GameWorld() {

        // ground
        StaticBody ground = new StaticBody(this, new BoxShape(20, 0.5f));
        ground.setPosition(new Vec2(0, -11));

        // walls
        StaticBody leftWall = new StaticBody(this, new BoxShape(0.5f, 10));
        leftWall.setPosition(new Vec2(-20, 0));
        StaticBody rightWall = new StaticBody(this, new BoxShape(0.5f, 10));
        rightWall.setPosition(new Vec2(20, 0));

        // platform
        StaticBody platform = new StaticBody(this, new BoxShape(1, 0.5f));
        platform.setPosition(new Vec2(0, -3));
        platform.addImage(new BodyImage("data/plank.png", 1f));

        // player
        player = new Player(this);

        // first star
        Star star = new Star(this);
        star.setPosition(new Vec2(5, -5));
        star.addCollisionListener(new StarPickup(this));

        // spawn
        addStepListener(new Spawn(this));
    }

    public void addScore() {
        score++;
    }

    public int getScore() {
        return score;
    }

    public Player getPlayer() {
        return player;
    }

    public void setView(GameView view) {
        this.view = view;
    }

    public GameView getView() {
        return view;
    }
}