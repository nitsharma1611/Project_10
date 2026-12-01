package com.rays.dto;

import javax.persistence.Column;
import javax.persistence.Entity;

import javax.persistence.Table;

import com.rays.common.BaseDTO;

@Entity

@Table(name = "st_banking")

public class BankingDTO extends BaseDTO {

	@Column(name = "accountNo")
	private Long accountNo;

	@Column(name = "holderName", length = 50)
	private String holderName;

	@Column(name = "accountType", length = 50)
	private String accountType;

	@Column(name = "balance")
	private Double balance;

	@Column(name = "branch", length = 50)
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

	public String getValue() {

		// TODO Auto-generated method stub

		return null;

	}

	@Override

	public String getUniqueKey() {

		return "accountNo";

	}

	@Override

	public String getUniqueValue() {

		return accountNo != null ? accountNo.toString() : null;

	}

	@Override

	public String getLabel() {

		return "Account Number";

	}

	@Override

	public String getTableName() {

		return "Account Number";

	}

}