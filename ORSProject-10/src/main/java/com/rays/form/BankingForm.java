package com.rays.form;

import javax.persistence.Column;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.rays.common.BaseDTO;
import com.rays.common.BaseForm;
import com.rays.dto.BankingDTO;

public class BankingForm extends BaseForm {

	@NotNull(message = "AccountNo is required")
	private Long accountNo;

	@NotEmpty(message = "HolderName is required")
	private String holderName;

	@NotEmpty(message = "AccountType is required")
	private String accountType;

	@NotNull(message = "Balance is required")
	private Double balance;

	@NotEmpty(message = "Branch is required")
	private String branch;

	public Long getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(Long accountNo) {
		this.accountNo = accountNo;
	}

	public String getHolderName() {
		return holderName;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	@Override
	public BaseDTO getDto() {
		BankingDTO dto = initDTO(new BankingDTO());
		dto.setAccountNo(accountNo);
		dto.setHolderName(holderName);
		dto.setAccountType(accountType);
		dto.setBalance(balance);
		dto.setBranch(branch);

		return dto;
	}

}
