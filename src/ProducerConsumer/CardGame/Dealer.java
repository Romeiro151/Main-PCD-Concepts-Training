package ProducerConsumer.CardGame;

public class Dealer extends Thread{
    private final Table table;

    public Dealer(Table table){
        super("Dealer");
        this.table = table;
    }

    @Override
    public void run(){
        try{
            while(table.isGameOn()){
                Card newCard = Card.getRandom();
                table.putCard(newCard);
                Thread.sleep(1000);
            }
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
