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
    public void reset(pad p) {
        this.launched = false;
        this.xSpeed = 0;
        this.ySpeed = 0;
        if (p != null) {
            this.xPos = p.getCenterX() - size / 2;
            this.yPos = p.getY() - size - 1;
        } else {
            this.xPos = gameConfig.WIDTH / 2 - size / 2;
            this.yPos = gameConfig.PADDLE_Y - size - 1;
        }
    }
    public void launch() {
        if (!launched) {
            this.launched = true;
            double teta = Math.toRadians(30);
            this.xSpeed = gameConfig.BALL_SPEED * Math.sin(teta);
            this.ySpeed = -gameConfig.BALL_SPEED * Math.cos(teta);
        }
    }
    public void update(pad p) {
        if (!launched) {
            if (p != null) {
                this.xPos = p.getCenterX() - size / 2;
                this.yPos = p.getY() - size - 1;
            }
            return;
        }
        xPos += xSpeed;
        yPos += ySpeed;

        if (xPos < 0) {
            double overlapX = -xPos;
            xPos += overlapX;
            reverseX();
        } else if (xPos + size > gameConfig.WIDTH) {
            double overlapX = (xPos + size) - gameConfig.WIDTH;
            xPos -= overlapX;
            reverseX();
        }
        if (yPos < 0) {
            double overlapY = -yPos;
            yPos += overlapY;
            reverseY();
        }

        if (p != null && ySpeed > 0) {
            double ballLeft = xPos;
            double ballRight = xPos + size;
            double ballTop = yPos;
            double ballBottom = yPos + size;

            double padLeft = p.getX();
            double padRight = p.getX() + p.getWidth();
            double padTop = p.getY();
            double padBottom = p.getY() + p.getHeight();

            boolean actionInPad = ballRight >= padLeft && ballLeft <= padRight
                    && ballBottom >= padTop && ballTop <= padBottom;

            if (actionInPad) {
                yPos = padTop - size;
                double centerOfpad = padLeft+   + p.getWidth() / 2;
                double centerOfBall = xPos + gameConfig.BALL_RADIUS;
                double faseleX = centerOfBall - centerOfpad;
                double hafWidth = p.getWidth() / 2;
                double nesbat = Math.max(-1, Math.min(1, faseleX / hafWidth));

                double darage = nesbat * Math.toRadians(gameConfig.MAX_PADDLE_BOUNCE_ANGLE_DEG);
                double speed = Math.hypot(xSpeed, ySpeed);

                xSpeed = speed * Math.sin(darage);
                ySpeed = -Math.abs(speed * Math.cos(darage));
            }
        }
    }
    // بررسی برخورد توپ با آجر ها
    public int breackBrick(Brick brick) {

        if (brick == null || brick.isBroken()) {
            return 0;
        }

        double ballLeft = xPos;
        double ballRight = xPos + size;
        double ballTop = yPos;
        double ballBottom = yPos + size;
        double brickLeft = brick.getX();
        double brickRight = brick.getX() + brick.getWidth();
        double brickTop = brick.getY();
        double brickBottom = brick.getY() + brick.getHeight();
        boolean action = ballRight > brickLeft && ballLeft < brickRight
                && ballBottom > brickTop && ballTop < brickBottom;

        if (!action) {
            return 0;
        }

        double leftAction = ballRight - brickLeft;
        double rightAction = brickRight - ballLeft;
        double X = (leftAction < rightAction) ? leftAction : rightAction;

        double topAction = ballBottom - brickTop;
        double bottomAction = brickBottom - ballTop;
        double Y = (topAction < bottomAction) ? topAction : bottomAction;

        if (X < Y) {
            if (ballRight - brickLeft < brickRight - ballLeft) {
                xPos -= X;
            } else {
                xPos += X;
            }
            reverseX();
        } else {
            if (ballBottom - brickTop < brickBottom - ballTop) {
                yPos -= Y;
            } else {
                yPos += Y;
            }
            reverseY();
        }

        brick.breakBrick();
        return gameConfig.BRICK_SCORE;
    }

    public boolean isOutOfBorad() {
        return (yPos + size) > gameConfig.BALL_FALL_Y;
    }
    public void reverseX() {
        this.xSpeed = -this.xSpeed;
    }
    public void reverseY() {
        this.ySpeed = -this.ySpeed;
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
    public double getRadius() {
        return gameConfig.BALL_RADIUS;
    }
    public int getSize() {
        return size;
    }
    public double getXSpeed() {
        return xSpeed;
    }
    public double getYSpeed() {
        return ySpeed;
    }
    public void setXSpeed(double vx) {
        this.xSpeed = vx;
    }
    public void setYSpeed(double vy) {
        this.ySpeed = vy;
    }
}