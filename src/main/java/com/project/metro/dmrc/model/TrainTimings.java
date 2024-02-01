package com.project.metro.dmrc.model;

import java.sql.Time;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

public class TrainTimings {
	private Integer trainTiminID;
	private String stationName;
	@JsonFormat(pattern = "HH:mm:ss")
	private LocalTime  timing;

	public TrainTimings() {
		// TODO Auto-generated constructor stub
	}

	public TrainTimings(Integer trainTiminID, String stationName, LocalTime timing) {
		super();
		this.trainTiminID = trainTiminID;
		this.stationName = stationName;
		this.timing = timing;
	}

	public TrainTimings(String stationName, LocalTime timing) {
		super();
		this.stationName = stationName;
		this.timing = timing;
	}

	public Integer getTrainTiminID() {
		return trainTiminID;
	}

	public void setTrainTiminID(Integer trainTiminID) {
		this.trainTiminID = trainTiminID;
	}

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	public LocalTime getTiming() {
		return timing;
	}

	public void setTiming(LocalTime timing) {
		this.timing = timing;
	}

}
