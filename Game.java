package game;

import city.cs.engine.*;
import javax.swing.*;

public class Game {

    public Game() {
        GameWorld world = new GameWorld();
        GameView view = new GameView(world, 800, 600);
        world.setView(view);

        Player player = world.getPlayer();
        view.addKeyListener(new Controller(player));

        JFrame frame = new JFrame("Star Collector");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        view.requestFocus();
        world.start();
    }

    public static void main(String[] args) {
        new Game();
    }
}