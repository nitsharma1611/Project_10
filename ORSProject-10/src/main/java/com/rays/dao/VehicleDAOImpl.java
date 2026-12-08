package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.VehicleDTO;
@Repository
public class VehicleDAOImpl extends BaseDAOImpl<VehicleDTO> implements VehicleDAOInt {

	@Override
	public Class<VehicleDTO> getDTOClass() {
		// TODO Auto-generated method stub
		return VehicleDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(VehicleDTO dto, CriteriaBuilder builder, Root<VehicleDTO> qRoot) {
		List<Predicate> whereCondition = new ArrayList<Predicate>();

		if (!isEmptyString(dto.getBrand())) {
			whereCondition.add(builder.like(builder.lower(qRoot.get("brand")), "%" + dto.getBrand().toLowerCase() + "%"));
		}

		if (!isEmptyString(dto.getModel())) {
			whereCondition.add(builder.like(qRoot.get("model"), dto.getModel() + "%"));
		}
		if (!isEmptyString(dto.getColor())) {
			whereCondition.add(builder.like(qRoot.get("Color"), dto.getColor() + "%"));
		}
		if (!isEmptyString(dto.getRegistrationNo())) {
			whereCondition.add(builder.like(qRoot.get("registrationNo"), dto.getRegistrationNo() + "%"));
		}

		if (dto.getYear() != null) {
			whereCondition.add(builder.equal(qRoot.get("year"), dto.getYear()));
		}

		return whereCondition;

	}

}
