package model;

import config.gameConfig;

public class pad {
    private double x;
    private final int y;
    private final int width;
    private final int height;
    private final double speed;

    public pad() {
        this.width = gameConfig.PADDLE_WIDTH;
        this.height = gameConfig.PADDLE_HEIGHT;
        this.y = gameConfig.PADDLE_Y;
        this.speed = gameConfig.PADDLE_SPEED;
        resetPosition();
    }

    public void resetPosition() {
        this.x = (gameConfig.WIDTH - this.width) / 2;
    }

    public void moveLeft() {
        double nextX = this.x - this.speed;
        if (nextX < gameConfig.PADDLE_MIN_X) {
            this.x = gameConfig.PADDLE_MIN_X;
        } else {
            this.x = nextX;
        }
    }
    public void moveRight() {
        double nextX = this.x + this.speed;
        if (nextX > gameConfig.PADDLE_MAX_X) {
            this.x = gameConfig.PADDLE_MAX_X;
        } else {
            this.x = nextX;
        }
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
        return x + width / 2;
    }

}
