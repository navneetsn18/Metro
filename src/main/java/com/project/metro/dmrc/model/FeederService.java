package com.project.metro.dmrc.model;

import javax.persistence.Embeddable;

@Embeddable
public class FeederService {
	
	private Integer routeNumber;
	private String originatedFrom;
	private String destination;

	public FeederService() {
		// TODO Auto-generated constructor stub
	}

	public FeederService(Integer routeNumber, String originatedFrom, String destination) {
		super();
		this.routeNumber = routeNumber;
		this.originatedFrom = originatedFrom;
		this.destination = destination;
	}

	public Integer getRouteNumber() {
		return routeNumber;
	}

	public void setRouteNumber(Integer routeNumber) {
		this.routeNumber = routeNumber;
	}

	public String getOriginatedFrom() {
		return originatedFrom;
	}

	public void setOriginatedFrom(String originatedFrom) {
		this.originatedFrom = originatedFrom;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

}
