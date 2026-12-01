package model;
import config.gameConfig;

public class ball {
    private double xPos;
    private double yPos;
    private final int size;
    private double xSpeed;
    private double ySpeed;
    private boolean launched;

    public ball() {
        this.size = gameConfig.BALL;
        reset(null);
    }
    public void reset(paddle p) {
        this.launched = false;
        this.xSpeed = 0;
        this.ySpeed = 0;
        if (p != null) {
            this.xPos = p.getCenterX() - size / 2.0;
            this.yPos = p.getY() - size - 2;
        } else {
            this.xPos = gameConfig.WIDTH / 2.0 - size / 2.0;
            this.yPos = gameConfig.HEIGHT - 80;
        }
    }
    public void launch() {
        if (!launched) {
            this.launched = true;
            this.xSpeed = 4.0;
            this.ySpeed = -5.0;
        }
    }
    public void update(paddle p) {
        if (!launched) {
            if (p != null) {
                this.xPos = p.getCenterX() - size / 2.0;
                this.yPos = p.getY() - size - 2;
            }
            return;
        }

        xPos += xSpeed;
        yPos += ySpeed;
        if (xPos <= 0) {
            xPos = 0;
            xSpeed = -xSpeed;
        } else if (xPos + size >= gameConfig.WIDTH) {
            xPos = gameConfig.WIDTH - size;
            xSpeed = -xSpeed;
        }
        if (yPos <= 0) {
            yPos = 0;
            ySpeed = -ySpeed;
        }
        if (yPos > gameConfig.HEIGHT) {
            reset(p);
        }
    }
    public boolean isLaunched() {
        return launched;
    }
    public double getX() {
        return xPos;
    }
    public double getY() {
        return yPos;
    }
    public int getSize() {
        return size;
    }
}
