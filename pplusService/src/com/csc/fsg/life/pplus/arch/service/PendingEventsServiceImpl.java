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



@Service("pendingEventsService")
public class PendingEventsServiceImpl extends BusinessService
    implements PendingEventsService
{

	public PendingEventsServiceImpl() {
		eventId = "E0045";
	}
	// Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PendingEventsService.inquire");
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
    
    // Pending Events Inquiry
    public Object inquiryTrxArea(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    	{
	    	// build service manager input
	      	
	        ServiceManagerInput smi = new ServiceManagerInput(param, "E0175", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
			smi.setEventName("PolicyRepositionService.inquire");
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
}
