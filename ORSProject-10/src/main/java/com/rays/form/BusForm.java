package com.rays.form;

import java.time.LocalTime;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.rays.common.BaseDTO;
import com.rays.common.BaseForm;
import com.rays.dto.BusDTO;

public class BusForm extends BaseForm {

	@NotEmpty(message = "Bus Number is required")

	private String busNumber;

	@NotEmpty(message = "Route is required")

	private String route;

	@NotNull(message = "Capacity is required")

	private Integer capacity;

	@NotNull(message = "Departure Time is required")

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
	public BaseDTO getDto() {
		BusDTO dto = initDTO(new BusDTO());
		dto.setBusNumber(busNumber);
		dto.setRoute(route);
		dto.setCapacity(capacity);
		dto.setDepartureTime(departureTime);
		return dto;
	}

}
