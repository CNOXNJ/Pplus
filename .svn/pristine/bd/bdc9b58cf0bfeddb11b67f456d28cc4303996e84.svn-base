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
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;



@Service("producerTemplateMaintenanceInitService")
public class ProducerTemplateMaintenanceInitServiceImpl extends BusinessService
    implements ProducerTemplateMaintenanceInitService
{

	public ProducerTemplateMaintenanceInitServiceImpl() {
		eventId = "E0247";
	}
    
    // Inquire Templates
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerTemplateMaintenanceInitService.inquire");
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
    
	//Update Template
	public void updateTemplate(ServiceParam param, AgentTemplate agentTemplate)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0246", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerTemplateMaintenanceInitService.update");
		smi.addInputObject(agentTemplate);

		// invoke the event using Service Manager
		invoke(param, smi);
	}
	
	//Delete Template
	public void deleteTemplate(ServiceParam param, AgentTemplate agentTemplate)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0246", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerTemplateMaintenanceInitService.update");
		smi.addInputObject(agentTemplate);

		// invoke the event using Service Manager
		invoke(param, smi);
	}
}
