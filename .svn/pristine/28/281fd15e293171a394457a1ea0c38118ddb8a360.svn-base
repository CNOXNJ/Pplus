package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentDemographics;

/**
 * This service has been developed for XML Gateway.
 */
@Service("agentDemographicsService")
public class AgentDemographicsServiceImpl
	extends BusinessService
	implements AgentDemographicsService
{

	public AgentDemographicsServiceImpl() {
		eventId = "22800";
	}
	private static final long serialVersionUID = 7340582535290100353L;

	/**
	 * Fetch and return demographic information about the agent identified in
	 * <em>agent</em>.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param agent
	 *        Container for the key data to be used in search. The specific
	 *        properties, which are required to have values on inquiry, are
	 *        <em>wsCompanyCode</em>, and <em>wsAgentId</em>.
	 * 
	 * @return Agent demographic data encapsulated in an instance of
	 *         <code>AgentDemographics</code> copy object.
	 * 
	 * @exception BusinessException
	 */
	public AgentDemographics inquire(ServiceParam param, AgentDemographics agent)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgentDemographicsService.inquire");
		smi.addInputObject(agent);

		// Invoke the event using Service Manager.
		ServiceManagerResult result = invoke(param, smi);

		// Verify that we have a result.
		List<?> returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// Return the first returned object.
		return (AgentDemographics) returnObjects.get(0);
	}
}
