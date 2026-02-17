package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.AdvanceModel;
import com.csc.fsg.life.pplus.arch.dao.AdvanceDAO;
import com.csc.fsg.life.pplus.arch.dao.AdvanceDAOImpl;



@Service("policyAdvancesQTService")
public class PolicyAdvancesQTServiceImpl extends BusinessService
    implements PolicyAdvancesQTService
{
	/**
	 * 
	 */
	public List<AdvanceModel> findAdvances(AdvanceModel advanceModel, ServiceParam param){
		
		
		//
		// Get APR
		//
		AdvanceDAO advanceDao = new AdvanceDAOImpl(param.getUserContext());
		List<AdvanceModel> advanceData = advanceDao.selectListFromADVANCE(advanceModel);
			
		return advanceData;
	}
}
