/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.AgentAdvancesCancelService;
import com.csc.fsg.life.pplus.policy.bo.AgentAdvancesCancel;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgCopyobjectService;

public class AgentCancellationObjectService extends XgCopyobjectService
{
	private AgentAdvancesCancelService service;
	private AgentAdvancesCancel agent;
	
	/**
	 * Agent Cancellation service
	 * 
	 * @param ServiceParam	
	 * @throws BusinessException
	 */
	public Object internalService(ServiceParam param) throws BusinessException 
    {
		param.setRealtimeInd("D");
    	CopybookData cdata = getCopybookData().get(0);
       	agent  = (AgentAdvancesCancel)getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());

        service.cancelAgentAdvances(param, agent);
    	        
        return null;
    }
	
	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	
	public AgentAdvancesCancelService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */

	public void setService(AgentAdvancesCancelService service) {

		this.service = service;
	}
}