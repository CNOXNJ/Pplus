/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.pplus.sm.service;

import org.w3c.dom.Document;
import com.csc.fsg.life.pplus.arch.service.AgentDemographicsService;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;
import com.csc.fsg.life.pplus.producer.copyobject.AgentDemographicsCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AgentDemographics;

/**
 * The Class AgentNameAddrObjectService.
 */
public class AgentNameAddrObjectService extends XgObjectService {

	protected AgentDemographicsService service;


	public Object preService(Object context, Document doc)
			throws BusinessException {

		return super.preService(context, doc);
	}

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());

		AgentDemographics agentDemographics =(AgentDemographicsCopyObject)copyObject ;
		AgentDemographics agentDemSvc = (AgentDemographics)service.inquire(param, agentDemographics);
		return agentDemSvc;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public AgentDemographicsService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(AgentDemographicsService service) {

		this.service = service;
	}
}
