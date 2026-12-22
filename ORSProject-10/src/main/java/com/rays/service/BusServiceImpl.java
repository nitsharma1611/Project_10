package com.rays.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rays.common.BaseServiceImpl;
import com.rays.dao.BusDAOInt;
import com.rays.dto.BusDTO;
@Service
@Transactional
public class BusServiceImpl extends BaseServiceImpl<BusDTO, BusDAOInt> implements BusServiceInt{

}
