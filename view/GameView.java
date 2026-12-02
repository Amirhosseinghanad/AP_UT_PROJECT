package view;

import config.gameConfig;
import model.Brick;
import model.GameState;
import model.ball;
import model.pad;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;

public class GameView extends JPanel {
    private pad PAD;
    private ball ball;
    private int lives = gameConfig.LIVES;
    private GameState state = GameState.READY;
    private List<Brick> bricks;
    private int score = 0;
    private int highScore = 0;

    // ساخت برد بازی
    public GameView(pad PAD) {
        this.PAD = PAD;
        setPreferredSize(new Dimension(gameConfig.WIDTH, gameConfig.HEIGHT));
        setBackground(new Color(38, 52, 102));
        setDoubleBuffered(true);
    }
    // تغییر وضعیت بازی براساس تغییرات که پلیر رقم میزنه
    public void changeGameStatus(int score, int lives, int highScore, GameState state) {
        this.score = score;
        this.lives = lives;
        this.highScore = highScore;
        this.state = state;
    }

    private String storageMode = "MEMORY";

    public void setStorageMode(String storageMode) {
        this.storageMode = storageMode;
    }

    public void setPaddle(pad PAD) {
        this.PAD = PAD;
    }
    public void setBall(ball ball) {
        this.ball = ball;
    }
    public void setBricks(List<Brick> bricks) {
        this.bricks = bricks;
    }


    protected void paintComponent(Graphics paddleView) {
        super.paintComponent(paddleView);
        // ساخت آجر های بازی
        if (bricks != null) {
            for (Brick brick : bricks) {
                if (!brick.isBroken()) {
                    paddleView.setColor(new Color(255, 84, 229));
                    paddleView.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
                }
            }
        }
        // ساخت صفحه متحرکت یا همان پد
        if (PAD != null) {
            paddleView.setColor(new Color(171, 192, 255));
            paddleView.fillRect((int) Math.round(PAD.getX()), PAD.getY(), PAD.getWidth(), PAD.getHeight());
        }
        // ساخت و نمایش توپ در بورد گیم
        if (ball != null) {
            paddleView.setColor(Color.YELLOW);
            paddleView.fillOval ((int) ball.getX(),(int) ball.getY(), ball.getSize(),ball.getSize());
        }

        paddleView.setColor(Color.WHITE);
        paddleView.drawString("Score: " + score + "   Lives: " + lives + "   High Score: " + highScore, 22, 22);

        // نمایش وضعیت بازی:
        if (state == GameState.GAME_OVER) {
            paddleView.drawString("GAME OVER - Press R to Reset", gameConfig.WIDTH / 2 - 95, gameConfig.HEIGHT / 2);
        } else if (state == GameState.VICTORY) {
            paddleView.drawString("VICTORY - Press R to Reset", gameConfig.WIDTH / 2 - 85, gameConfig.HEIGHT / 2);
        } else if (state == GameState.PAUSED) {
            paddleView.drawString("PAUSED - Press P to Resume", gameConfig.WIDTH / 2 - 85, gameConfig.HEIGHT / 2);
        }
    }
}