package com.rays.ctl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.dto.BusDTO;
import com.rays.form.BusForm;
import com.rays.service.BusServiceInt;
@RestController
@RequestMapping("Bus")
public class BusCtl extends BaseCtl<BusForm, BusDTO, BusServiceInt> {

}
