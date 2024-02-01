package com.project.metro.dmrc.dto.request;

public class AddDistanceBWMetroStations {
	
	private String stationsDistanceID;
	private Integer sourceStationId;
	private Integer destinantionStationId;
	private float distance;
	
	public AddDistanceBWMetroStations() {
		// TODO Auto-generated constructor stub
	}

	public AddDistanceBWMetroStations(String stationsDistanceID, Integer sourceStationId, Integer destinantionStationId,
			float distance) {
		super();
		this.stationsDistanceID = stationsDistanceID;
		this.sourceStationId = sourceStationId;
		this.destinantionStationId = destinantionStationId;
		this.distance = distance;
	}

	public AddDistanceBWMetroStations(Integer sourceStationId, Integer destinantionStationId, float distance) {
		super();
		this.sourceStationId = sourceStationId;
		this.destinantionStationId = destinantionStationId;
		this.distance = distance;
	}

	public String getStationsDistanceID() {
		return stationsDistanceID;
	}

	public void setStationsDistanceID(String stationsDistanceID) {
		this.stationsDistanceID = stationsDistanceID;
	}

	public Integer getSourceStationId() {
		return sourceStationId;
	}

	public void setSourceStationId(Integer sourceStationId) {
		this.sourceStationId = sourceStationId;
	}

	public Integer getDestinantionStationId() {
		return destinantionStationId;
	}

	public void setDestinantionStationId(Integer destinantionStationId) {
		this.destinantionStationId = destinantionStationId;
	}

	public float getDistance() {
		return distance;
	}

	public void setDistance(float distance) {
		this.distance = distance;
	}
	
}
