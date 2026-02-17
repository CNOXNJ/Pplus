package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;



@Service("producerInqChgDelService")
public class ProducerInqChgDelServiceImpl extends BusinessService
    implements ProducerInqChgDelService
{

	public ProducerInqChgDelServiceImpl() {
		eventId = "E0026";
	}

    // Update
    public void update(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerInqChgDelService.update");
        smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerInqChgDelService.delete");
        smi.addInputObject(agentPersonal);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateComm(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0030", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerInqChgDelService.update");
        smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
