package controller;

import config.gameConfig;
import model.Brick;
import model.GameState;
import model.ball;
import model.pad;
import storage.FileScoreStorage;
import storage.HighScoreStorage;
import storage.InMemoryScoreStorage;
import view.GameView;

import javax.swing.Timer;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class GameController extends KeyAdapter {
    private final pad pad;
    private final ball ball;
    private final GameView view;
    private final Timer timer;

//    private HighScoreStorage scoreStorage = new InMemoryScoreStorage();
    private HighScoreStorage scoreStorage = new FileScoreStorage();
    private boolean dataFile = true;
    private List<Brick> bricks = new ArrayList<>();

    private boolean arrowLeft = false;
    private boolean arrowRight = false;
    private int score = 0;
    private int lives = gameConfig.LIVES;
    private GameState state = GameState.READY;

    public GameController(pad paddle, ball ball, GameView view) {
        this.pad = paddle;
        this.ball = ball;
        this.view = view;
        this.bricks = createBricks();

        this.view.setPaddle(this.pad);
        this.view.setBall(this.ball);
        this.view.setBricks(this.bricks);
        changeDataView();

        this.timer = new Timer(gameConfig.TICK_DELAY_MS, e -> updateTick());
    }

    public void start() {
        view.addKeyListener(this);
        view.setFocusable(true);
        view.requestFocusInWindow();
        timer.start();
    }

    private String getStorageModeLabel() {
        return dataFile ? "FILE" : "MEMORY";
    }

    private List<Brick> createBricks() {
        List<Brick> list = new ArrayList<>();
        for (int i = 0; i < gameConfig.BRICK_ROWS; i++) {
            for (int j = 0; j < gameConfig.BRICK_COLS; j++) {
                int x = gameConfig.BRICK_START_X + j * gameConfig.BRICK_STEP_X;
                int y = gameConfig.BRICK_TOP_MARGIN + i * gameConfig.BRICK_STEP_Y;
                list.add(new Brick(x, y, gameConfig.BRICK_WIDTH, gameConfig.BRICK_HEIGHT, gameConfig.BRICK_SCORE));
            }
        }
        return list;
    }

    private boolean AllBricksBroke(List<Brick> brickList) {
        for (Brick brick : brickList) {
            if (!brick.isBroken()) {
                return false;
            }
        }
        return true;
    }

    private void resetGame() {
        score = 0;
        lives = gameConfig.LIVES;
        state = GameState.READY;
        arrowLeft = false;
        arrowRight = false;

        pad.resetPosition();
        ball.reset(pad);
        bricks = createBricks();
        view.setBricks(bricks);
        changeDataView();
        view.repaint();
    }

    // بررسی وضعیت و پایان بازی
    private void updateTick() {
        if (state == GameState.READY) {
            movePad();
            ball.update(pad);
            changeDataView();
        } else if (state == GameState.RUNNING) {
            movePad();
            ball.update(pad);
            for (Brick brick : bricks) {
                int scoreGet = ball.breackBrick(brick);
                if (scoreGet > 0) {
                    score += scoreGet;
                    scoreStorage.saveHighScore(score);
                    break;
                }
            }
            if (AllBricksBroke(bricks)) {
                scoreStorage.saveHighScore(score);
                ball.reset(pad);
                state = GameState.VICTORY;
            } else if (ball.isOutOfBorad()) {
                lives--;
                if (lives <= 0) {
                    lives = 0;
                    scoreStorage.saveHighScore(score);
                    ball.reset(pad);
                    state = GameState.GAME_OVER;
                } else {
                    ball.reset(pad);
                    state = GameState.READY;
                }
            }

            changeDataView();
        }

        view.repaint();
    }
    private void movePad() {
        if (arrowLeft) {
            pad.moveLeft();
        }
        if (arrowRight) {
            pad.moveRight();
        }
    }

    private void changeDataView() {
        view.changeGameStatus(score, lives, scoreStorage.loadHighScore(), state);
    }

    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            arrowLeft = true;
        } else if (code == KeyEvent.VK_RIGHT) {
            arrowRight = true;
        } else if (code == KeyEvent.VK_SPACE) {
            if (state == GameState.READY) {
                ball.launch();
                state = GameState.RUNNING;
                changeDataView();
            }
        } else if (code == KeyEvent.VK_P) {
            if (state == GameState.RUNNING) {
                state = GameState.PAUSED;
                changeDataView();
                view.repaint();
            } else if (state == GameState.PAUSED) {
                state = GameState.RUNNING;
                changeDataView();
            }
        } else if (code == KeyEvent.VK_R) {
            resetGame();
        } else if (code == KeyEvent.VK_M) {
            dataFile = !dataFile;
            scoreStorage = dataFile ? new FileScoreStorage() : new InMemoryScoreStorage();
            if (dataFile && score > 0) {
                scoreStorage.saveHighScore(score);
            }
            changeDataView();
            view.repaint();
        }
    }
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            arrowLeft = false;
        } else if (code == KeyEvent.VK_RIGHT) {
            arrowRight = false;
        }
    }
}