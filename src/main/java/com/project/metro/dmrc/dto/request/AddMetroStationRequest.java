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
	
	private int stationID;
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
}
