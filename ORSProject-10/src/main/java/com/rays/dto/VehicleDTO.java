package com.rays.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.rays.common.BaseDTO;

@Entity
@Table(name = "st_vehicle")
public class VehicleDTO extends BaseDTO {

	@Column(name = "brand", length = 50)
	private String brand;

	@Column(name = "model", length = 50)
	private String model;

	@Column(name = "color", length = 50)
	private String color;

	@Column(name = "registration_no", length = 50)
	private String registrationNo;

	@Column(name = "year")
	private Integer year;

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public String getRegistrationNo() {
		return registrationNo;
	}

	public void setRegistrationNo(String registrationNo) {
		this.registrationNo = registrationNo;
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getUniqueKey() {
		// TODO Auto-generated method stub
		return "registrationNo";
	}

	@Override
	public String getUniqueValue() {
		// TODO Auto-generated method stub
		return registrationNo;
	}

	@Override
	public String getLabel() {
		// TODO Auto-generated method stub
		return "registrationNo";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "registrationNo";
	}

}
