package com.project.metro.dmrc.impl;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.project.metro.dmrc.dto.request.AddMetroStationRequest;
import com.project.metro.dmrc.dto.response.DMRCResponse;
import com.project.metro.dmrc.services.DMRCMetroServices;

@Service
public class DMRCMetroImpl implements DMRCMetroServices{

	@Override
	public DMRCResponse addMetroStation(AddMetroStationRequest addMetroStationRequest) {
		// TODO Auto-generated method stub
		return null;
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
	
	

}
