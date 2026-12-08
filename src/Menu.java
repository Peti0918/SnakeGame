import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Menu extends JFrame {

    private ActionListener soloGameListener;
    private ActionListener twoPlayerGameListener;

    public Menu() {
        setTitle("Snake Game Menu");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        JButton soloGameButton = new JButton("Solo Game");
        JButton leaderboardButton = new JButton("Leaderboard");
        JButton oneVOneButton = new JButton("1v1 Game");
        JButton exitButton = new JButton("Exit");

        // Solo Game Button
        soloGameButton.addActionListener(e -> {
            if (soloGameListener != null) {
                soloGameListener.actionPerformed(e);
            } else {
                JOptionPane.showMessageDialog(this, "Solo Game action not set.");
            }
        });

        // Leaderboard Button
        leaderboardButton.addActionListener(e -> showLeaderboard());

        // 1v1 Game Button
        oneVOneButton.addActionListener(e -> {
            if (twoPlayerGameListener != null) {
                twoPlayerGameListener.actionPerformed(e);
            } else {
                JOptionPane.showMessageDialog(this, "1v1 Game action not set.");
            }
        });

        // Exit Button
        exitButton.addActionListener(e -> System.exit(0));

        add(soloGameButton);
        add(leaderboardButton);
        add(oneVOneButton);
        add(exitButton);

        setLocationRelativeTo(null);
    }

    public void setSoloGameListener(ActionListener listener) {
        this.soloGameListener = listener;
    }

    public void setTwoPlayerGameListener(ActionListener listener) {
        this.twoPlayerGameListener = listener;
    }

    private void showLeaderboard() {
        JDialog leaderboardDialog = new JDialog(this, "Leaderboard", true);
        leaderboardDialog.setSize(400, 300);
        leaderboardDialog.setLayout(new BorderLayout());

        JTextArea leaderboardArea = new JTextArea();
        leaderboardArea.setEditable(false);

        // Read leaderboard.txt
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
            menu.setSoloGameListener(e -> {
                String playerName = JOptionPane.showInputDialog(menu, "Enter your name:");
                if (playerName != null && !playerName.trim().isEmpty()) {
                    JFrame gameFrame = new JFrame("Snake - Solo Game");
                    gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    gameFrame.setSize(800, 800);
                    SoloGame soloGame = new SoloGame(800, 800, playerName);
                    gameFrame.add(soloGame);
                    gameFrame.pack();
                    gameFrame.setLocationRelativeTo(null);
                    gameFrame.setVisible(true);
                    menu.dispose();
                } else {
                    JOptionPane.showMessageDialog(menu, "You must enter a valid name to play.");
                }
            });

            menu.setTwoPlayerGameListener(e -> {
                String player1Name = JOptionPane.showInputDialog(menu, "Enter Player 1 name:");
                String player2Name = JOptionPane.showInputDialog(menu, "Enter Player 2 name:");
                if (player1Name != null && player2Name != null &&
                        !player1Name.trim().isEmpty() && !player2Name.trim().isEmpty()) {
                    JFrame gameFrame = new JFrame("Snake - 1v1 Game");
                    gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    gameFrame.setSize(800, 800);
                    TwoPlayerGame twoPlayerGame = new TwoPlayerGame(800, 800, player1Name, player2Name);
                    gameFrame.add(twoPlayerGame);
                    gameFrame.pack();
                    gameFrame.setLocationRelativeTo(null);
                    gameFrame.setVisible(true);
                    menu.dispose();
                } else {
                    JOptionPane.showMessageDialog(menu, "You must enter valid names for both players.");
                }
            });

            menu.setVisible(true);
        });
    }
}
