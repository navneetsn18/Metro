package com.project.metro.dmrc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.metro.dmrc.entity.Station;
import com.project.metro.dmrc.impl.DMRCMetroImpl;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/dmrc/api")
public class DMRCController {

	@Autowired
	public DMRCMetroImpl dmrcMetroImpl;

	
}
