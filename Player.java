package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Player extends Walker {

    private static final Shape shape = new BoxShape(0.8f, 1.5f);
    private static final BodyImage image = new BodyImage("data/player.png", 3f);

    public Player(World world) {
        super(world, shape);
        addImage(image);
        setPosition(new Vec2(0, -8));
    }
}