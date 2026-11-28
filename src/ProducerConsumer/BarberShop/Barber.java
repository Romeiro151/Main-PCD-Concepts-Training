package ProducerConsumer.BarberShop;

public class Barber extends Thread{
    private final BarberShop barberShop;
    private int haircutsMade = 0;

    public Barber(BarberShop barberShop){
        super("Barber");
        this.barberShop = barberShop;
    }

    @Override
    public void run(){
        System.out.println(Thread.currentThread().toString() + " - Before running the barber thread");
        try{
            while (!isInterrupted()){
                barberShop.callNextClient();

                System.out.println(Thread.currentThread().toString() + " - Before sleep");
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().toString() + " - After sleep");

                barberShop.finishCutting();
                haircutsMade++;
            }
        }catch (InterruptedException e){
            System.out.println(Thread.currentThread().toString() + " - Before Interrupted exception");
            Thread.currentThread().interrupt();
        }finally {
            System.out.println(Thread.currentThread().toString() + " - Has cut " + haircutsMade + " hairs.");
            System.out.println(Thread.currentThread().toString() + " - After run");
        }
    }
}
