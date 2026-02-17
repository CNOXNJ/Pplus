package com.csc.fsg.life.pplus.arch.service;

import java.util.*;

import com.csc.fsg.life.context.UserContext;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;

import org.springframework.stereotype.Service;

// business objects
import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAdd;


@Service("mailingLabelsService")
public class MailingLabelsServiceImpl extends BusinessService
    implements MailingLabelsService
{
	public MailingLabelsServiceImpl() {
		eventId = "E0202";
	}
	
    // Add
    public void add(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("MailingLabelsService.add");
        smi.addInputObject(mailingLabelRequestAdd);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("MailingLabelsService.update");
        smi.addInputObject(mailingLabelRequestAdd);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("MailingLabelsService.delete");
        smi.addInputObject(mailingLabelRequestAdd);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
