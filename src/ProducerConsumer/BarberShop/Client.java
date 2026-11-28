package ProducerConsumer.BarberShop;

import java.util.Random;

public class Client extends Thread{
    private final BarberShop barberShop;
    private final int id;
    private final Random random = new Random();
    private int haircuts = 0;

    public Client(int id, BarberShop barberShop){
        super("Client - " + id);
        this.barberShop = barberShop;
        this.id = id;
    }

    @Override
    public void run(){
        System.out.println(Thread.currentThread().toString() + " - Before run");
        try{
            while (!isInterrupted()){
                boolean hasGotHaircut = barberShop.getHaircut();

                if(hasGotHaircut){
                    haircuts++;
                    int waitingTime = 1000 + random.nextInt(9001);
                    System.out.println(Thread.currentThread().toString() + " - Before sleep");
                    Thread.sleep(waitingTime);
                    System.out.println(Thread.currentThread().toString() + " - After sleep");
                }else{
                    int leavingTime = 3000 + random.nextInt(7001);
                    System.out.println(Thread.currentThread().toString() + " - Before sleep");
                    Thread.sleep(leavingTime);
                    System.out.println(Thread.currentThread().toString() + " - After sleep");
                }
            }
        }catch (InterruptedException e){
            System.out.println(Thread.currentThread().toString() + " - Before InterruptedExeption");
            Thread.currentThread().interrupt();
        }finally {
            System.out.println(Thread.currentThread().toString() + " - Have cut the hair " + haircuts + " times.");
            System.out.println(Thread.currentThread().toString() + " - After run");
        }
    }
}
