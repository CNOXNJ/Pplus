package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;



@Service("caseInfoService")
public class CaseInfoServiceImpl extends BusinessService
    implements CaseInfoService
{

	public CaseInfoServiceImpl() {
		eventId = "E0154";
	}
    
	// Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("CaseInfoService.inquire");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }
	
    // Add
    public void add(ServiceParam param, PlanInfo planInfo)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("CaseInfoService.add");
        smi.addInputObject(planInfo);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param,  PlanInfo planInfo)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("CaseInfoService.update");
		planInfo.setActionCode("R");
        smi.addInputObject(planInfo);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    //  Delete
    public void delete(ServiceParam param, PlanInfo planInfo)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("CaseInfoService.delete");
		planInfo.setActionCode("D");
		smi.addInputObject(planInfo);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }

}
