package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;



@Service("producerTemplateAddService")
public class ProducerTemplateAddServiceImpl extends BusinessService
    implements ProducerTemplateAddService
{

	public ProducerTemplateAddServiceImpl() {
		eventId = "E0246";
	}
    
    // Add
    public void add(ServiceParam param, AgentTemplate agentTemplate)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerTemplateAddService.add");
        smi.addInputObject(agentTemplate);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
