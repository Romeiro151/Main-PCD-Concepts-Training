package HighLevelCoordinationStructures.CarRace;

import java.util.Observable;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;


public class Car extends Observable implements Runnable {
	private final Semaphore semaphore;
	private int id;
	private int limit;
	private int position=0;
	
	public int getId() {
		return id;
	}

	public int getPosition() {
		return position;
	}

	public Car(int id, int limit, Semaphore semaphore) {
		this.semaphore = semaphore;
		this.id = id;
		this.limit = limit;
	}

	@Override
	public void run() {
		try{
			semaphore.acquire();
			try{
				while(position < limit && !Thread.currentThread().isInterrupted()){
					position++;
					setChanged();
					notifyObservers();
					Thread.sleep(ThreadLocalRandom.current().nextInt(20, 60));
				}
			} finally {
				semaphore.release();
            }
		}catch (InterruptedException e){
			Thread.currentThread().interrupt();
		}
	}
	
	
}
