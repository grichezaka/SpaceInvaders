import java.awt.*;
import java.util.Random;

public class Star {

    private int x, y, size, speed;
    private Color color;
    private static final Random rand = new Random();

    public Star(int w, int h, int depth) {
        x = rand.nextInt(w);
        y = rand.nextInt(h);

        if (depth == 1) {
            size = 1; speed = 1; color = new Color(120,120,120);
        } else if (depth == 2) {
            size = 2; speed = 2; color = new Color(180,180,180);
        } else {
            size = 3; speed = 3; color = Color.WHITE;
        }
    }

    public void update(int h, int w) {
        y += speed;
        if (y > h) {
            y = 0;
            x = rand.nextInt(w);
        }
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, size, size);
    }
}