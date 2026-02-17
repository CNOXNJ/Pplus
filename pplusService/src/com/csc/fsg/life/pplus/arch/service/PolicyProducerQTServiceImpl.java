package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModel;
import com.csc.fsg.life.pplus.arch.dao.PolhierPprDAO;
import com.csc.fsg.life.pplus.arch.dao.PolhierPprDAOImpl;



@Service("policyProducerQTService")
public class PolicyProducerQTServiceImpl extends BusinessService
implements PolicyProducerQTService
{

	/**
	 * Method to get the Policy Producers from POLHIER and PPR tables in the Database 
	 */
	/**
	 * @param polhierPprModel
	 * @param param
	 */
	public List findPolicyProducer(PolhierPprModel polhierPprModel, ServiceParam param){
		

		//
		// Get PolhierPpr
		//
		PolhierPprDAO polhierPprDAO = new PolhierPprDAOImpl(param.getUserContext());
		// SHK
		List polHierPprData = polhierPprDAO.selectQTListFromPOLHIERPPR(polhierPprModel);
		// SHK

		return polHierPprData;
	}
}
