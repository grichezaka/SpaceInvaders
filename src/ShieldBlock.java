import java.awt.*;

public class ShieldBlock {

    private int x, y;
    private final int size = 8;
    private boolean destroyed = false;

    public ShieldBlock(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public void destroy() {
        destroyed = true;
    }

    public void draw(Graphics g) {
        if (destroyed) return;

        g.setColor(new Color(0, 200, 0));
        g.fillRect(x, y, size, size);
    }
}
