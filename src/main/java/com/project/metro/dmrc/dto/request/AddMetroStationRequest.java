package com.project.metro.dmrc.dto.request;

import java.util.List;

import com.project.metro.dmrc.model.FeederService;
import com.project.metro.dmrc.model.FirstAndLastTrainTimings;
import com.project.metro.dmrc.model.Gates;
import com.project.metro.dmrc.model.Layout;
import com.project.metro.dmrc.model.Lines;
import com.project.metro.dmrc.model.Parking;
import com.project.metro.dmrc.model.Platform;

public class AddMetroStationRequest {

	private String stationName;
	private List<String> synonyms;
	private Layout layout;
	private List<Lines> line;
	private boolean interchange;
	private List<Platform> platforms;
	private List<FirstAndLastTrainTimings> firstAndLastTrainTimings;
	private List<Gates> gates;
	private List<Double> contactNumbers;
	private Parking parking;
	private List<FeederService> feederServices;

	public AddMetroStationRequest() {
		// TODO Auto-generated constructor stub
	}

	public AddMetroStationRequest(String stationName, List<String> synonyms, Layout layout, List<Lines> line,
			boolean interchange, List<Platform> platforms, List<FirstAndLastTrainTimings> firstAndLastTrainTimings,
			List<Gates> gates, List<Double> contactNumbers, Parking parking, List<FeederService> feederServices) {
		super();
		this.stationName = stationName;
		this.synonyms = synonyms;
		this.layout = layout;
		this.line = line;
		this.interchange = interchange;
		this.platforms = platforms;
		this.firstAndLastTrainTimings = firstAndLastTrainTimings;
		this.gates = gates;
		this.contactNumbers = contactNumbers;
		this.parking = parking;
		this.feederServices = feederServices;
	}

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	public List<String> getSynonyms() {
		return synonyms;
	}

	public void setSynonyms(List<String> synonyms) {
		this.synonyms = synonyms;
	}

	public Layout getLayout() {
		return layout;
	}

	public void setLayout(Layout layout) {
		this.layout = layout;
	}

	public List<Lines> getLine() {
		return line;
	}

	public void setLine(List<Lines> line) {
		this.line = line;
	}

	public boolean isInterchange() {
		return interchange;
	}

	public void setInterchange(boolean interchange) {
		this.interchange = interchange;
	}

	public List<Platform> getPlatforms() {
		return platforms;
	}

	public void setPlatforms(List<Platform> platforms) {
		this.platforms = platforms;
	}

	public List<FirstAndLastTrainTimings> getFirstAndLastTrainTimings() {
		return firstAndLastTrainTimings;
	}

	public void setFirstAndLastTrainTimings(List<FirstAndLastTrainTimings> firstAndLastTrainTimings) {
		this.firstAndLastTrainTimings = firstAndLastTrainTimings;
	}

	public List<Gates> getGates() {
		return gates;
	}

	public void setGates(List<Gates> gates) {
		this.gates = gates;
	}

	public List<Double> getContactNumbers() {
		return contactNumbers;
	}

	public void setContactNumbers(List<Double> contactNumbers) {
		this.contactNumbers = contactNumbers;
	}

	public Parking getParking() {
		return parking;
	}

	public void setParking(Parking parking) {
		this.parking = parking;
	}

	public List<FeederService> getFeederServices() {
		return feederServices;
	}

	public void setFeederServices(List<FeederService> feederServices) {
		this.feederServices = feederServices;
	}

}
