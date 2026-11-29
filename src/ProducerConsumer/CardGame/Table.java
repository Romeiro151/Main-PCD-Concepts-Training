package ProducerConsumer.CardGame;

import java.util.LinkedList;
import java.util.Queue;

public class Table {
    private Queue<Player> waitingList = new LinkedList<>();
    private Card current = null;
    private boolean gameOn = true;
    private final Main gui;

    public Table(Main gui){
        this.gui = gui;
    }

    public synchronized void putCard(Card card) throws InterruptedException{
        while(gameOn && current != null){
            wait();
        }
        this.current = card;
        gui.updateGUI();
        notifyAll();
    }

    public synchronized Card play(Player player) throws InterruptedException{
        while(!waitingList.contains(player)){
            waitingList.add(player);
        }

        while(gameOn && (current == null || waitingList.peek() != player)){
            wait();
        }

        if(!gameOn){
            return null;
        }

        Card takenCard = this.current;
        this.current = null;
        waitingList.poll();
        waitingList.add(player);

        notifyAll();
        return takenCard;
    }

    public synchronized void stopGame(){
        gameOn = false;
        notifyAll();
    }

    public synchronized Card getCurrent(){
        return current;
    }

    public boolean isGameOn(){
        return gameOn;
    }
}
