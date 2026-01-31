import java.awt.*;

public class Player {

    private int x, y;
    private int speed = 5;
    private int lives = 3;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update(boolean left, boolean right) {
        if (left) x -= speed;
        if (right) x += speed;

        if (x < 20) x = 20;
        if (x > 730) x = 730;
    }

    public Bullet shoot() {
        return new Bullet(x + 25, y);
    }

    public void loseLife() {
        lives--;
    }

    public int getLives() {
        return lives;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 50, 26);
    }

    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y + 10, 50, 10);
        g.fillRect(x + 22, y, 6, 10);
        g.fillRect(x + 6, y + 20, 10, 6);
        g.fillRect(x + 34, y + 20, 10, 6);
    }
}