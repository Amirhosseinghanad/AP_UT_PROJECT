package model;

public class Brick {
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final int point;
    private boolean broken;

    public Brick(int x, int y, int width, int height, int point) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.point = point;
        this.broken = false;
    }

    public void breakBrick() {
        this.broken = true;
    }

    public boolean isBroken() {
        return broken;
    }

    public int getX() {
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

    public int getPoint() {
        return point;
    }
}