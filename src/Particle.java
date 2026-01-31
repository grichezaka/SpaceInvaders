import java.awt.*;
import java.util.Random;

public class Particle {

    private double x, y;
    private double vx, vy;
    private int life;
    private Color color;

    private static final Random rand = new Random();

    public Particle(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;

        vx = rand.nextDouble() * 4 - 2;
        vy = rand.nextDouble() * 4 - 2;

        life = 20 + rand.nextInt(10);
    }

    public boolean update() {
        x += vx;
        y += vy;
        life--;
        return life <= 0;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval((int) x, (int) y, 3, 3);
    }
}