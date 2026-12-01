package app;

import config.gameConfig;
import model.paddle;
import view.GameView;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class APP {
    private static boolean arrowLeft = false;
    private static boolean arrowRight = false;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            paddle paddle = new paddle();
            GameView canvas = new GameView(paddle);

            JFrame frame = new JFrame("Breakout - Phase 01");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(canvas);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            canvas.setFocusable(true);
            canvas.requestFocusInWindow();
            canvas.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        arrowLeft = true;
                    } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        arrowRight = true;
                    }
                }

                @Override
                public void keyReleased(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        arrowLeft = false;
                    } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        arrowRight = false;
                    }
                }
            });

            Timer timer = new Timer(gameConfig.TICK_DELAY_MS, e -> {
                if (arrowLeft) {
                    paddle.moveLeft();
                }
                if (arrowRight) {
                    paddle.moveRight();
                }
                canvas.repaint();
            });
            timer.start();
        });
    }

}
