package view;

import config.gameConfig;
import model.paddle;
import model.ball;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;


public class GameView extends JPanel {
    private paddle PADDLE;
    private ball ball;

    public GameView(paddle PADDLE) {
        this.PADDLE = PADDLE;
        setPreferredSize(new Dimension(gameConfig.WIDTH,gameConfig.HEIGHT));
        setBackground(new Color(38,52,102));
        setDoubleBuffered(true);
    }
    public void setPaddle(paddle PADDLE) {
        this.PADDLE = PADDLE;
    }
    public void setBall(ball ball) {
        this.ball = ball;
    }
    protected void paintComponent(Graphics paddleView){
    super.paintComponent(paddleView);
    if (PADDLE != null){
        paddleView.setColor(new Color(171,192,255));
        paddleView.fillRect((int) Math.round(PADDLE.getX()),PADDLE.getY(),PADDLE.getWidth(),PADDLE.getHeight());
    }
    if (ball != null) {
            paddleView.setColor(Color.YELLOW);
            paddleView.fillOval(
                    (int) Math.round(ball.getX()),
                    (int) Math.round(ball.getY()),
                    ball.getSize(),
                    ball.getSize()
            );
        }
    }
}
