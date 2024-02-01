package com.project.metro.dmrc.entity;

import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.AttributeOverrides;
import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;

import com.project.metro.dmrc.model.FeederService;
import com.project.metro.dmrc.model.FirstAndLastTrainTimings;
import com.project.metro.dmrc.model.Gates;
import com.project.metro.dmrc.model.Layout;
import com.project.metro.dmrc.model.Lines;
import com.project.metro.dmrc.model.Parking;
import com.project.metro.dmrc.model.Platform;

import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "Stations")
public class Station {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer stationID;
	private String stationName;
	@ElementCollection(targetClass = String.class)
	private List<String> synonyms;
	@NotNull
	private Layout layout;
	@ElementCollection(targetClass = Lines.class)
	@Enumerated(EnumType.STRING)
	private List<Lines> line;
	@Column(columnDefinition = "boolean default false")
	private boolean interchange;
	@ElementCollection(fetch = FetchType.LAZY)
	@CollectionTable(name = "Platform", joinColumns = @JoinColumn(name = "platformID"))
	@AttributeOverrides({ @AttributeOverride(name = "platformNumber", column = @Column(name = "platformNumber")),
			@AttributeOverride(name = "towardsStations", column = @Column(name = "towardsStations")) })
	private List<Platform> platforms;
	@ElementCollection(fetch = FetchType.LAZY)
	@CollectionTable(name = "FirstAndLastTrainTimings", joinColumns = @JoinColumn(name = "firstAndLastTrainTimingsID"))
	@AttributeOverrides({ @AttributeOverride(name = "firstTrainTimings", column = @Column(name = "firstTrainTimings")),
			@AttributeOverride(name = "lastTrainTimings", column = @Column(name = "lastTrainTimings")) })
	private List<FirstAndLastTrainTimings> firstAndLastTrainTimings;
	@ElementCollection(fetch = FetchType.LAZY)
	@CollectionTable(name = "Gates", joinColumns = @JoinColumn(name = "gatesID"))
	@AttributeOverrides({ @AttributeOverride(name = "gateNumber", column = @Column(name = "gateNumber")),
			@AttributeOverride(name = "towards", column = @Column(name = "towards")) })
	private List<Gates> gates;
	@ElementCollection(targetClass = Double.class)
	private List<Double> contactNumbers;
	@CollectionTable(name = "Parking", joinColumns = @JoinColumn(name = "parkingID"))
	@AttributeOverrides({ @AttributeOverride(name = "cycleParkingRates", column = @Column(name = "cycleParkingRates")),
			@AttributeOverride(name = "bikeParkingRates", column = @Column(name = "bikeParkingRates")),
			@AttributeOverride(name = "carParkingRates", column = @Column(name = "carParkingRates")) })
	private Parking parking;
	@ElementCollection(fetch = FetchType.LAZY)
	@CollectionTable(name = "FeederService", joinColumns = @JoinColumn(name = "feederServiceID"))
	@AttributeOverrides({ @AttributeOverride(name = "routeNumber", column = @Column(name = "routeNumber")),
			@AttributeOverride(name = "originatedFrom", column = @Column(name = "originatedFrom")),
			@AttributeOverride(name = "destination", column = @Column(name = "destination")) })
	private List<FeederService> feederServices;

	public Station() {
		// TODO Auto-generated constructor stub
	}

	public Station(Integer stationID, String stationName) {
		super();
		this.stationID = stationID;
		this.stationName = stationName;
	}

	public Integer getStationID() {
		return stationID;
	}

	public void setStationID(Integer stationID) {
		this.stationID = stationID;
	}

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

}
