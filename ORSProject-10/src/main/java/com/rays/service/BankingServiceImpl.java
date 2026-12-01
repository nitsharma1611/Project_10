package com.rays.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rays.common.BaseServiceImpl;
import com.rays.dao.BankingDAOInt;

import com.rays.dto.BankingDTO;

@Service
@Transactional
public class BankingServiceImpl extends BaseServiceImpl<BankingDTO, BankingDAOInt> implements BankingServiceInt{

}
