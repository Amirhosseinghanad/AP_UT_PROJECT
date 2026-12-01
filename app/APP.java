package app;

import config.gameConfig;
import model.paddle;
import model.ball;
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
            ball ball = new ball();
            GameView gameBorde = new GameView(paddle);
            gameBorde.setBall(ball);

            JFrame frame = new JFrame("UT-PROJECT");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(gameBorde);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            gameBorde.setFocusable(true);
            gameBorde.requestFocusInWindow();
            gameBorde.addKeyListener(new KeyAdapter() {

                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        arrowLeft = true;
                    } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        arrowRight = true;
                    }else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                        ball.launch();
                    }
                }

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
                ball.update(paddle);
                gameBorde.repaint();
            });
            timer.start();
        });
    }

}
