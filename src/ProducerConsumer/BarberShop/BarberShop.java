package ProducerConsumer.BarberShop;

import javax.swing.*;
import java.util.LinkedList;

public class BarberShop {
    private static final int MAX_CLIENTS = 3;
    private LinkedList<Thread> waitingList = new LinkedList<>();
    private Thread clientCutting = null;
    private final JTextField chairField;

    public BarberShop(JTextField chairField){
        this.chairField = chairField;
        updateGUI();
    }

    public synchronized boolean getHaircut() throws InterruptedException{
        if(waitingList.size() == MAX_CLIENTS){
            return false;
        }

        Thread client = Thread.currentThread();
        waitingList.add(client);
        updateGUI();
        notifyAll();

        try{
            while(waitingList.contains(client)){
                System.out.println(Thread.currentThread().toString() + " - Before waiting");
                wait();
                System.out.println(Thread.currentThread().toString() + " - After waiting");
            }

            while(clientCutting == client){
                System.out.println(Thread.currentThread().toString() + " - Before waiting");
                wait();
                System.out.println(Thread.currentThread().toString() + " - After waiting");
            }
        } finally {
            if(waitingList.remove(client)){
                updateGUI();
            }
        }
        return true;
    }

    public synchronized void callNextClient() throws InterruptedException{
        while(waitingList.isEmpty()){
            System.out.println(Thread.currentThread().toString() + " - Before waiting");
            wait();
            System.out.println(Thread.currentThread().toString() + " - After waiting");
        }

        clientCutting = waitingList.removeFirst();
        updateGUI();
        notifyAll();
    }

    public synchronized void finishCutting(){
        clientCutting = null;
        notifyAll();
    }

    public void updateGUI(){
        String text = String.valueOf(waitingList.size());
        SwingUtilities.invokeLater(() -> chairField.setText(text));
    }
}
