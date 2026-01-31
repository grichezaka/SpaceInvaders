import java.awt.*;

public class Enemy {

    private int x, y;
    private int life = 2;


    private int hitFlash = 0;

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update(int dir) {
        x += dir;

        if (hitFlash > 0) hitFlash--;
    }

    public void dropDown() {
        y += 8;
    }

    public void hit() {
        life--;
        hitFlash = 6;
    }

    public boolean isDead() {
        return life <= 0;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 40, 28);
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public void draw(Graphics g) {


        Color enemyColor;

        if (life == 2) {
            enemyColor = new Color(0, 220, 255); // normal
        } else {
            enemyColor = new Color(0, 120, 160); // plus sombre (touché)
        }


        if (hitFlash > 0) {
            g.setColor(Color.WHITE);
        } else {
            g.setColor(enemyColor);
        }

        g.fillRect(x + 10, y, 20, 6);
        g.fillRect(x + 6, y + 6, 6, 6);
        g.fillRect(x + 28, y + 6, 6, 6);
        g.fillRect(x + 4, y + 12, 32, 10);
        g.fillRect(x, y + 22, 8, 6);
        g.fillRect(x + 16, y + 22, 8, 6);
        g.fillRect(x + 32, y + 22, 8, 6);
    }
}