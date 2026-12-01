package model;

import config.gameConfig;

public class paddle {
    private double x;
    private final int y;
    private final int width;
    private final int height;
    private final double speed;

    public paddle() {
        this.width = gameConfig.PADDLE_WIDTH;
        this.height = gameConfig.PADDLE_HEIGHT;
        this.y = gameConfig.PADDLE_Y;
        this.speed = gameConfig.PADDLE_SPEED;
        resetPosition();
    }

    public void resetPosition() {
        this.x = (gameConfig.WIDTH - this.width) / 2.0;
    }

    public void moveLeft() {
        this.x = Math.max(gameConfig.PADDLE_MIN_X, this.x - this.speed);
    }
    public void moveRight() {
        this.x = Math.min(gameConfig.PADDLE_MAX_X, this.x + this.speed);
    }

    public double getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
    }
    public double getCenterX() {
        return x + width / 2.0;
    }

}
