package app;

import controller.GameController;
import model.ball;
import model.pad;
import view.GameView;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class APP {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            pad paddle = new pad();
            ball ball = new ball();
            GameView gameView = new GameView(paddle);

            JFrame frame = new JFrame("UT-PROJECT");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(gameView);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            GameController controller = new GameController(paddle, ball, gameView);
            controller.start();
        });
    }
}