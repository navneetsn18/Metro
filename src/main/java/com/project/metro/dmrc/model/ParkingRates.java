package com.project.metro.dmrc.model;

public class ParkingRates {
	private Integer id;
	private float rateForSixHours;
	private float rateForTwelveHours;
	private float rateforMoreThanTwelveHours;
	private float mounthlyrates;

	public ParkingRates() {
		// TODO Auto-generated constructor stub
	}

	public ParkingRates(Integer id, float rateForSixHours, float rateForTwelveHours, float rateforMoreThanTwelveHours,
			float mounthlyrates) {
		super();
		this.id = id;
		this.rateForSixHours = rateForSixHours;
		this.rateForTwelveHours = rateForTwelveHours;
		this.rateforMoreThanTwelveHours = rateforMoreThanTwelveHours;
		this.mounthlyrates = mounthlyrates;
	}

	public ParkingRates(float rateForSixHours, float rateForTwelveHours, float rateforMoreThanTwelveHours,
			float mounthlyrates) {
		super();
		this.rateForSixHours = rateForSixHours;
		this.rateForTwelveHours = rateForTwelveHours;
		this.rateforMoreThanTwelveHours = rateforMoreThanTwelveHours;
		this.mounthlyrates = mounthlyrates;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public float getRateForSixHours() {
		return rateForSixHours;
	}

	public void setRateForSixHours(float rateForSixHours) {
		this.rateForSixHours = rateForSixHours;
	}

	public float getRateForTwelveHours() {
		return rateForTwelveHours;
	}

	public void setRateForTwelveHours(float rateForTwelveHours) {
		this.rateForTwelveHours = rateForTwelveHours;
	}

	public float getRateforMoreThanTwelveHours() {
		return rateforMoreThanTwelveHours;
	}

	public void setRateforMoreThanTwelveHours(float rateforMoreThanTwelveHours) {
		this.rateforMoreThanTwelveHours = rateforMoreThanTwelveHours;
	}

	public float getMounthlyrates() {
		return mounthlyrates;
	}

	public void setMounthlyrates(float mounthlyrates) {
		this.mounthlyrates = mounthlyrates;
	}

}
