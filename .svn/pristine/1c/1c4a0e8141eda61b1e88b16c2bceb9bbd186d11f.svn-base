package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentDemographics;

//TODO: Uncomment and complete all metadata specifications.

/**
 * This interface must be implemented by a service used to provide Agent
 * Demographic information.
 * <p>
 * This service has been developed for XML Gateway.
 */
// @ServiceMetaData(functionalId = "???")
public interface AgentDemographicsService
	extends Service
{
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
	// @ServiceMetaData(eventType = "INQUIRY")
	public AgentDemographics inquire(ServiceParam param, AgentDemographics agent)
		throws BusinessException;
}
