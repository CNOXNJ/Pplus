package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;



@Service("producerInitialService")
public class ProducerInitialServiceImpl extends BusinessService
    implements ProducerInitialService
{

	public ProducerInitialServiceImpl() {
		eventId = "E0026";
	}
    
    // Add
    public void add(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerInitialService.add");
        smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
