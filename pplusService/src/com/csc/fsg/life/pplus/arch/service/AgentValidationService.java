package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentValidation;

//TODO: Uncomment and complete all metadata specifications.

/**
 * This interface must be implemented by a service used to validate Agent
 * information.
 * <p>
 * This service has been developed for XML Gateway.
 */
// @ServiceMetaData(functionalId = "???")
public interface AgentValidationService
	extends Service
{
	/**
	 * Validate Agent data in <em>agent</em>.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param agent
	 *        Container for the data to be validated.
	 * 
	 * @return Validation response encapsulated in an instance of
	 *         <code>AgentValidation</code> copy object.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public AgentValidation validateAgent(ServiceParam param, AgentValidation agent)
		throws BusinessException;
}
