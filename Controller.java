package game;

import city.cs.engine.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Controller extends KeyAdapter {

    private Player player;

    public Controller(Player p) {
        player = p;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_LEFT) {
            player.startWalking(-5);
        }
        if (code == KeyEvent.VK_RIGHT) {
            player.startWalking(5);
        }
        if (code == KeyEvent.VK_UP) {
            player.jump(8);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_RIGHT) {
            player.stopWalking();
        }
    }
}