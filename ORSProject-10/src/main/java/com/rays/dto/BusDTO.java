package com.rays.dto;

import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.rays.common.BaseDTO;

@Entity
@Table(name = "st_bus")
public class BusDTO extends BaseDTO {

	@Column(name = "busNumber", length = 50)
	private String busNumber;
	@Column(name = "route", length = 50)
	private String route;
	@Column(name = "capacity")
	private Integer capacity;

	@Column(name = "departureTime")
	private LocalTime departureTime;

	public String getBusNumber() {
		return busNumber;
	}

	public void setBusNumber(String busNumber) {
		this.busNumber = busNumber;
	}

	public String getRoute() {
		return route;
	}

	public void setRoute(String route) {
		this.route = route;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public LocalTime getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(LocalTime departureTime) {
		this.departureTime = departureTime;
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getUniqueKey() {
		// TODO Auto-generated method stub
		return "busNumber";
	}

	@Override
	public String getUniqueValue() {
		// TODO Auto-generated method stub
		return busNumber;
	}

	@Override
	public String getLabel() {
		// TODO Auto-generated method stub
		return "Bus";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "Bus";
	}

}
