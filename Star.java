package game;

import city.cs.engine.*;

public class Star extends DynamicBody {

    private static final Shape shape = new CircleShape(0.5f);
    private static final BodyImage image = new BodyImage("data/star.png", 1.5f);

    public Star(World world) {
        super(world, shape);
        addImage(image);
    }
}