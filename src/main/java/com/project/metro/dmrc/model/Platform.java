package com.project.metro.dmrc.model;

import java.util.List;

import javax.persistence.Embeddable;

@Embeddable
public class Platform {
	private Integer platformNumber;
	private List<String> towardsStations;

	public Platform() {
		// TODO Auto-generated constructor stub
	}

	public Platform(Integer platformNumber, List<String> towardsStations) {
		super();
		this.platformNumber = platformNumber;
		this.towardsStations = towardsStations;
	}

	public Integer getPlatformNumber() {
		return platformNumber;
	}

	public void setPlatformNumber(Integer platformNumber) {
		this.platformNumber = platformNumber;
	}

	public List<String> getTowardsStations() {
		return towardsStations;
	}

	public void setTowardsStations(List<String> towardsStations) {
		this.towardsStations = towardsStations;
	}

}
