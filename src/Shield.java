import java.awt.*;

public class Shield {

    private static final int ROWS = 5;
    private static final int COLS = 9;
    private static final int BLOCK = 10;

    private int x, y;
    private boolean[][] blocks = new boolean[ROWS][COLS];

    public Shield(int x, int y) {
        this.x = x;
        this.y = y;


        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                blocks[r][c] = true;
            }
        }


        blocks[4][3] = false;
        blocks[4][4] = false;
        blocks[4][5] = false;
    }

    public boolean hit(Rectangle bullet) {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (!blocks[r][c]) continue;

                Rectangle blockRect = new Rectangle(
                        x + c * BLOCK,
                        y + r * BLOCK,
                        BLOCK,
                        BLOCK
                );

                if (blockRect.intersects(bullet)) {
                    blocks[r][c] = false;
                    return true;
                }
            }
        }
        return false;
    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (!blocks[r][c]) continue;


                g2.setColor(new Color(80, 160, 80));
                g2.fillRect(x + c * BLOCK, y + r * BLOCK, BLOCK, BLOCK);

                g2.setColor(new Color(60, 120, 60));
                g2.drawRect(x + c * BLOCK, y + r * BLOCK, BLOCK, BLOCK);
            }
        }
    }
}