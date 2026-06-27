import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private static final int TILE_SIZE = 25;
    private static final int GRID_WIDTH = 20;
    private static final int GRID_HEIGHT = 20;
    private static final int DELAY = 100;

    private ArrayList<Point> snake;
    private Point food;
    private int direction = KeyEvent.VK_RIGHT;
    private int nextDirection = KeyEvent.VK_RIGHT;
    private int score = 0;
    private boolean gameOver = false;
    private Timer timer;
    private Random random;

    public GamePanel() {
        setPreferredSize(new Dimension(GRID_WIDTH * TILE_SIZE, GRID_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        random = new Random();
        snake = new ArrayList<>();
        initializeGame();
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(GRID_WIDTH / 2, GRID_HEIGHT / 2));
        snake.add(new Point(GRID_WIDTH / 2 - 1, GRID_HEIGHT / 2));
        snake.add(new Point(GRID_WIDTH / 2 - 2, GRID_HEIGHT / 2));

        spawnFood();
        direction = KeyEvent.VK_RIGHT;
        nextDirection = KeyEvent.VK_RIGHT;
        score = 0;
        gameOver = false;
    }

    private void spawnFood() {
        int x, y;
        boolean validPosition;
        do {
            validPosition = true;
            x = random.nextInt(GRID_WIDTH);
            y = random.nextInt(GRID_HEIGHT);

            for (Point segment : snake) {
                if (segment.x == x && segment.y == y) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);

        food = new Point(x, y);
    }

    public void startGame() {
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            direction = nextDirection;
            moveSnake();
            checkCollisions();
            repaint();
        }
    }

    private void moveSnake() {
        Point head = snake.get(0);
        int newX = head.x;
        int newY = head.y;

        switch (direction) {
            case KeyEvent.VK_UP:
                newY--;
                break;
            case KeyEvent.VK_DOWN:
                newY++;
                break;
            case KeyEvent.VK_LEFT:
                newX--;
                break;
            case KeyEvent.VK_RIGHT:
                newX++;
                break;
        }

        Point newHead = new Point(newX, newY);
        snake.add(0, newHead);

        if (newHead.equals(food)) {
            score += 10;
            spawnFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void checkCollisions() {
        Point head = snake.get(0);

        // Wall collision
        if (head.x < 0 || head.x >= GRID_WIDTH || head.y < 0 || head.y >= GRID_HEIGHT) {
            gameOver = true;
        }

        // Self collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw grid (optional)
        g2d.setColor(new Color(40, 40, 40));
        for (int i = 0; i <= GRID_WIDTH; i++) {
            g2d.drawLine(i * TILE_SIZE, 0, i * TILE_SIZE, getHeight());
        }
        for (int i = 0; i <= GRID_HEIGHT; i++) {
            g2d.drawLine(0, i * TILE_SIZE, getWidth(), i * TILE_SIZE);
        }

        // Draw snake
        g2d.setColor(Color.GREEN);
        for (int i = 0; i < snake.size(); i++) {
            Point segment = snake.get(i);
            g2d.fillRect(segment.x * TILE_SIZE + 1, segment.y * TILE_SIZE + 1,
                         TILE_SIZE - 2, TILE_SIZE - 2);

            // Draw head in lighter color
            if (i == 0) {
                g2d.setColor(Color.YELLOW);
                g2d.drawRect(segment.x * TILE_SIZE + 1, segment.y * TILE_SIZE + 1,
                             TILE_SIZE - 2, TILE_SIZE - 2);
                g2d.setColor(Color.GREEN);
            }
        }

        // Draw food
        g2d.setColor(Color.RED);
        g2d.fillOval(food.x * TILE_SIZE + 2, food.y * TILE_SIZE + 2,
                     TILE_SIZE - 4, TILE_SIZE - 4);

        // Draw score
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 10, 25);

        // Draw game over message
        if (gameOver) {
            g2d.setColor(new Color(0, 0, 0, 200));
            g2d.fillRect(0, 0, getWidth(), getHeight());

            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 40));
            String gameOverText = "GAME OVER";
            FontMetrics fm = g2d.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(gameOverText)) / 2;
            int y = (getHeight() - fm.getHeight()) / 2;
            g2d.drawString(gameOverText, x, y);

            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.PLAIN, 20));
            String finalScore = "Final Score: " + score;
            fm = g2d.getFontMetrics();
            x = (getWidth() - fm.stringWidth(finalScore)) / 2;
            g2d.drawString(finalScore, x, y + 40);

            String restart = "Press SPACE to Restart";
            fm = g2d.getFontMetrics();
            x = (getWidth() - fm.stringWidth(restart)) / 2;
            g2d.drawString(restart, x, y + 80);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // Allow direction change if not opposite
        if (key == KeyEvent.VK_UP && direction != KeyEvent.VK_DOWN) {
            nextDirection = KeyEvent.VK_UP;
        } else if (key == KeyEvent.VK_DOWN && direction != KeyEvent.VK_UP) {
            nextDirection = KeyEvent.VK_DOWN;
        } else if (key == KeyEvent.VK_LEFT && direction != KeyEvent.VK_RIGHT) {
            nextDirection = KeyEvent.VK_LEFT;
        } else if (key == KeyEvent.VK_RIGHT && direction != KeyEvent.VK_LEFT) {
            nextDirection = KeyEvent.VK_RIGHT;
        }

        // Restart on SPACE
        if (key == KeyEvent.VK_SPACE && gameOver) {
            initializeGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}

