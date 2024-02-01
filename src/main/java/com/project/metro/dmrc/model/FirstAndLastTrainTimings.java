package com.project.metro.dmrc.model;

import java.util.List;

import javax.persistence.Embeddable;

@Embeddable
public class FirstAndLastTrainTimings {
	private List<TrainTimings> firstTrainTimings;
	private List<TrainTimings> lastTrainTimings;

	public FirstAndLastTrainTimings() {
		// TODO Auto-generated constructor stub
	}

	public FirstAndLastTrainTimings(List<TrainTimings> firstTrainTimings, List<TrainTimings> lastTrainTimings) {
		super();
		this.firstTrainTimings = firstTrainTimings;
		this.lastTrainTimings = lastTrainTimings;
	}

	public List<TrainTimings> getFirstTrainTimings() {
		return firstTrainTimings;
	}

	public void setFirstTrainTimings(List<TrainTimings> firstTrainTimings) {
		this.firstTrainTimings = firstTrainTimings;
	}

	public List<TrainTimings> getLastTrainTimings() {
		return lastTrainTimings;
	}

	public void setLastTrainTimings(List<TrainTimings> lastTrainTimings) {
		this.lastTrainTimings = lastTrainTimings;
	}

}
