import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public abstract class BaseSnakeGame extends JPanel implements ActionListener, KeyListener {
    protected int boardWidth;
    protected int boardHeight;
    protected int tileSize = 25;

    protected class Tile {
        int x;
        int y;

        Tile(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    // Game logic
    protected Timer gameLoop;
    protected Tile food;
    protected Random random;
    protected boolean gameOver = false;

    public BaseSnakeGame(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;

        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        random = new Random();
        food = new Tile(10, 10);
        placeFood();

        gameLoop = new Timer(100, this);
        gameLoop.start();
    }

    protected void placeFood() {
        food.x = random.nextInt(boardWidth / tileSize);
        food.y = random.nextInt(boardHeight / tileSize);
    }

    protected boolean collision(Tile t1, Tile t2) {
        return t1.x == t2.x && t1.y == t2.y;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGrid(g);
        drawFood(g);
        drawGame(g);
    }

    private void drawGrid(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        for (int x = 0; x < boardWidth / tileSize; x++) {
            g.drawLine(x * tileSize, 0, x * tileSize, boardHeight);
            g.drawLine(0, x * tileSize, boardWidth, x * tileSize);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize);
    }

    protected abstract void drawGame(Graphics g);
}
