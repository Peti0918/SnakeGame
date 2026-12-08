import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class TwoPlayerGame extends BaseSnakeGame {

    private class Snake {
        Tile head;
        ArrayList<Tile> body;
        int velocityX;
        int velocityY;
        Color color;

        public Snake(int startX, int startY, Color color) {
            this.head = new Tile(startX, startY);
            this.body = new ArrayList<>();
            this.velocityX = 0;
            this.velocityY = 0;
            this.color = color;
        }

        public void move() {
            for (int i = body.size() - 1; i > 0; i--) {
                body.get(i).x = body.get(i - 1).x;
                body.get(i).y = body.get(i - 1).y;
            }
            if (!body.isEmpty()) {
                body.get(0).x = head.x;
                body.get(0).y = head.y;
            }

            head.x += velocityX;
            head.y += velocityY;
        }
    }

    private Snake player1;
    private Snake player2;
    private String player1Name;
    private String player2Name;

    public TwoPlayerGame(int boardWidth, int boardHeight, String player1Name, String player2Name) {
        super(boardWidth, boardHeight);
        this.player1Name = player1Name;
        this.player2Name = player2Name;

        player1 = new Snake(5, 5, Color.GREEN);
        player2 = new Snake(15, 15, Color.BLUE);
    }

    @Override
    protected void drawGame(Graphics g) {
        // Draw Player 1
        g.setColor(player1.color);
        g.fillRect(player1.head.x * tileSize, player1.head.y * tileSize, tileSize, tileSize);
        for (Tile part : player1.body) {
            g.fillRect(part.x * tileSize, part.y * tileSize, tileSize, tileSize);
        }

        // Draw Player 2
        g.setColor(player2.color);
        g.fillRect(player2.head.x * tileSize, player2.head.y * tileSize, tileSize, tileSize);
        for (Tile part : player2.body) {
            g.fillRect(part.x * tileSize, part.y * tileSize, tileSize, tileSize);
        }

        // Draw food
        g.setColor(Color.RED);
        g.fillRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            player1.move();
            player2.move();
            checkCollisions();
            repaint();
        } else {
            gameLoop.stop();
            String winner = determineWinner();
            JOptionPane.showMessageDialog(this, "Game Over! Winner: " + winner);
        }
    }

    private void checkCollisions() {
        // Check collision with food
        if (collision(player1.head, food)) {
            player1.body.add(new Tile(food.x, food.y));
            placeFood();
        }
        if (collision(player2.head, food)) {
            player2.body.add(new Tile(food.x, food.y));
            placeFood();
        }

        // Check if player1 collides with player2 or itself
        for (Tile part : player1.body) {
            if (collision(player1.head, part) || collision(player1.head, player2.head)) {
                gameOver = true;
                return;
            }
        }

        // Check if player2 collides with player1 or itself
        for (Tile part : player2.body) {
            if (collision(player2.head, part) || collision(player2.head, player1.head)) {
                gameOver = true;
                return;
            }
        }

        // Check boundaries
        if (player1.head.x < 0 || player1.head.x >= boardWidth / tileSize || player1.head.y < 0 || player1.head.y >= boardHeight / tileSize ||
                player2.head.x < 0 || player2.head.x >= boardWidth / tileSize || player2.head.y < 0 || player2.head.y >= boardHeight / tileSize) {
            gameOver = true;
        }
    }

    private String determineWinner() {
        int score1 = player1.body.size();
        int score2 = player2.body.size();
        if (score1 > score2) {
            return player1Name;
        } else if (score2 > score1) {
            return player2Name;
        } else {
            return "Draw";
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // Player 1 controls (WASD)
        if (e.getKeyCode() == KeyEvent.VK_W && player1.velocityY != 1) {
            player1.velocityX = 0;
            player1.velocityY = -1;
        } else if (e.getKeyCode() == KeyEvent.VK_S && player1.velocityY != -1) {
            player1.velocityX = 0;
            player1.velocityY = 1;
        } else if (e.getKeyCode() == KeyEvent.VK_A && player1.velocityX != 1) {
            player1.velocityX = -1;
            player1.velocityY = 0;
        } else if (e.getKeyCode() == KeyEvent.VK_D && player1.velocityX != -1) {
            player1.velocityX = 1;
            player1.velocityY = 0;
        }

        // Player 2 controls (Arrow keys)
        if (e.getKeyCode() == KeyEvent.VK_UP && player2.velocityY != 1) {
            player2.velocityX = 0;
            player2.velocityY = -1;
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN && player2.velocityY != -1) {
            player2.velocityX = 0;
            player2.velocityY = 1;
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT && player2.velocityX != 1) {
            player2.velocityX = -1;
            player2.velocityY = 0;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && player2.velocityX != -1) {
            player2.velocityX = 1;
            player2.velocityY = 0;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}
}
