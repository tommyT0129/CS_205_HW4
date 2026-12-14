package edu.monmouth.hw4;

import java.util.Comparator;

import edu.monmouth.vehicle.Plane;

public class PlaneNumSeat implements Comparator<Plane> {

	@Override
	public int compare(Plane plane1, Plane plane2) {
		return plane2.getNumSeat() - plane1.getNumSeat();
	}
}
