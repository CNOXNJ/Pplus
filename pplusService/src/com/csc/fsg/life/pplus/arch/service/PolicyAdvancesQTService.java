package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.AdvanceModel;




public interface PolicyAdvancesQTService extends Service
{
	public List<AdvanceModel> findAdvances(AdvanceModel advanceModel, ServiceParam param);
}
