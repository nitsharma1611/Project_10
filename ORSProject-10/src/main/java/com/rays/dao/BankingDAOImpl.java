package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.BankingDTO;

@Repository
public class BankingDAOImpl extends BaseDAOImpl<BankingDTO> implements BankingDAOInt {

	@Override
	public Class<BankingDTO> getDTOClass() {
		
		return  BankingDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(BankingDTO dto, CriteriaBuilder builder, Root<BankingDTO> qRoot) {
		List<Predicate> whereCondition = new ArrayList<Predicate>();

		if (!isEmptyString(dto.getHolderName())) {
			whereCondition
					.add(builder.like(builder.lower(qRoot.get("holderName")), "%" + dto.getHolderName().toLowerCase() + "%"));
		}

		if (!isEmptyString(dto.getAccountType())) {
			whereCondition.add(builder.like(qRoot.get("accountType"), dto.getAccountType() + "%"));
		}
		if (!isEmptyString(dto.getBranch())) {
			whereCondition.add(builder.like(qRoot.get("branch"), dto.getBranch() + "%"));
		}

		if (dto.getAccountNo() != null) {
			whereCondition.add(builder.equal(qRoot.get("accountNo"), dto.getAccountNo()));
		}

		if (dto.getBalance() != null) {
			whereCondition.add(builder.equal(qRoot.get("balance"), dto.getBalance()));
		}

		return whereCondition;
	
	}

}
