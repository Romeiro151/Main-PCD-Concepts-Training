package ProducerConsumer.CardGame;

public class Player extends Thread{
    private final Table table;
    private final Main gui;
    private int guesses = 0;
    private int points = 0;

    public Player(Table table, Main gui){
        super("Player");
        this.table = table;
        this.gui = gui;
    }

    @Override
    public void run(){
        try{
            while(table.isGameOn()){
                Card tableCard = table.play(this);
                if(tableCard == null) break;
                guesses++;
                Card guess = Card.getRandom();

                if(guess.getSymbol().equals(tableCard.getSymbol())) points ++;

                String record = String.format("[%s,guess #%d] Player guess = %-13s Card = %s",
                        getName(), guesses, guess, tableCard);

                gui.addRecord(record);
            }
        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    public int getGuesses(){
        return guesses;
    }

    public int getPoints(){
        return  points;
    }
}
