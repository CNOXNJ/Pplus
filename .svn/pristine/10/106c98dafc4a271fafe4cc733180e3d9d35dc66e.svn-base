package com.csc.fsg.life.pplus.arch.service;

import java.util.*;

import com.csc.fsg.life.context.UserContext;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;



// business objects
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;



public class CaseAddServiceImpl extends BusinessService
    implements CaseAddService
{
    
    // Add
    public void add(ServiceParam param, PlanInfo planInfo)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this);
		smi.setEventName("CaseAddService.add");
        smi.addInputObject(planInfo);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
