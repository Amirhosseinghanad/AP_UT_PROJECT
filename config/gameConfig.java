package config;

public class gameConfig {
    // تنظیمات ابتدایی بازی برای صفحه بازیمون
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    public static final int FPS = 60;
    public static final int TICK_DELAY_MS = 1000 / FPS;
    public static final int HUD_HEIGHT = 35;
    // تنظیمات صفحه متحرکت بازی
    public static final int PADDLE_WIDTH = 100;
    public static final int PADDLE_HEIGHT = 15;
    public static final int PADDLE_Y = 545;
    public static final int PADDLE_MIN_X = 0;
    public static final int PADDLE_MAX_X = WIDTH - PADDLE_WIDTH;
    public static final double PADDLE_SPEED = 8.0;
    public static final double MAX_PADDLE_BOUNCE_ANGLE_DEG = 60.0;
    // تنظیمات توپ مورد نظر برای بازی
    public static final int BALL = 16;
    public static final double BALL_RADIUS = 8.0;
    public static final double BALL_SPEED = 6.0;
    public static final int BALL_FALL_Y = HEIGHT;
    // تنظیمات مربوط به آجر های بازی
    public static final int BRICK_ROWS = 5;
    public static final int BRICK_COLS = 8;
    public static final int BRICK_WIDTH = 85;
    public static final int BRICK_HEIGHT = 25;
    public static final int BRICK_GAP = 6;
    public static final int BRICK_TOP_MARGIN = 60;
    public static final int BRICK_STEP_X = BRICK_WIDTH + BRICK_GAP;
    public static final int BRICK_STEP_Y = BRICK_HEIGHT + BRICK_GAP;
    public static final int BRICK_GRID_TOTAL_WIDTH = BRICK_COLS * BRICK_WIDTH + (BRICK_COLS - 1) * BRICK_GAP;
    public static final int BRICK_START_X = (WIDTH - BRICK_GRID_TOTAL_WIDTH) / 2;
    public static final int BRICK_SCORE = 100;
    // جون یا شانس پلیر بازی
    public static final int LIVES = 3;

    // برای اینکه دوباره نتونیم هر جا برنامه کلاس رو بسازیم میزاریم
    private  gameConfig(){};
}
