package com.rays.ctl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.dto.HospitalDTO;
import com.rays.form.HospitalForm;
import com.rays.service.HospitalServiceInt;

@RestController
@RequestMapping("Hospital")
public class HospitalCtl extends BaseCtl<HospitalForm, HospitalDTO, HospitalServiceInt> {

}
