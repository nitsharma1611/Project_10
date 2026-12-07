package com.rays.dao;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rays.common.BaseServiceImpl;
import com.rays.dto.HospitalDTO;

import com.rays.service.HospitalServiceInt;

@Service
@Transactional
public class HospitalServiceImpl extends BaseServiceImpl<HospitalDTO, HospitalDAOInt> implements HospitalServiceInt {

}
