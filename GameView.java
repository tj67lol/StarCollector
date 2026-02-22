package game;

import city.cs.engine.*;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class GameView extends UserView {

    private Image background;

    public GameView(World world, int width, int height) {
        super(world, width, height);

        background = new ImageIcon("data/background.png").getImage();
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        g.setColor(Color.BLACK);
        g.drawString("Score: " + ((GameWorld)getWorld()).getScore(), 20, 30);
    }
}
