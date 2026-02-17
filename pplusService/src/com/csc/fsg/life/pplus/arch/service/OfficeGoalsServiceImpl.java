package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndex;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;

@Service("officeGoalsService")
public class OfficeGoalsServiceImpl extends BusinessService
    implements OfficeGoalsService
{
	public OfficeGoalsServiceImpl(){
		eventId="E0039";
	}
	
	// Inquire Agents
    public Object inquireAgents(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0032", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("OfficeGoalsService.inquire");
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
    
 
    
    //Inquire Agent
    public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
	  	
	    ServiceManagerInput smi = new ServiceManagerInput(param, "E0032", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("OfficeGoalsService.inquire");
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
    public void add(ServiceParam param, ProducerGoalRecord producerGoalRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("OfficeGoalsService.add");
        smi.addInputObject(producerGoalRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
 // Update
    public void update(ServiceParam param, ProducerGoalRecord producerGoalRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("OfficeGoalsService.update");
        smi.addInputObject(producerGoalRecord);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, ProducerGoalRecord producerGoalRecord)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("OfficeGoalsService.delete");
        smi.addInputObject(producerGoalRecord);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    
    
    
}
