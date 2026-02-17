package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.dao.PolhistDAO;
import com.csc.fsg.life.pplus.arch.dao.PolhistDAOImpl;



@Service("policyHistoryQTService")
public class PolicyHistoryQTServiceImpl extends BusinessService
    implements PolicyHistoryQTService
{
	/**
	 * 
	 */
	public List findPolicyHistory(PolhistModel polHistModel, ServiceParam param){
		
		
		//
		// Get Polhist
		//
		PolhistDAO polHistDao = new PolhistDAOImpl(param.getUserContext());
		List polHistData = polHistDao.selectListFromPOLHIST(polHistModel);
			
		return polHistData;
	}
}
