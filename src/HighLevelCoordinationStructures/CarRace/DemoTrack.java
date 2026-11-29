package HighLevelCoordinationStructures.CarRace;

import javax.swing.*;
import java.util.concurrent.Semaphore;

public class DemoTrack {
	private static final int NUM_CARS=5;
	private static final int NUM_STEPS = 100;
	private static final int MAX_SEMAPHORE = 2;

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JFrame frame = new JFrame("Car Race with Semaphore");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

			Track track = new Track(NUM_CARS, NUM_STEPS);
			frame.add(track);
			frame.setSize(600, 350);
			frame.setLocationRelativeTo(null);
			frame.setVisible(true);

			Semaphore semaphore = new Semaphore(MAX_SEMAPHORE, true);

			for(int i = 0; i < NUM_CARS; i++){
				Car car = new Car(i, NUM_STEPS, semaphore);
				car.addObserver(track);
				new Thread(car, "Car-" + i).start();
			}
		});

	}

}
