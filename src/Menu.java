import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Menu extends JFrame {

    public Menu() {
        setTitle("Snake Game Menu");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        JButton soloGameButton = new JButton("Solo Game");
        JButton leaderboardButton = new JButton("Leaderboard");
        JButton oneVOneButton = new JButton("1v1 Game");
        JButton exitButton = new JButton("Exit");

        soloGameButton.addActionListener(e -> startSoloGame());
        leaderboardButton.addActionListener(e -> showLeaderboard());
        oneVOneButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "1v1 Game mode is not implemented yet."));
        exitButton.addActionListener(e -> System.exit(0));

        add(soloGameButton);
        add(leaderboardButton);
        add(oneVOneButton);
        add(exitButton);
        setLocationRelativeTo(null);
    }

    private void startSoloGame() {
        String playerName = JOptionPane.showInputDialog(this, "Enter your name:");
        if (playerName == null || playerName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "You must enter a valid name to play.");
            return;
        }

        JFrame gameFrame = new JFrame("Snake - Solo Game");
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameFrame.setSize(800, 800);
        SnakeGame snakeGame = new SnakeGame(800, 800, playerName);
        gameFrame.add(snakeGame);
        gameFrame.pack();
        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true);
        dispose(); // Bezárjuk a menüablakot
    }

    private void showLeaderboard() {
        JDialog leaderboardDialog = new JDialog(this, "Leaderboard", true);
        leaderboardDialog.setSize(400, 300);
        leaderboardDialog.setLayout(new BorderLayout());

        JTextArea leaderboardArea = new JTextArea();
        leaderboardArea.setEditable(false);

        // Beolvassuk a leaderboard.txt tartalmát
        List<String> leaderboard = readLeaderboard();
        if (leaderboard.isEmpty()) {
            leaderboardArea.setText("No scores yet.");
        } else {
            StringBuilder leaderboardText = new StringBuilder("Leaderboard:\n\n");
            for (String line : leaderboard) {
                leaderboardText.append(line).append("\n");
            }
            leaderboardArea.setText(leaderboardText.toString());
        }

        JScrollPane scrollPane = new JScrollPane(leaderboardArea);
        leaderboardDialog.add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> leaderboardDialog.dispose());
        leaderboardDialog.add(closeButton, BorderLayout.SOUTH);

        leaderboardDialog.setLocationRelativeTo(this);
        leaderboardDialog.setVisible(true);
    }

    private List<String> readLeaderboard() {
        List<String> leaderboard = new ArrayList<>();
        File file = new File("leaderboard.txt");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    leaderboard.add(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Failed to load leaderboard.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        return leaderboard;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Menu menu = new Menu();
            menu.setVisible(true);
        });
    }
}
