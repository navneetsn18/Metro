package com.project.metro.dmrc.impl;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.metro.dmrc.dto.request.AddDistanceBWMetroStations;
import com.project.metro.dmrc.dto.request.AddMetroStationRequest;
import com.project.metro.dmrc.dto.response.DMRCResponse;
import com.project.metro.dmrc.entity.Station;
import com.project.metro.dmrc.repository.DMRCMetroRepository;
import com.project.metro.dmrc.services.DMRCMetroServices;

@Service
public class DMRCMetroImpl implements DMRCMetroServices{
	
	@Autowired
	private DMRCMetroRepository dmrcMetroRepository;

	@Override
	public DMRCResponse addMetroStation(AddMetroStationRequest addMetroStationRequest) {
		DMRCResponse response = new DMRCResponse();
		Station station = new Station();
		dmrcMetroRepository.save(station);
//		dmrcMetroRepository.save(addMetroStationRequest);
		return response;
	}

	@Override
	public DMRCResponse getAllStaionsData() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DMRCResponse getStationData() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DMRCResponse findShortestPath(String source, ArrayList<String> intermediate, String destination) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DMRCResponse addDistanceBetweenMetroStations(AddDistanceBWMetroStations addDistanceBWMetroStations) {
		// TODO Auto-generated method stub
		return null;
	}
	
	

}
