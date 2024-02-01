package com.project.metro.dmrc.model;

import javax.persistence.Embeddable;

@Embeddable
public class Parking {
	private ParkingRates cycleParkingRates;
	private ParkingRates bikeParkingRates;
	private ParkingRates carParkingRates;

	public Parking() {
		// TODO Auto-generated constructor stub
	}

	public Parking(ParkingRates cycleParkingRates, ParkingRates bikeParkingRates, ParkingRates carParkingRates) {
		super();
		this.cycleParkingRates = cycleParkingRates;
		this.bikeParkingRates = bikeParkingRates;
		this.carParkingRates = carParkingRates;
	}

	public ParkingRates getCycleParkingRates() {
		return cycleParkingRates;
	}

	public void setCycleParkingRates(ParkingRates cycleParkingRates) {
		this.cycleParkingRates = cycleParkingRates;
	}

	public ParkingRates getBikeParkingRates() {
		return bikeParkingRates;
	}

	public void setBikeParkingRates(ParkingRates bikeParkingRates) {
		this.bikeParkingRates = bikeParkingRates;
	}

	public ParkingRates getCarParkingRates() {
		return carParkingRates;
	}

	public void setCarParkingRates(ParkingRates carParkingRates) {
		this.carParkingRates = carParkingRates;
	}

}
