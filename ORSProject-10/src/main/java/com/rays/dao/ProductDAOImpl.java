package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.ProductDTO;
@Repository
public class ProductDAOImpl extends BaseDAOImpl<ProductDTO> implements ProductDAOInt {

	@Override
	public Class<ProductDTO> getDTOClass() {

		return ProductDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(
	        ProductDTO dto,
	        CriteriaBuilder builder,
	        Root<ProductDTO> qRoot) {

	    List<Predicate> whereCondition = new ArrayList<Predicate>();

	    // Name Search
	    if (!isEmptyString(dto.getName())) {

	        whereCondition.add(builder.like(
	                builder.lower(qRoot.get("name")),
	                "%" + dto.getName().trim().toLowerCase() + "%"));
	    }

	    // Brand Search
	    if (!isEmptyString(dto.getBrand())) {

	        whereCondition.add(builder.like(
	                builder.lower(qRoot.get("brand")),
	                "%" + dto.getBrand().trim().toLowerCase() + "%"));
	    }

	    // Warranty Search
	    if (!isEmptyString(dto.getWarranty())) {

	        whereCondition.add(builder.like(
	                builder.lower(qRoot.get("warranty")),
	                "%" + dto.getWarranty().trim().toLowerCase() + "%"));
	    }

	    // Price Search
	    if (dto.getPrice() != null) {

	        whereCondition.add(builder.equal(
	                qRoot.get("price"), dto.getPrice()));
	    }

	    return whereCondition;
	}

}
