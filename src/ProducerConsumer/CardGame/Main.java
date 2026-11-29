package ProducerConsumer.CardGame;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private final JLabel tableCardLabel;
    private final JTextArea logArea;
    private final JButton stopButton;

    private final Table table;
    private final Dealer dealer;
    private final Player[] players;

    public Main() {
        super("Card Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        // Topo: carta atual na mesa
        tableCardLabel = new JLabel("Table Card: [  ]", SwingConstants.CENTER);
        tableCardLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        tableCardLabel.setBorder(BorderFactory.createEmptyBorder(8, 8, 4, 8));
        add(tableCardLabel, BorderLayout.NORTH);

        // Centro: área de texto com histórico das jogadas
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(logArea), BorderLayout.CENTER);

        // Fundo: botão para terminar o jogo
        stopButton = new JButton("Stop Game");
        stopButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        stopButton.addActionListener(e -> endGame());
        add(stopButton, BorderLayout.SOUTH);

        // Inicialização da mesa, distribuidor e 5 jogadores
        table = new Table(this);
        dealer = new Dealer(table);
        players = new Player[5];

        for (int i = 0; i < players.length; i++) {
            players[i] = new Player(table, this);
            players[i].setName("Player-" + i);
        }
    }

    public void startGame() {
        setVisible(true);
        for (Player player : players) {
            player.start();
        }
        dealer.start();
    }

    public void updateGUI() {
        Card current = table.getCurrent();
        if (current != null) {
            SwingUtilities.invokeLater(() -> tableCardLabel.setText("Table Card: " + current));
        }
    }

    public void addRecord(String record) {
        SwingUtilities.invokeLater(() -> {
            logArea.append(record + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }

    private void endGame() {
        stopButton.setEnabled(false);
        table.stopGame();
        dealer.interrupt();
        for (Player player : players) {
            player.interrupt();
        }

        new Thread(() -> {
            try {
                dealer.join();
                for (Player player : players) {
                    player.join();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            SwingUtilities.invokeLater(() -> {
                logArea.append("Ended game:\n");
                for (Player player : players) {
                    logArea.append(String.format(
                            "%s: %d points (from %d guesses)\n",
                            player.getName(),
                            player.getPoints(),
                            player.getGuesses()
                    ));
                }
                logArea.setCaretPosition(logArea.getDocument().getLength());
            });
        }).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main game = new Main();
            game.startGame();
        });
    }
}