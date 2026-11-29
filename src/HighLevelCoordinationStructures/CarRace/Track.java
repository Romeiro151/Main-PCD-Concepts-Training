package HighLevelCoordinationStructures.CarRace;

import java.awt.*;
import java.util.Observable;
import java.util.Observer;
import javax.swing.*;

public class Track extends JComponent implements Observer{
	private final int numCars;
	private final int numSteps;
	private final int[] carPositions;
	private final ImageIcon carIcon;

	public Track(int numCars, int numSteps) {
		this.numCars = numCars;
		this.numSteps = numSteps;
		carPositions = new int[numCars];
		this.carIcon = new ImageIcon("azul.gif");
	}

	@Override
	public void update(Observable o, Object arg) {
		if (o instanceof Car car) {
			carPositions[car.getId()] = car.getPosition();
			SwingUtilities.invokeLater(this::repaint);
		}
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		int laneHeight = getHeight() / numCars;
		int iconWidth = carIcon.getIconWidth() > 0 ? carIcon.getIconWidth() : 30;
		int usableWidth = Math.max(1, getWidth() - iconWidth - 20);

		for (int i = 0; i < numCars; i++) {
			int y = i * laneHeight + laneHeight / 2;
			g.setColor(Color.LIGHT_GRAY);
			g.drawLine(10, y + 15, getWidth() - 10, y + 15);

			int x = 10 + (carPositions[i] * usableWidth) / numSteps;
			if (carIcon.getIconWidth() > 0) {
				g.drawImage(carIcon.getImage(), x, y - carIcon.getIconHeight() / 2, this);
			} else {
				g.setColor(Color.BLUE);
				g.fillRect(x, y - 10, 30, 20);
			}
		}
	}
}
