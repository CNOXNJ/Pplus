package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;

@Service("policyGeneralService")
public class PolicyGeneralServiceImpl extends BusinessService
    implements PolicyGeneralService
{

	public PolicyGeneralServiceImpl() {
		eventId = "E0046";
	}
	// Update
    public void update(ServiceParam param, PolicyCommission policyCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyGeneralService.update");
        smi.addInputObject(policyCommission);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
