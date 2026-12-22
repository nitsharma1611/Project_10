package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.BusDTO;

@Repository
public class BusDAOImpl extends BaseDAOImpl<BusDTO> implements BusDAOInt {

	@Override
	public Class<BusDTO> getDTOClass() {

		return BusDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(BusDTO dto, CriteriaBuilder builder, Root<BusDTO> qRoot) {
		List<Predicate> whereCondition = new ArrayList<Predicate>();

		if (!isEmptyString(dto.getBusNumber())) {
			whereCondition.add(
					builder.like(builder.lower(qRoot.get("busNumber")), "%" + dto.getBusNumber().toLowerCase() + "%"));
		}

		if (!isEmptyString(dto.getRoute())) {
			whereCondition.add(builder.like(qRoot.get("route"), dto.getRoute() + "%"));
		}

		if (dto.getCapacity() != null) {
			whereCondition.add(builder.equal(qRoot.get("capacity"), dto.getCapacity()));
		}
		if (dto.getDepartureTime() != null) {
			whereCondition.add(builder.equal(qRoot.get("departureTime"), dto.getDepartureTime()));
		}

		return whereCondition;
	}

}
