package com.project.metro.dmrc.model;

import java.util.List;

import javax.persistence.Embeddable;

@Embeddable
public class Gates {
	private Integer gateNumber;
	private List<String> towards;

	public Gates() {
		// TODO Auto-generated constructor stub
	}

	public Gates(Integer gateNumber, List<String> towards) {
		super();
		this.gateNumber = gateNumber;
		this.towards = towards;
	}

	public Integer getGateNumber() {
		return gateNumber;
	}

	public void setGateNumber(Integer gateNumber) {
		this.gateNumber = gateNumber;
	}

	public List<String> getTowards() {
		return towards;
	}

	public void setTowards(List<String> towards) {
		this.towards = towards;
	}

}
