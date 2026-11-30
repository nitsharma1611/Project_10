package com.rays.ctl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.dto.BankingDTO;
import com.rays.form.BankingForm;
import com.rays.service.BankingServiceInt;
@RestController
@RequestMapping("Banking")
public class BankingCtl extends BaseCtl<BankingForm, BankingDTO, BankingServiceInt> {

}
