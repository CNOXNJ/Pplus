package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentProfile;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileKey;

/**
 * This service has been developed for XML Gateway.
 */
@Service("agentProfileService")
public class AgentProfileServiceImpl
	extends BusinessService
	implements AgentProfileService
{

	public AgentProfileServiceImpl() {
		eventId = "228";
	}
	private static final long serialVersionUID = -6590174630596884230L;

	/**
	 * Fetch and return profile information corresponding to the key data in
	 * <em>key</em>.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param key
	 *        Container for the key data to be used in search.
	 * 
	 * @return Agent profile data encapsulated in an instance of
	 *         <code>AgentProfile</code> copy object.
	 * 
	 * @exception BusinessException
	 */
	public AgentProfile inquire(ServiceParam param, AgentProfileKey key)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgentProfileService.inquire");
		smi.addInputObject(key);

		// Invoke the event using Service Manager.
		ServiceManagerResult result = invoke(param, smi);

		// Verify that we have a result.
		List<?> returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// Return the first returned object.
		return (AgentProfile) returnObjects.get(0);
	}
}
