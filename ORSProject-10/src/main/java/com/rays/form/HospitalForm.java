package com.rays.form;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.rays.common.BaseDTO;
import com.rays.common.BaseForm;
import com.rays.dto.HospitalDTO;

public class HospitalForm extends BaseForm {

	@NotEmpty(message = "Name is required")
	private String name;

	@NotEmpty(message = "Blood Group is required")
	private String bloodGroup;

	@NotEmpty(message = "Disease is required")
	private String disease;

	@NotNull(message = "Age is required")
	private Integer age;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	@Override
	public BaseDTO getDto() {
		HospitalDTO dto = initDTO(new HospitalDTO());
		dto.setName(name);
		dto.setBloodGroup(bloodGroup);
		dto.setAge(age);
		dto.setDisease(disease);
		return dto;
	}

}
