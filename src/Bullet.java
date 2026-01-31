import java.awt.*;

public class Bullet {

    private int x, y;
    private int speed = 7;

    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        y -= speed;
    }

    public boolean isOffScreen() {
        return y < 0;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 4, 12);
    }

    public void draw(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(x, y, 4, 12);
    }
}