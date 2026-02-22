package game;

import city.cs.engine.*;

public class StarPickup implements CollisionListener {

    private GameWorld world;

    public StarPickup(GameWorld w) {
        world = w;
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player) {
            e.getReportingBody().destroy();
            world.addScore();
            world.getView().repaint();
        }
    }
}