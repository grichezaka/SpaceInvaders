import java.awt.*;

public class PowerUp {
    private int x, y;
    private int speed = 2;

    public PowerUp(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        y += speed;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 16, 16);
    }

    public void draw(Graphics g) {
        g.setColor(Color.MAGENTA);
        g.fillOval(x, y, 16, 16);
    }
}