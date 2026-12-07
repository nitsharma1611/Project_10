package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.HospitalDTO;
import com.rays.dto.ProductDTO;
@Repository
public class HospitalDAOImpl extends BaseDAOImpl<HospitalDTO> implements HospitalDAOInt  {

	@Override
	public Class<HospitalDTO> getDTOClass() {
		
		return HospitalDTO.class ;
	}

	@Override
	protected List<Predicate> getWhereClause(HospitalDTO dto, CriteriaBuilder builder, Root<HospitalDTO> qRoot) {
		List<Predicate> whereCondition = new ArrayList<Predicate>();

		if (!isEmptyString(dto.getName())) {
			whereCondition.add(builder.like(builder.lower(qRoot.get("name")), "%" + dto.getName().toLowerCase() + "%"));
		}

		if (!isEmptyString(dto.getBloodGroup())) {
			whereCondition.add(builder.like(qRoot.get("bloodGroup"), dto.getBloodGroup() + "%"));
		}
		if (!isEmptyString(dto.getDisease())) {
			whereCondition.add(builder.like(qRoot.get("disease"), dto.getDisease() + "%"));
		}

		if (dto.getAge() != null) {
			whereCondition.add(builder.equal(qRoot.get("age"), dto.getAge()));
		}

		return whereCondition;

	}

}
