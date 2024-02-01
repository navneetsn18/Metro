package com.project.metro.dmrc.services;

import java.util.ArrayList;

import com.project.metro.dmrc.dto.request.AddDistanceBWMetroStations;
import com.project.metro.dmrc.dto.request.AddMetroStationRequest;
import com.project.metro.dmrc.dto.response.DMRCResponse;

public interface DMRCMetroServices {
	
	public DMRCResponse addMetroStation(AddMetroStationRequest addMetroStationRequest);
	
	public DMRCResponse addDistanceBetweenMetroStations(AddDistanceBWMetroStations addDistanceBWMetroStations);
	
	public DMRCResponse getAllStaionsData();
	
	public DMRCResponse getStationData();
	
	public DMRCResponse findShortestPath(String source,ArrayList<String> intermediate, String destination);
}
