import java.awt.*;

public class EnemyBullet {

    private int x, y;
    private int speed = 4;

    public EnemyBullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        y += speed;
    }

    public boolean isOffScreen() {
        return y > 600;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 4, 10);
    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, 4, 10);
    }
}