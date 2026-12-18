package com.rays.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.rays.common.BaseDTO;

@Entity
@Table(name = "st_hospital")
public class HospitalDTO extends BaseDTO{
	
@Column(name = "name",length = 50)
	private String name;

@Column(name = "blood_group",length = 50)
	private String bloodGroup;

@Column(name = "disease",length = 50)
	private String disease;

@Column(name = "age")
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
public String getValue() {
	// TODO Auto-generated method stub
	return null;
}

@Override
public String getUniqueKey() {
	// TODO Auto-generated method stub
	return "name";
}

@Override
public String getUniqueValue() {
	// TODO Auto-generated method stub
	return name;
}

@Override
public String getLabel() {
	// TODO Auto-generated method stub
	return "Name";
}

@Override
public String getTableName() {
	// TODO Auto-generated method stub
	return "Hospital";
}  


}
