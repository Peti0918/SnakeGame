import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 800);

            Menu menu = new Menu();

            menu.setSoloGameListener((d) -> {
                String playerName = JOptionPane.showInputDialog(frame, "Enter your name:");
                if (playerName != null && !playerName.trim().isEmpty()) {
                    SoloGame soloGame = new SoloGame(800, 800, playerName);
                    frame.setContentPane(soloGame);
                    frame.validate();
                }
            });

            menu.setTwoPlayerGameListener((b) -> {
                String player1Name = JOptionPane.showInputDialog(frame, "Enter Player 1 name:");
                String player2Name = JOptionPane.showInputDialog(frame, "Enter Player 2 name:");
                if (player1Name != null && player2Name != null && !player1Name.trim().isEmpty() && !player2Name.trim().isEmpty()) {
                    TwoPlayerGame twoPlayerGame = new TwoPlayerGame(800, 800, player1Name, player2Name);
                    frame.setContentPane(twoPlayerGame);
                    frame.validate();
                }
            });

            frame.setVisible(true);
        });
    }
}
