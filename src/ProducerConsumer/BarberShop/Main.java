package ProducerConsumer.BarberShop;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Main {
    private static final int NUM_CLIENTS = 10;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Barber Shop");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));

            JLabel label = new JLabel("Occupied waiting chairs:");
            JTextField chairField = new JTextField(5);
            chairField.setEditable(false);

            JButton stopButton = new JButton("Stop");

            frame.add(label);
            frame.add(chairField);
            frame.add(stopButton);

            BarberShop barberShop = new BarberShop(chairField);
            Barber barber = new Barber(barberShop);
            Client[] clients = new Client[NUM_CLIENTS];

            for (int i = 0; i < NUM_CLIENTS; i++) {
                clients[i] = new Client(i, barberShop);
            }

            stopButton.addActionListener(e -> {
                stopButton.setEnabled(false);
                new Thread(() -> {
                    barber.interrupt();
                    for (Client client : clients) {
                        client.interrupt();
                    }

                    try {
                        System.out.println(Thread.currentThread().toString() + " - Before join");
                        barber.join();

                        for (Client client : clients) {
                            System.out.println(Thread.currentThread().toString() + " - Before join");
                            client.join();
                        }
                    } catch (InterruptedException ex) {
                        System.out.println(Thread.currentThread().toString() + " - Before InterruptedException");
                        Thread.currentThread().interrupt();
                    }
                }, "Stop-Controller").start();
            });

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            barber.start();
            for (Client client : clients) {
                client.start();
            }
        });
    }
}