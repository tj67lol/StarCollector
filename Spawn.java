package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Random;

public class Spawn implements StepListener {

    private GameWorld world;
    private int counter = 0;
    private Random rand = new Random();

    public Spawn(GameWorld world) {
        this.world = world;
    }

    @Override
    public void preStep(StepEvent e) {}

    @Override
    public void postStep(StepEvent e) {

        counter++;

        // spawn every 2 seconds (120 steps)
        if (counter >= 120) {
            counter = 0;

            Star star = new Star(world);

            float x = rand.nextFloat() * 16 - 8;  // random -8 to +8
            float y = rand.nextFloat() * 6 - 2;   // random -2 to +4

            star.setPosition(new Vec2(x, y));
            star.addCollisionListener(new StarPickup(world));
        }
    }
}