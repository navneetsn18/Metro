package com.project.metro.dmrc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.metro.dmrc.dto.request.AddMetroStationRequest;
import com.project.metro.dmrc.dto.response.DMRCResponse;
import com.project.metro.dmrc.impl.DMRCMetroImpl;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/dmrc/api")
public class DMRCController {

	@Autowired
	public DMRCMetroImpl dmrcMetroImpl;

	@PostMapping(value = "/addMetroStation", produces = "application/json")
	public ResponseEntity<DMRCResponse> addMetroStation(@RequestBody AddMetroStationRequest addMetroStationRequest) {
		DMRCResponse response = dmrcMetroImpl.addMetroStation(addMetroStationRequest);
		if (response.getStatus().equals(HttpStatus.ACCEPTED)) {
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

}
