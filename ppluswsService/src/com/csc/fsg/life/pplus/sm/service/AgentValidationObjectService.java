/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.xg.copybook.output.*;
import com.csc.fsg.life.xg.sm.arch.*;
import com.csc.fsg.life.pplus.arch.service.AgentValidationService;
import com.csc.fsg.life.pplus.producer.bo.AgentValidation;

public class AgentValidationObjectService extends XgCopyobjectService  
{
	private AgentValidationService service;
	private AgentValidation agent;
	
	/**
	 * Agent Validation service
	 * 
	 * @param ServiceParam	
	 * @throws BusinessException
	 */
	public Object internalService(ServiceParam param) throws BusinessException 
    {
    	CopybookData cdata = getCopybookData().get(0);
       	agent  = (AgentValidation)getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
        
        service.validateAgent(param, agent);
  
        return null;
    }
	
	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	
	public AgentValidationService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */

	public void setService(AgentValidationService service) {

		this.service = service;
	}
}
