package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;



@Service("officeAddService")
public class OfficeAddServiceImpl extends BusinessService
    implements OfficeAddService
{

	public OfficeAddServiceImpl() {
		eventId = "E0025";
	}
    
    // Add
    public void add(ServiceParam param, AgencyCB agencyCB)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("OfficeAddService.add");
        smi.addInputObject(agencyCB);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
