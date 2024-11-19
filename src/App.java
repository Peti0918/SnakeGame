import javax.swing.*;
import java.io.IOException;

public class App {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.setVisible(true);
    }

    public static void startSoloGame() {
        // Kérjük be a játékos nevét
        String playerName = JOptionPane.showInputDialog(null, "Enter your name:", "Player Name", JOptionPane.PLAIN_MESSAGE);

        if (playerName != null && !playerName.trim().isEmpty()) {
            int boardWidth = 600;
            int boardHeight = boardWidth;

            JFrame frame = new JFrame("Snake - " + playerName);
            frame.setSize(boardWidth, boardHeight);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            SnakeGame snakeGame = new SnakeGame(boardWidth, boardHeight, playerName);
            frame.add(snakeGame);
            frame.pack();
            frame.setVisible(true);

            snakeGame.requestFocus();
        } else {
            System.out.println("No player name entered. Returning to menu.");
        }
    }


}
