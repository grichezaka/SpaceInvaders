import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class GamePanel extends JPanel {


    private enum State {
        MENU,
        PLAYING,
        PAUSED,
        GAME_OVER
    }

    private State state = State.MENU;

    private Player player;
    private ArrayList<Enemy> enemies = new ArrayList<>();
    private ArrayList<Bullet> bullets = new ArrayList<>();
    private ArrayList<EnemyBullet> enemyBullets = new ArrayList<>();
    private ArrayList<Shield> shields = new ArrayList<>();
    private ArrayList<Star> stars = new ArrayList<>();
    private ArrayList<Particle> particles = new ArrayList<>();

    private boolean left, right, shoot;
    private int shootCooldown = 0;

    private int enemyDir = 1;
    private int score = 0;

    private boolean win = false;
    private int playerHitFlash = 0;

    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        setFocusable(true);

        initGame();

        addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {


                if (state == State.MENU) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        state = State.PLAYING;
                    }
                    return;
                }


                if (state == State.PAUSED) {
                    if (e.getKeyCode() == KeyEvent.VK_P) {
                        state = State.PLAYING;
                    }
                    return;
                }


                if (state == State.GAME_OVER) {
                    if (e.getKeyCode() == KeyEvent.VK_R) {
                        initGame();
                        state = State.MENU;
                    }
                    return;
                }


                if (e.getKeyCode() == KeyEvent.VK_P) {
                    state = State.PAUSED;
                    return;
                }

                if (e.getKeyCode() == KeyEvent.VK_LEFT) left = true;
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) right = true;
                if (e.getKeyCode() == KeyEvent.VK_SPACE) shoot = true;
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_LEFT) left = false;
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) right = false;
                if (e.getKeyCode() == KeyEvent.VK_SPACE) shoot = false;
            }
        });

        new javax.swing.Timer(16, e -> update()).start();
    }


    private void initGame() {
        player = new Player(375, 520);

        enemies.clear();
        bullets.clear();
        enemyBullets.clear();
        shields.clear();
        stars.clear();
        particles.clear();

        left = right = shoot = false;
        shootCooldown = 0;

        score = 0;
        enemyDir = 1;
        win = false;
        playerHitFlash = 0;


        for (int i = 0; i < 60; i++) stars.add(new Star(800, 600, 1));
        for (int i = 0; i < 40; i++) stars.add(new Star(800, 600, 2));
        for (int i = 0; i < 25; i++) stars.add(new Star(800, 600, 3));


        for (int r = 0; r < 4; r++)
            for (int c = 0; c < 8; c++)
                enemies.add(new Enemy(100 + c * 70, 60 + r * 50));


        shields.add(new Shield(150, 420));
        shields.add(new Shield(350, 420));
        shields.add(new Shield(550, 420));
    }


    private void update() {

        if (state != State.PLAYING) {
            repaint();
            return;
        }

        if (shootCooldown > 0) shootCooldown--;

        if (shoot && shootCooldown == 0) {
            bullets.add(player.shoot());
            shootCooldown = 10;
        }

        for (Star s : stars) s.update(600, 800);
        particles.removeIf(Particle::update);

        player.update(left, right);

        if (playerHitFlash > 0) playerHitFlash--;

        boolean hitEdge = false;
        for (Enemy e : enemies) {
            e.update(enemyDir);

            if (e.getX() <= 20 || e.getX() >= 740)
                hitEdge = true;

            if (Math.random() < 0.002)
                enemyBullets.add(new EnemyBullet(e.getX() + 20, e.getY() + 20));
        }

        if (hitEdge) {
            enemyDir *= -1;
            for (Enemy e : enemies) e.dropDown();
        }

        bullets.removeIf(b -> {
            b.update();
            return b.isOffScreen();
        });

        enemyBullets.removeIf(b -> {
            b.update();
            return b.isOffScreen();
        });


        Iterator<Bullet> bIt = bullets.iterator();
        while (bIt.hasNext()) {
            Bullet b = bIt.next();
            boolean destroyed = false;

            for (Shield s : shields) {
                if (s.hit(b.getBounds())) {
                    destroyed = true;
                    for (int i = 0; i < 6; i++)
                        particles.add(new Particle(
                                b.getBounds().x,
                                b.getBounds().y,
                                new Color(100, 200, 100)
                        ));
                    break;
                }
            }

            if (destroyed) bIt.remove();
        }


        Iterator<EnemyBullet> ebIt = enemyBullets.iterator();
        while (ebIt.hasNext()) {
            EnemyBullet eb = ebIt.next();
            boolean destroyed = false;

            for (Shield s : shields) {
                if (s.hit(eb.getBounds())) {
                    destroyed = true;
                    for (int i = 0; i < 6; i++)
                        particles.add(new Particle(
                                eb.getBounds().x,
                                eb.getBounds().y,
                                new Color(100, 200, 100)
                        ));
                    break;
                }
            }

            if (destroyed) ebIt.remove();
        }


        Iterator<Bullet> bit = bullets.iterator();
        while (bit.hasNext()) {
            Bullet b = bit.next();
            Iterator<Enemy> eit = enemies.iterator();

            while (eit.hasNext()) {
                Enemy e = eit.next();
                if (b.getBounds().intersects(e.getBounds())) {

                    e.hit();
                    bit.remove();

                    for (int i = 0; i < 15; i++)
                        particles.add(new Particle(
                                e.getX() + 20,
                                e.getY() + 14,
                                Color.ORANGE
                        ));

                    if (e.isDead()) {
                        eit.remove();
                        score += 100;
                    }
                    break;
                }
            }
        }


        Iterator<EnemyBullet> ebit = enemyBullets.iterator();
        while (ebit.hasNext()) {
            EnemyBullet eb = ebit.next();
            if (eb.getBounds().intersects(player.getBounds())) {
                ebit.remove();
                player.loseLife();
                playerHitFlash = 15;

                for (int i = 0; i < 20; i++)
                    particles.add(new Particle(
                            player.getBounds().x + 25,
                            player.getBounds().y + 10,
                            Color.RED
                    ));

                if (player.getLives() <= 0) {
                    state = State.GAME_OVER;
                    win = false;
                }
                break;
            }
        }

        if (enemies.isEmpty()) {
            state = State.GAME_OVER;
            win = true;
        }

        repaint();
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Star s : stars) s.draw(g);

        if (state == State.MENU) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.drawString("SPACE INVADERS", 220, 250);
            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press ENTER to start", 300, 300);
            return;
        }

        if (playerHitFlash > 0) {
            g.setColor(new Color(255, 0, 0, 60));
            g.fillRect(0, 0, 800, 600);
        }

        g.setColor(Color.WHITE);
        g.drawString("Score : " + score, 10, 20);

        // ❤️ vies
        for (int i = 0; i < 3; i++) {
            drawHeart(g, 650 + i * 30, 8, i < player.getLives());
        }

        for (Shield s : shields) s.draw(g);
        for (Enemy e : enemies) e.draw(g);
        for (Bullet b : bullets) b.draw(g);
        for (EnemyBullet eb : enemyBullets) eb.draw(g);
        for (Particle p : particles) p.draw(g);

        player.draw(g);

        if (state == State.PAUSED) {
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.drawString("PAUSE", 330, 300);
        }

        if (state == State.GAME_OVER) {
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.drawString(win ? "YOU WIN !" : "GAME OVER", 260, 280);
            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press R to restart", 300, 330);
        }
    }


    private void drawHeart(Graphics g, int x, int y, boolean active) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(active ? Color.RED : Color.DARK_GRAY);
        g2.fillOval(x, y, 14, 14);
        g2.fillOval(x + 10, y, 14, 14);
        int[] xs = { x - 2, x + 12, x + 26 };
        int[] ys = { y + 10, y + 26, y + 10 };
        g2.fillPolygon(xs, ys, 3);
    }
}