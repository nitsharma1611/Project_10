package com.rays.form;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.rays.common.BaseDTO;
import com.rays.common.BaseForm;
import com.rays.dto.VehicleDTO;

public class VehicleForm extends BaseForm {
	@NotEmpty(message = "Brand is required")
	private String brand;

	@NotEmpty(message = "Model is required")
	private String model;

	@NotEmpty(message = "Color is required")
	private String color;

	@NotEmpty(message = "Registration No is required")
	private String registrationNo;

	@NotNull(message = "Year is required")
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

	public String getRegistrationNo() {
		return registrationNo;
	}

	public void setRegistrationNo(String registrationNo) {
		this.registrationNo = registrationNo;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	@Override
	public BaseDTO getDto() {
		VehicleDTO dto = initDTO(new VehicleDTO());
		dto.setBrand(brand);
		dto.setModel(model);
		dto.setColor(color);
		dto.setRegistrationNo(registrationNo);
		dto.setYear(year);

		return dto;
	}

}
