package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;




public interface PolicyHistoryQTService extends Service
{
	public List<PolhistModel> findPolicyHistory(PolhistModel polhistModel, ServiceParam param);
}
