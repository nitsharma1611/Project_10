package com.rays.form;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.rays.common.BaseDTO;
import com.rays.common.BaseForm;
import com.rays.dto.ProductDTO;

public class ProductForm extends BaseForm {
	
	@NotEmpty(message = "Name is required")
	private String name;
	
	@NotEmpty(message = "Brand is required")
	private String brand;
	
	@NotEmpty(message = "Warranty is required")
	private String warranty;
	
	@NotNull(message = "Price is required")
	private Double price;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getWarranty() {
		return warranty;
	}

	public void setWarranty(String warranty) {
		this.warranty = warranty;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	@Override

public BaseDTO getDto() {
    ProductDTO dto = initDTO(new ProductDTO());
    dto.setName(name);
    dto.setBrand(brand);
    dto.setWarranty(warranty);
    dto.setPrice(price);
    return dto;
}
}
